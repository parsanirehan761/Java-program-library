import com.sun.jdi.*;
import com.sun.jdi.connect.ListeningConnector;
import com.sun.jdi.event.*;
import com.sun.jdi.request.*;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;
import javax.tools.ToolProvider;

/** Local runner for the Java Library. Usage: java LibraryServer.java [port] */
public class LibraryServer {
    static final int OUTPUT_LIMIT = 100_000;
    static final Path BASE = Path.of("").toAbsolutePath();
    static int port = 8080;

    public static void main(String[] args) throws IOException {
        if (args.length > 0) port = Integer.parseInt(args[0]);
        if (ToolProvider.getSystemJavaCompiler() == null) {
            System.out.println("A JDK (21 or newer) is required, not just a JRE.");
            return;
        }
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/", LibraryServer::handle);
        server.setExecutor(Executors.newFixedThreadPool(4));
        server.start();
        System.out.println("Java Library running at http://localhost:" + port);
    }

    static void handle(HttpExchange x) throws IOException {
        try (x) {
            // Only pages served by this server may run code.
            String host = x.getRequestHeaders().getFirst("Host");
            if (host == null || !(host.equals("localhost:" + port) || host.equals("127.0.0.1:" + port))) {
                send(x, 403, "text/plain", "forbidden");
                return;
            }
            String path = x.getRequestURI().getPath();
            if (x.getRequestMethod().equals("POST")) {
                if (!"1".equals(x.getRequestHeaders().getFirst("X-Java-Library"))) {
                    send(x, 403, "text/plain", "forbidden");
                    return;
                }
                Map<String, String> form = form(new String(
                        x.getRequestBody().readNBytes(1_000_000), StandardCharsets.UTF_8));
                String code = form.getOrDefault("code", ""), stdin = form.getOrDefault("stdin", "");
                send(x, 200, "application/json", json(execute(code, stdin, path.equals("/trace"))));
                return;
            }
            String name = path.equals("/") ? "index.html" : path.substring(1);
            Path file = BASE.resolve(name).normalize();
            if (name.equals("ping")) send(x, 200, "text/plain", "java-library " + Runtime.version().feature());
            else if (file.startsWith(BASE) && Files.isRegularFile(file)) {
                String type = name.endsWith(".html") ? "text/html; charset=utf-8"
                        : name.endsWith(".pdf") ? "application/pdf" : "text/plain; charset=utf-8";
                byte[] body = Files.readAllBytes(file);
                x.getResponseHeaders().add("Content-Type", type);
                x.sendResponseHeaders(200, body.length);
                x.getResponseBody().write(body);
            } else send(x, 404, "text/plain", "not found");
        } catch (Exception e) {
            send(x, 500, "text/plain", String.valueOf(e));
        }
    }

    static void send(HttpExchange x, int status, String type, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        x.getResponseHeaders().set("Content-Type", type);
        x.sendResponseHeaders(status, bytes.length);
        x.getResponseBody().write(bytes);
    }

    static Map<String, String> form(String body) {
        Map<String, String> map = new HashMap<>();
        for (String pair : body.split("&")) {
            int i = pair.indexOf('=');
            if (i > 0) map.put(pair.substring(0, i),
                    URLDecoder.decode(pair.substring(i + 1), StandardCharsets.UTF_8));
        }
        return map;
    }

    static String classpath(Path dir) {
        StringBuilder cp = new StringBuilder(dir.toString());
        File[] jars = BASE.resolve("lib").toFile().listFiles((d, n) -> n.endsWith(".jar"));
        if (jars != null) for (File jar : jars) cp.append(File.pathSeparator).append(jar.getAbsolutePath());
        String extra = System.getenv("LIBRARY_CLASSPATH");
        if (extra != null) cp.append(File.pathSeparator).append(extra);
        return cp.toString();
    }

    static Map<String, Object> execute(String code, String stdin, boolean trace) throws Exception {
        Map<String, Object> result = new LinkedHashMap<>();
        Path dir = Files.createTempDirectory("jlib");
        try {
            Matcher m = Pattern.compile("(?m)^public\\s+(?:(?:final|abstract)\\s+)?class\\s+(\\w+)").matcher(code);
            String cls = m.find() ? m.group(1) : "Main";
            Path source = dir.resolve(cls + ".java");
            Files.writeString(source, code);
            ByteArrayOutputStream errors = new ByteArrayOutputStream();
            int status = ToolProvider.getSystemJavaCompiler().run(null, null, errors,
                    "-g", "-encoding", "utf-8", "-cp", classpath(dir), "-d", dir.toString(), source.toString());
            if (status != 0) {
                result.put("compileError", errors.toString().replace(dir + File.separator, ""));
                return result;
            }
            long start = System.currentTimeMillis();
            if (trace) trace(dir, cls, stdin, result);
            else run(dir, cls, stdin, result);
            result.put("ms", System.currentTimeMillis() - start);
            return result;
        } finally {
            try (var walk = Files.walk(dir)) {
                walk.sorted(Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
            }
        }
    }

    static ProcessBuilder java(Path dir, List<String> extra) {
        List<String> cmd = new ArrayList<>();
        cmd.add(Path.of(System.getProperty("java.home"), "bin", "java").toString());
        cmd.add("-Xmx256m");
        cmd.addAll(extra);
        ProcessBuilder pb = new ProcessBuilder(cmd).directory(dir.toFile());
        pb.environment().remove("JAVA_TOOL_OPTIONS");
        pb.environment().remove("_JAVA_OPTIONS");
        return pb;
    }

    static void feed(Process p, String stdin) {
        try (OutputStream in = p.getOutputStream()) {
            in.write(stdin.getBytes(StandardCharsets.UTF_8));
        } catch (IOException ignored) {
            // the program exited without reading its input
        }
    }

    static void kill(Process p) {
        p.descendants().forEach(ProcessHandle::destroyForcibly);
        p.destroyForcibly();
    }

    static void run(Path dir, String cls, String stdin, Map<String, Object> result) throws Exception {
        Path out = dir.resolve("stdout.txt"), err = dir.resolve("stderr.txt");
        ProcessBuilder pb = java(dir, List.of("-cp", classpath(dir), cls));
        pb.redirectOutput(out.toFile()).redirectError(err.toFile());
        Process p = pb.start();
        new Thread(() -> feed(p, stdin)).start();
        boolean finished = false;
        for (int i = 0; i < 300 && !finished; i++) {
            finished = p.waitFor(50, TimeUnit.MILLISECONDS);
            if (Files.size(out) + Files.size(err) > OUTPUT_LIMIT) break;
        }
        if (!finished) kill(p);
        p.waitFor();
        result.put("stdout", head(out));
        result.put("stderr", head(err));
        result.put("exit", p.exitValue());
        if (!finished) result.put("killed", "Stopped: time limit (15s) or output limit reached.");
    }

    static String head(Path file) throws IOException {
        try (InputStream in = Files.newInputStream(file)) {
            return new String(in.readNBytes(OUTPUT_LIMIT), StandardCharsets.UTF_8);
        }
    }

    // ---------- step-by-step tracing with the Java Debug Interface ----------

    static void trace(Path dir, String cls, String stdin, Map<String, Object> result) throws Exception {
        ListeningConnector connector = Bootstrap.virtualMachineManager().listeningConnectors().stream()
                .filter(c -> c.transport().name().equals("dt_socket")).findFirst().orElseThrow();
        var args = connector.defaultArguments();
        args.get("localAddress").setValue("127.0.0.1");
        args.get("timeout").setValue("10000");
        String address = connector.startListening(args);
        Path out = dir.resolve("stdout.txt"), err = dir.resolve("stderr.txt");
        ProcessBuilder pb = java(dir, List.of(
                "-agentlib:jdwp=transport=dt_socket,server=n,suspend=y,address=" + address,
                "-cp", classpath(dir), cls));
        pb.redirectOutput(out.toFile()).redirectError(err.toFile());
        Process p = pb.start();
        new Thread(() -> feed(p, stdin)).start();
        List<Object> steps = new ArrayList<>();
        boolean truncated = false;
        try {
            VirtualMachine vm = connector.accept(args);
            EventRequestManager requests = vm.eventRequestManager();
            ClassPrepareRequest prepare = requests.createClassPrepareRequest();
            prepare.addClassFilter(cls);
            prepare.enable();
            long deadline = System.currentTimeMillis() + 20_000;
            StepRequest step = null;
            boolean alive = true;
            long last = System.currentTimeMillis();
            while (alive && System.currentTimeMillis() < deadline) {
                EventSet events = vm.eventQueue().remove(100);
                if (events == null) {
                    // stepping through a heavy library call is very slow: stop tracing, keep running
                    if (step != null && step.isEnabled() && System.currentTimeMillis() - last > 1500) {
                        step.disable();
                        truncated = true;
                    }
                    continue;
                }
                last = System.currentTimeMillis();
                for (Event e : events) {
                    if (e instanceof ClassPrepareEvent ready) {
                        for (Method main : ready.referenceType().methodsByName("main")) {
                            BreakpointRequest bp = requests.createBreakpointRequest(main.location());
                            bp.enable();
                        }
                    } else if (e instanceof BreakpointEvent hit && step == null) {
                        step = requests.createStepRequest(hit.thread(), StepRequest.STEP_LINE, StepRequest.STEP_INTO);
                        for (String skip : new String[] {"java.*", "javax.*", "jdk.*", "sun.*", "com.sun.*"}) {
                            step.addClassExclusionFilter(skip);
                        }
                        step.enable();
                        hit.request().disable();
                        record(steps, hit.thread(), cls, Files.size(out));
                    } else if (e instanceof StepEvent s) {
                        record(steps, s.thread(), cls, Files.size(out));
                        if (steps.size() >= 160) {
                            s.request().disable();
                            truncated = true;
                        }
                    } else if (e instanceof VMDisconnectEvent || e instanceof VMDeathEvent) {
                        alive = false;
                    }
                }
                if (alive) events.resume();
            }
        } catch (VMDisconnectedException ignored) {
            // the program ended while it was being inspected
        } finally {
            connector.stopListening(args);
            if (!p.waitFor(3, TimeUnit.SECONDS)) kill(p);
            p.waitFor();
        }
        result.put("steps", steps);
        result.put("truncated", truncated);
        result.put("stdout", head(out));
        result.put("stderr", head(err));
        result.put("exit", p.exitValue());
    }

    static void record(List<Object> steps, ThreadReference thread, String cls, long outputSize) throws Exception {
        Location here = thread.frame(0).location();
        if (!isUser(here, cls)) return;
        Map<String, Object> heap = new LinkedHashMap<>();
        List<Object> frames = new ArrayList<>();
        int count = thread.frameCount();
        for (int i = 0; i < count && frames.size() < 10; i++) {
            StackFrame frame = thread.frame(i);
            if (!isUser(frame.location(), cls)) continue;
            Map<String, Object> vars = new LinkedHashMap<>();
            try {
                Map<LocalVariable, Value> values = frame.getValues(frame.visibleVariables());
                for (var v : values.entrySet()) vars.put(v.getKey().name(), value(v.getValue(), heap, cls, 0));
                ObjectReference self = frame.thisObject();
                if (self != null) vars.put("this", value(self, heap, cls, 0));
            } catch (AbsentInformationException ignored) {
                // compiler generated frame
            }
            frames.add(List.of(frame.location().method().name(), vars));
        }
        Map<String, Object> statics = new LinkedHashMap<>();
        ReferenceType type = here.declaringType();
        for (Field f : type.fields()) {
            if (f.isStatic() && !f.isSynthetic() && statics.size() < 8 && type.isInitialized()) {
                statics.put(f.name(), value(type.getValue(f), heap, cls, 0));
            }
        }
        Map<String, Object> step = new LinkedHashMap<>();
        step.put("l", here.lineNumber());
        step.put("o", outputSize);
        step.put("n", count);
        step.put("f", frames);
        if (!statics.isEmpty()) step.put("g", statics);
        if (!heap.isEmpty()) step.put("h", heap);
        steps.add(step);
    }

    static boolean isUser(Location at, String cls) {
        try {
            return at.sourceName().equals(cls + ".java") && at.lineNumber() > 0;
        } catch (AbsentInformationException e) {
            return false;
        }
    }

    static Object value(Value v, Map<String, Object> heap, String cls, int depth) {
        if (v == null) return "null";
        if (v instanceof StringReference s) {
            String text = s.value();
            return "\"" + (text.length() > 30 ? text.substring(0, 30) + "…" : text) + "\"";
        }
        if (v instanceof CharValue c) return "'" + c.value() + "'";
        if (v instanceof PrimitiveValue) return v.toString();
        ObjectReference ref = (ObjectReference) v;
        ReferenceType type = ref.referenceType();
        String name = type.name();
        if (name.matches("java\\.lang\\.(Integer|Long|Double|Boolean|Character|Float|Short|Byte)")) {
            return value(ref.getValue(type.fieldByName("value")), heap, cls, depth);
        }
        String id = String.valueOf(ref.uniqueID());
        Map<String, Object> pointer = Map.of("r", id);
        if (heap.containsKey(id) || heap.size() >= 24 || depth > 4) return pointer;
        Map<String, Object> entry = new LinkedHashMap<>();
        heap.put(id, entry);
        String simple = name.substring(Math.max(name.lastIndexOf('.'), name.lastIndexOf('$')) + 1);
        entry.put("t", simple);
        if (ref instanceof ArrayReference array) {
            entry.put("a", items(array, 0, Math.min(array.length(), 16), heap, cls, depth));
        } else if (name.equals("java.util.ArrayList")) {
            int size = ((IntegerValue) ref.getValue(type.fieldByName("size"))).value();
            ArrayReference data = (ArrayReference) ref.getValue(type.fieldByName("elementData"));
            entry.put("a", items(data, 0, Math.min(size, 16), heap, cls, depth));
        } else if (name.equals("java.lang.StringBuilder")) {
            ReferenceType parent = ((ClassType) type).superclass();
            int length = ((IntegerValue) ref.getValue(parent.fieldByName("count"))).value();
            int coder = ((ByteValue) ref.getValue(parent.fieldByName("coder"))).value();
            List<Value> bytes = ((ArrayReference) ref.getValue(parent.fieldByName("value"))).getValues();
            byte[] raw = new byte[length << coder];
            for (int i = 0; i < raw.length; i++) raw[i] = ((ByteValue) bytes.get(i)).value();
            entry.put("v", new String(raw, coder == 0 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_16LE));
        } else if (name.equals(cls) || name.startsWith(cls + "$") || !name.contains(".")) {
            Map<String, Object> fields = new LinkedHashMap<>();
            for (Field f : ((ClassType) type).allFields()) {
                if (!f.isStatic() && !f.isSynthetic() && fields.size() < 8) {
                    fields.put(f.name(), value(ref.getValue(f), heap, cls, depth + 1));
                }
            }
            entry.put("f", fields);
        }
        return pointer;
    }

    static List<Object> items(ArrayReference array, int from, int to,
                              Map<String, Object> heap, String cls, int depth) {
        List<Object> list = new ArrayList<>();
        if (to > from) {
            for (Value item : array.getValues(from, to - from)) list.add(value(item, heap, cls, depth + 1));
        }
        return list;
    }

    static String json(Object o) {
        if (o instanceof Map<?, ?> map) {
            StringJoiner j = new StringJoiner(",", "{", "}");
            map.forEach((k, v) -> j.add(json(String.valueOf(k)) + ":" + json(v)));
            return j.toString();
        }
        if (o instanceof List<?> list) {
            StringJoiner j = new StringJoiner(",", "[", "]");
            list.forEach(v -> j.add(json(v)));
            return j.toString();
        }
        if (o instanceof Number || o instanceof Boolean) return o.toString();
        StringBuilder s = new StringBuilder("\"");
        for (char c : String.valueOf(o).toCharArray()) {
            if (c == '"' || c == '\\') s.append('\\').append(c);
            else if (c == '\n') s.append("\\n");
            else if (c < 32 || c == '<') s.append(String.format("\\u%04x", (int) c));
            else s.append(c);
        }
        return s.append('"').toString();
    }
}
