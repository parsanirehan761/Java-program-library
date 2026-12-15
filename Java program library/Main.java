// Java Basic to Advanced Programming Library
// Menu:      java Main.java
// Run one:   java Main.java 46
// List all:  java Main.java list
// Database:  java -cp "lib/*" Main.java 123

import com.sun.net.httpserver.HttpServer;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.management.ManagementFactory;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.net.URL;
import java.net.URLClassLoader;
import java.net.UnknownHostException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;
import java.util.Stack;
import java.util.StringJoiner;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import javax.tools.ToolProvider;
import static java.lang.Math.max;
import static java.lang.Math.sqrt;

public class Main {

    @FunctionalInterface
    interface Code {
        void run(String[] args) throws Exception;
    }

    record Program(int id, String topic, String name, Code code) {}

    // ================= LEVEL 1: JAVA FUNDAMENTALS =================

    // ---------- Hello World ----------

    // [1] Hello World
    static class P001_HelloWorld {
        public static void main(String[] args) {
            System.out.println("Hello, World!");
        }
    }

    // [2] Print Formats
    static class P002_PrintFormats {
        public static void main(String[] args) {
            String name = "Java";
            int version = 21;
            System.out.print("Hello ");
            System.out.println("from " + name);
            System.out.printf("%s %d | %.3f | %08.2f%n", name, version, Math.PI, 42.5);
            System.out.println("Tab\tQuote\"Backslash\\");
            System.out.println(String.format("[%-8s][%8s]", "left", "right"));
        }
    }

    // [3] ASCII Banner
    static class P003_ASCIIBanner {
        public static void main(String[] args) {
            String banner = """
                 ##   ##   ##   ##   ##
                 ##  #  #  ##   ## #  #
                 ##  ####  ##   ## ####
              #  ##  #  #   ## ##  #  #
               ###   #  #    ###   #  #
              """;
            System.out.print(banner);
        }
    }

    // ---------- Variables and Data Types ----------

    // [4] Primitive Types
    static class P004_PrimitiveTypes {
        public static void main(String[] args) {
            byte b = 127;
            short s = 32_000;
            int i = 2_000_000;
            long l = 9_000_000_000L;
            float f = 3.14f;
            double d = 2.718281828;
            char c = 'J';
            boolean flag = true;
            System.out.println(b + " " + s + " " + i + " " + l);
            System.out.println(f + " " + d + " " + c + " " + flag);
        }
    }

    // [5] Type Ranges
    static class P005_TypeRanges {
        public static void main(String[] args) {
            System.out.println("byte  " + Byte.MIN_VALUE + " .. " + Byte.MAX_VALUE);
            System.out.println("short " + Short.MIN_VALUE + " .. " + Short.MAX_VALUE);
            System.out.println("int   " + Integer.MIN_VALUE + " .. " + Integer.MAX_VALUE);
            System.out.println("long  " + Long.MIN_VALUE + " .. " + Long.MAX_VALUE);
            int overflow = Integer.MAX_VALUE;
            overflow++;
            System.out.println("overflow -> " + overflow);
        }
    }

    // [6] Swap Two Variables
    // input: 7 42
    static class P006_SwapTwoVariables {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int a = in.nextInt(), b = in.nextInt();
            a ^= b;
            b ^= a;
            a ^= b;
            System.out.println(a + " " + b);
        }
    }

    // ---------- Operators ----------

    // [7] Arithmetic and Relational
    static class P007_ArithmeticAndRelational {
        public static void main(String[] args) {
            int a = 17, b = 5;
            System.out.println((a + b) + " " + (a - b) + " " + (a * b) + " " + (a / b) + " " + (a % b));
            System.out.println((a > b) + " " + (a == b) + " " + (a != b) + " " + (a <= b));
            System.out.println("floor mod: " + Math.floorMod(-17, 5) + ", remainder: " + (-17 % 5));
        }
    }

    // [8] Bitwise and Shift
    static class P008_BitwiseAndShift {
        static String bits(int x) {
            return String.format("%8s", Integer.toBinaryString(x & 0xFF)).replace(' ', '0');
        }

        public static void main(String[] args) {
            int a = 0b00101100, b = 0b00001010;
            System.out.println("a      " + bits(a));
            System.out.println("b      " + bits(b));
            System.out.println("a & b  " + bits(a & b));
            System.out.println("a | b  " + bits(a | b));
            System.out.println("a ^ b  " + bits(a ^ b));
            System.out.println("~a     " + bits(~a));
            System.out.println("a << 2 " + bits(a << 2));
            System.out.println("a >> 2 " + bits(a >> 2));
            System.out.println("-8 >>> 28 = " + (-8 >>> 28));
        }
    }

    // [9] Ternary and Short Circuit
    static class P009_TernaryAndShortCircuit {
        static boolean check(String label, boolean value) {
            System.out.println("evaluated " + label);
            return value;
        }

        public static void main(String[] args) {
            int x = 10;
            String parity = x % 2 == 0 ? "even" : "odd";
            System.out.println(parity);
            boolean r1 = check("A", false) && check("B", true);
            boolean r2 = check("C", true) || check("D", true);
            System.out.println(r1 + " " + r2);
            x += 5;
            x *= 2;
            System.out.println(x++ + " " + ++x);
        }
    }

    // ---------- User Input (Scanner) ----------

    // [10] Greet the User
    // input: Asha
    // input: 21
    static class P010_GreetTheUser {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            System.out.print("Name: ");
            String name = in.nextLine();
            System.out.print("Age: ");
            int age = in.nextInt();
            System.out.println();
            System.out.println("Hi " + name + ", next year you turn " + (age + 1));
        }
    }

    // [11] Sum Until End of Input
    // input: 4 8 15
    // input: 16 23 42
    static class P011_SumUntilEndOfInput {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            long sum = 0;
            int count = 0;
            while (in.hasNextInt()) {
                sum += in.nextInt();
                count++;
            }
            System.out.println("count=" + count + " sum=" + sum);
            System.out.printf("average=%.2f%n", count == 0 ? 0.0 : (double) sum / count);
        }
    }

    // [12] Fast Input Reader
    // input: 3
    // input: 10 20 30
    static class P012_FastInputReader {
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());
            long total = 0;
            for (int i = 0; i < n; i++) total += Long.parseLong(st.nextToken());
            System.out.println("total = " + total);
        }
    }

    // ---------- Type Casting ----------

    // [13] Widening and Narrowing
    static class P013_WideningAndNarrowing {
        public static void main(String[] args) {
            int i = 130;
            long l = i;
            double d = l;
            System.out.println(l + " " + d);
            System.out.println((byte) i);
            System.out.println((int) 9.99 + " " + (int) -9.99 + " " + Math.round(9.5));
            System.out.println((char) 65 + " " + (int) 'a');
            System.out.println(7 / 2 + " " + (double) 7 / 2);
        }
    }

    // [14] Parse Strings to Numbers
    static class P014_ParseStringsToNumbers {
        public static void main(String[] args) {
            int i = Integer.parseInt("123");
            double d = Double.parseDouble("45.5");
            System.out.println(i + d);
            System.out.println(String.valueOf(i) + d);
            System.out.println(Integer.parseInt("ff", 16) + " " + Integer.toString(255, 2));
            try {
                Integer.parseInt("12a");
            } catch (NumberFormatException e) {
                System.out.println("invalid: " + e.getMessage());
            }
        }
    }

    // ---------- If-Else ----------

    // [15] Grade Calculator
    // input: 82
    static class P015_GradeCalculator {
        public static void main(String[] args) {
            int m = new Scanner(System.in).nextInt();
            if (m < 0 || m > 100) System.out.println("Invalid");
            else if (m >= 90) System.out.println("A");
            else if (m >= 75) System.out.println("B");
            else if (m >= 60) System.out.println("C");
            else if (m >= 40) System.out.println("D");
            else System.out.println("F");
        }
    }

    // [16] Leap Year Checker
    // input: 2000
    static class P016_LeapYearChecker {
        public static void main(String[] args) {
            int y = new Scanner(System.in).nextInt();
            boolean leap = (y % 4 == 0 && y % 100 != 0) || y % 400 == 0;
            System.out.println(leap ? "Leap" : "Common");
        }
    }

    // [17] Largest of Three
    // input: 12 45 31
    static class P017_LargestOfThree {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int a = in.nextInt(), b = in.nextInt(), c = in.nextInt();
            int max = a;
            if (b > max) max = b;
            if (c > max) max = c;
            System.out.println(max);
        }
    }

    // ---------- Switch ----------

    // [18] Day of Week
    // input: 3
    static class P018_DayOfWeek {
        public static void main(String[] args) {
            int day = new Scanner(System.in).nextInt();
            String name = switch (day) {
                case 1 -> "Monday";
                case 2 -> "Tuesday";
                case 3 -> "Wednesday";
                case 4 -> "Thursday";
                case 5 -> "Friday";
                case 6, 7 -> "Weekend";
                default -> "Unknown";
            };
            System.out.println(name);
        }
    }

    // [19] Pattern Matching Switch
    static class P019_PatternMatchingSwitch {
        sealed interface Shape permits Circle, Rect {}
        record Circle(double r) implements Shape {}
        record Rect(double w, double h) implements Shape {}

        static String describe(Shape s) {
            return switch (s) {
                case Circle c when c.r() > 5 -> "big circle";
                case Circle c -> "circle r=" + c.r();
                case Rect(double w, double h) -> "rect area=" + w * h;
            };
        }

        public static void main(String[] args) {
            Shape[] shapes = {new Circle(2), new Circle(9), new Rect(3, 4)};
            for (Shape s : shapes) System.out.println(describe(s));
        }
    }

    // [20] Menu with Fall Through
    static class P020_MenuWithFallThrough {
        public static void main(String[] args) {
            for (int month : new int[] {2, 4, 7}) {
                int days;
                switch (month) {
                    case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                        days = 31;
                        break;
                    case 4: case 6: case 9: case 11:
                        days = 30;
                        break;
                    default:
                        days = 28;
                }
                System.out.println("month " + month + " has " + days + " days");
            }
        }
    }

    // ---------- Loops ----------

    // [21] For Loop Table
    // input: 7
    static class P021_ForLoopTable {
        public static void main(String[] args) {
            int n = new Scanner(System.in).nextInt();
            for (int i = 1; i <= 10; i++) {
                System.out.println(n + " x " + i + " = " + n * i);
            }
        }
    }

    // [22] While Loop Digit Sum
    // input: 98765
    static class P022_WhileLoopDigitSum {
        public static void main(String[] args) {
            long n = new Scanner(System.in).nextLong();
            long sum = 0, rev = 0;
            while (n > 0) {
                sum += n % 10;
                rev = rev * 10 + n % 10;
                n /= 10;
            }
            System.out.println(sum + " " + rev);
        }
    }

    // [23] Do While Menu
    // input: 1 1 2 3
    static class P023_DoWhileMenu {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int counter = 0, choice;
            do {
                choice = in.nextInt();
                if (choice == 1) System.out.println("counter = " + ++counter);
                else if (choice == 2) System.out.println("counter = " + --counter);
            } while (choice != 3);
            System.out.println("bye");
        }
    }

    // [24] Labelled Break and Continue
    static class P024_LabelledBreakAndContinue {
        public static void main(String[] args) {
            outer:
            for (int i = 1; i <= 5; i++) {
                for (int j = 1; j <= 5; j++) {
                    if (j > i) continue outer;
                    if (i * j > 8) break outer;
                    System.out.println(i + " * " + j + " = " + i * j);
                }
            }
        }
    }

    // [25] Prime Numbers up to N
    // input: 50
    static class P025_PrimeNumbersUpToN {
        public static void main(String[] args) {
            int n = new Scanner(System.in).nextInt();
            StringBuilder out = new StringBuilder();
            for (int i = 2; i <= n; i++) {
                boolean prime = true;
                for (int d = 2; d * d <= i && prime; d++) prime = i % d != 0;
                if (prime) out.append(i).append(' ');
            }
            System.out.println(out.toString().trim());
        }
    }

    // ---------- Pattern Programming ----------

    // [26] Star Pyramid
    // input: 5
    static class P026_StarPyramid {
        public static void main(String[] args) {
            int n = new Scanner(System.in).nextInt();
            for (int i = 1; i <= n; i++) {
                System.out.println(" ".repeat(n - i) + "*".repeat(2 * i - 1));
            }
        }
    }

    // [27] Diamond
    static class P027_Diamond {
        public static void main(String[] args) {
            int n = 5;
            for (int i = -n + 1; i < n; i++) {
                int k = n - Math.abs(i);
                for (int s = 0; s < n - k; s++) System.out.print(' ');
                for (int s = 0; s < 2 * k - 1; s++) System.out.print('*');
                System.out.println();
            }
        }
    }

    // [28] Pascal Triangle
    // input: 6
    static class P028_PascalTriangle {
        public static void main(String[] args) {
            int n = new Scanner(System.in).nextInt();
            for (int i = 0; i < n; i++) {
                long c = 1;
                StringBuilder row = new StringBuilder();
                for (int j = 0; j <= i; j++) {
                    row.append(c).append(' ');
                    c = c * (i - j) / (j + 1);
                }
                System.out.println(row.toString().trim());
            }
        }
    }

    // [29] Floyd and Number Pyramid
    static class P029_FloydAndNumberPyramid {
        public static void main(String[] args) {
            int value = 1;
            for (int i = 1; i <= 4; i++) {
                for (int j = 1; j <= i; j++) System.out.printf("%3d", value++);
                System.out.println();
            }
            for (int i = 1; i <= 4; i++) {
                System.out.print(" ".repeat(4 - i));
                for (int j = 1; j <= i; j++) System.out.print(j);
                for (int j = i - 1; j >= 1; j--) System.out.print(j);
                System.out.println();
            }
        }
    }

    // [30] Hollow Butterfly
    static class P030_HollowButterfly {
        public static void main(String[] args) {
            int n = 5;
            for (int i = 1; i <= 2 * n; i++) {
                int k = i <= n ? i : 2 * n - i + 1;
                StringBuilder line = new StringBuilder();
                for (int j = 1; j <= 2 * n; j++) {
                    boolean edge = j == 1 || j == 2 * n || j == k || j == 2 * n - k + 1;
                    line.append(edge ? '*' : ' ');
                }
                System.out.println(line);
            }
        }
    }

    // ================= LEVEL 2: CORE JAVA =================

    // ---------- Methods ----------

    // [31] Method Overloading
    static class P031_MethodOverloading {
        static int add(int a, int b) { return a + b; }
        static int add(int a, int b, int c) { return a + b + c; }
        static double add(double a, double b) { return a + b; }
        static String add(String a, String b) { return a + b; }

        public static void main(String[] args) {
            System.out.println(add(2, 3));
            System.out.println(add(2, 3, 4));
            System.out.println(add(2.5, 3.5));
            System.out.println(add("Ja", "va"));
        }
    }

    // [32] Varargs
    static class P032_Varargs {
        static int max(int first, int... rest) {
            int best = first;
            for (int v : rest) best = Math.max(best, v);
            return best;
        }

        public static void main(String[] args) {
            System.out.println(max(3));
            System.out.println(max(3, 9, 1));
            System.out.println(max(-5, -2, -8, -1));
        }
    }

    // [33] Pass by Value
    static class P033_PassByValue {
        static void change(int x) { x = 100; }
        static void mutate(int[] a) { a[0] = 100; }
        static void reassign(int[] a) { a = new int[] {7, 7}; }

        public static void main(String[] args) {
            int x = 1;
            int[] arr = {1, 2, 3};
            change(x);
            System.out.println(x);
            mutate(arr);
            System.out.println(Arrays.toString(arr));
            reassign(arr);
            System.out.println(Arrays.toString(arr));
        }
    }

    // ---------- Arrays ----------

    // [34] Array Statistics
    // input: 5
    // input: 14 3 27 9 11
    static class P034_ArrayStatistics {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int[] a = new int[in.nextInt()];
            for (int i = 0; i < a.length; i++) a[i] = in.nextInt();
            int min = a[0], max = a[0], sum = 0;
            for (int v : a) {
                min = Math.min(min, v);
                max = Math.max(max, v);
                sum += v;
            }
            System.out.println("min=" + min + " max=" + max + " sum=" + sum);
        }
    }

    // [35] Reverse and Rotate
    static class P035_ReverseAndRotate {
        static void reverse(int[] a, int i, int j) {
            while (i < j) {
                int t = a[i];
                a[i++] = a[j];
                a[j--] = t;
            }
        }

        public static void main(String[] args) {
            int[] a = {1, 2, 3, 4, 5, 6, 7};
            int k = 3;
            reverse(a, 0, a.length - 1);
            reverse(a, 0, k - 1);
            reverse(a, k, a.length - 1);
            System.out.println("rotated right by " + k + ": " + Arrays.toString(a));
        }
    }

    // [36] Arrays Utility Class
    static class P036_ArraysUtilityClass {
        public static void main(String[] args) {
            int[] a = {9, 4, 7, 1, 8};
            int[] copy = Arrays.copyOf(a, a.length);
            Arrays.sort(copy);
            System.out.println(Arrays.toString(a));
            System.out.println(Arrays.toString(copy));
            System.out.println("index of 7: " + Arrays.binarySearch(copy, 7));
            int[] filled = new int[4];
            Arrays.fill(filled, 5);
            System.out.println(Arrays.toString(filled));
            System.out.println(Arrays.equals(a, copy));
        }
    }

    // ---------- 2D Arrays ----------

    // [37] Matrix Multiplication
    // input: 1 2 3 4
    // input: 5 6 7 8
    static class P037_MatrixMultiplication {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int[][] a = new int[2][2], b = new int[2][2], c = new int[2][2];
            for (int[] row : a) for (int j = 0; j < 2; j++) row[j] = in.nextInt();
            for (int[] row : b) for (int j = 0; j < 2; j++) row[j] = in.nextInt();
            for (int i = 0; i < 2; i++)
                for (int j = 0; j < 2; j++)
                    for (int k = 0; k < 2; k++) c[i][j] += a[i][k] * b[k][j];
            for (int[] row : c) System.out.println(row[0] + " " + row[1]);
        }
    }

    // [38] Spiral Traversal
    static class P038_SpiralTraversal {
        public static void main(String[] args) {
            int[][] m = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
            int top = 0, bottom = m.length - 1, left = 0, right = m[0].length - 1;
            StringBuilder out = new StringBuilder();
            while (top <= bottom && left <= right) {
                for (int j = left; j <= right; j++) out.append(m[top][j]).append(' ');
                top++;
                for (int i = top; i <= bottom; i++) out.append(m[i][right]).append(' ');
                right--;
                if (top <= bottom) {
                    for (int j = right; j >= left; j--) out.append(m[bottom][j]).append(' ');
                    bottom--;
                }
                if (left <= right) {
                    for (int i = bottom; i >= top; i--) out.append(m[i][left]).append(' ');
                    left++;
                }
            }
            System.out.println(out.toString().trim());
        }
    }

    // [39] Transpose and Jagged Array
    static class P039_TransposeAndJaggedArray {
        public static void main(String[] args) {
            int[][] m = {{1, 2, 3}, {4, 5, 6}};
            int[][] t = new int[3][2];
            for (int i = 0; i < 2; i++)
                for (int j = 0; j < 3; j++) t[j][i] = m[i][j];
            System.out.println(Arrays.deepToString(t));

            int[][] jagged = new int[4][];
            for (int i = 0; i < jagged.length; i++) {
                jagged[i] = new int[i + 1];
                Arrays.fill(jagged[i], i + 1);
            }
            for (int[] row : jagged) System.out.println(Arrays.toString(row));
        }
    }

    // ---------- Strings ----------

    // [40] String Methods
    static class P040_StringMethods {
        public static void main(String[] args) {
            String s = "  Java Programming  ";
            String t = s.strip();
            System.out.println(t + "|" + t.length());
            System.out.println(t.toUpperCase() + " " + t.toLowerCase());
            System.out.println(t.charAt(0) + " " + t.indexOf('a') + " " + t.lastIndexOf('g'));
            System.out.println(t.substring(5, 12) + " " + t.replace('a', '@'));
            System.out.println(String.join("-", t.split("\\s+")));
            System.out.println(t.contains("gram") + " " + t.startsWith("Ja"));
        }
    }

    // [41] Palindrome Checker
    // input: A man, a plan, a canal: Panama
    static class P041_PalindromeChecker {
        public static void main(String[] args) {
            String s = new Scanner(System.in).nextLine().toLowerCase().replaceAll("[^a-z]", "");
            int i = 0, j = s.length() - 1;
            while (i < j && s.charAt(i) == s.charAt(j)) {
                i++;
                j--;
            }
            System.out.println(i >= j ? "Palindrome" : "Not palindrome");
        }
    }

    // [42] Anagram and Frequency
    // input: listen silent
    static class P042_AnagramAndFrequency {
        static String sorted(String s) {
            char[] c = s.toLowerCase().toCharArray();
            Arrays.sort(c);
            return new String(c);
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            System.out.println(sorted(in.next()).equals(sorted(in.next())));
        }
    }

    // [43] String Pool and Equality
    static class P043_StringPoolAndEquality {
        public static void main(String[] args) {
            String a = "java";
            String b = "java";
            String c = new String("java");
            System.out.println(a == b);
            System.out.println(a == c);
            System.out.println(a.equals(c));
            System.out.println(a == c.intern());
        }
    }

    // ---------- StringBuilder ----------

    // [44] StringBuilder Operations
    static class P044_StringBuilderOperations {
        public static void main(String[] args) {
            StringBuilder sb = new StringBuilder("Java");
            sb.append(" Rocks").insert(0, ">> ");
            System.out.println(sb);
            sb.replace(8, 13, "Rules");
            System.out.println(sb);
            sb.delete(0, 3).reverse();
            System.out.println(sb);
            sb.reverse().setCharAt(0, 'j');
            System.out.println(sb + " length=" + sb.length());
        }
    }

    // [45] Run Length Encoding
    // input: aaabccdddd
    static class P045_RunLengthEncoding {
        public static void main(String[] args) {
            String s = new Scanner(System.in).next();
            StringBuilder out = new StringBuilder();
            for (int i = 0, j; i < s.length(); i = j) {
                for (j = i; j < s.length() && s.charAt(j) == s.charAt(i); j++) { }
                out.append(s.charAt(i)).append(j - i);
            }
            System.out.println(out);
        }
    }

    // ---------- Recursion ----------

    // [46] Factorial
    // input: 6
    static class P046_Factorial {
        static long factorial(int n) {
            return n <= 1 ? 1 : n * factorial(n - 1);
        }

        public static void main(String[] args) {
            System.out.println(factorial(new Scanner(System.in).nextInt()));
        }
    }

    // [47] Fibonacci
    static class P047_Fibonacci {
        static int fib(int n) {
            if (n < 2) return n;
            return fib(n - 1) + fib(n - 2);
        }

        public static void main(String[] args) {
            for (int i = 0; i < 10; i++) System.out.print(fib(i) + " ");
            System.out.println();
        }
    }

    // [48] Tower of Hanoi
    // input: 3
    static class P048_TowerOfHanoi {
        static int moves = 0;

        static void hanoi(int n, char from, char to, char via) {
            if (n == 0) return;
            hanoi(n - 1, from, via, to);
            System.out.println("disk " + n + ": " + from + " -> " + to);
            moves++;
            hanoi(n - 1, via, to, from);
        }

        public static void main(String[] args) {
            hanoi(new Scanner(System.in).nextInt(), 'A', 'C', 'B');
            System.out.println(moves + " moves");
        }
    }

    // [49] Power Set
    static class P049_PowerSet {
        static void subsets(String s, int i, String chosen) {
            if (i == s.length()) {
                System.out.println("{" + chosen + "}");
                return;
            }
            subsets(s, i + 1, chosen + s.charAt(i));
            subsets(s, i + 1, chosen);
        }

        public static void main(String[] args) {
            subsets("abc", 0, "");
        }
    }

    // ---------- Classes and Objects ----------

    // [50] Student Objects
    static class P050_StudentObjects {
        public static void main(String[] args) {
            Student a = new Student();
            a.name = "Ravi";
            a.marks = 88;
            Student b = a;
            b.marks = 95;
            a.print();
            System.out.println(a == b);
        }


        static class Student {
            String name;
            int marks;

            void print() {
                System.out.println(name + " scored " + marks);
            }
        }
    }

    // [51] equals hashCode toString
    static class P051_EqualsHashCodeToString {
        public static void main(String[] args) {
            Point p = new Point(1, 2), q = new Point(1, 2);
            System.out.println(p);
            System.out.println((p == q) + " " + p.equals(q));
            Set<Point> set = new HashSet<>();
            set.add(p);
            set.add(q);
            System.out.println("set size = " + set.size());
        }


        static class Point {
            private final int x, y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                return o instanceof Point p && p.x == x && p.y == y;
            }

            @Override
            public int hashCode() {
                return Objects.hash(x, y);
            }

            @Override
            public String toString() {
                return "Point(" + x + ", " + y + ")";
            }
        }
    }

    // ---------- Constructors ----------

    // [52] Constructor Chaining
    static class P052_ConstructorChaining {
        public static void main(String[] args) {
            System.out.println(new Box());
            System.out.println(new Box(2));
            System.out.println(new Box(1, 2, 3));
        }


        static class Box {
            final int w, h, d;

            Box() {
                this(1);
            }

            Box(int side) {
                this(side, side, side);
            }

            Box(int w, int h, int d) {
                this.w = w;
                this.h = h;
                this.d = d;
            }

            @Override
            public String toString() {
                return w + "x" + h + "x" + d + " volume=" + w * h * d;
            }
        }
    }

    // [53] Copy Constructor
    static class P053_CopyConstructor {
        public static void main(String[] args) {
            Playlist rock = new Playlist("Rock");
            rock.songs.add("Intro");
            Playlist copy = new Playlist(rock);
            copy.songs.add("Outro");
            System.out.println(rock.name + " " + rock.songs);
            System.out.println(copy.name + " " + copy.songs);
        }


        static class Playlist {
            String name;
            List<String> songs;

            Playlist(String name) {
                this.name = name;
                this.songs = new ArrayList<>();
            }

            Playlist(Playlist other) {
                this.name = other.name + " (copy)";
                this.songs = new ArrayList<>(other.songs);
            }
        }
    }

    // ---------- Static and Final ----------

    // [54] Static Counter
    static class P054_StaticCounter {
        public static void main(String[] args) {
            Ticket a = new Ticket(), b = new Ticket(), c = new Ticket();
            System.out.println(a.id + " " + b.id + " " + c.id);
            System.out.println("issued: " + Ticket.issued());
        }


        static class Ticket {
            private static int counter;
            final int id;

            static {
                counter = 1000;
                System.out.println("class loaded");
            }

            Ticket() {
                id = ++counter;
            }

            static int issued() {
                return counter - 1000;
            }
        }
    }

    // [55] Final Fields and Constants
    static class P055_FinalFieldsAndConstants {
        static final double TAX_RATE = 0.18;

        public static void main(String[] args) {
            final int price = 500;
            System.out.println("total = " + (price + price * TAX_RATE));

            final List<String> log = new ArrayList<>();
            log.add("start");
            log.add("stop");
            System.out.println(log);

            List<String> frozen = List.copyOf(log);
            try {
                frozen.add("again");
            } catch (UnsupportedOperationException e) {
                System.out.println("immutable list");
            }
        }
    }

    // ---------- Encapsulation ----------

    // [56] Bank Account Guard
    static class P056_BankAccountGuard {
        public static void main(String[] args) {
            Account acc = new Account(1000);
            acc.deposit(500);
            System.out.println(acc.withdraw(2000));
            System.out.println(acc.withdraw(300));
            System.out.println(acc.getBalance());
            try {
                acc.deposit(-1);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }


        static class Account {
            private double balance;

            Account(double opening) {
                balance = opening;
            }

            void deposit(double amount) {
                if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
                balance += amount;
            }

            boolean withdraw(double amount) {
                if (amount <= 0 || amount > balance) return false;
                balance -= amount;
                return true;
            }

            double getBalance() {
                return balance;
            }
        }
    }

    // [57] Immutable Class
    static class P057_ImmutableClass {
        public static void main(String[] args) {
            Money a = new Money(100, "INR");
            Money b = a.plus(new Money(50, "INR"));
            System.out.println(a + " " + b);
            Temperature t = new Temperature(25);
            System.out.println(t.celsius() + "C = " + t.fahrenheit() + "F");
        }


        static final class Money {
            private final long amount;
            private final String currency;

            Money(long amount, String currency) {
                this.amount = amount;
                this.currency = currency;
            }

            Money plus(Money other) {
                if (!currency.equals(other.currency)) throw new IllegalArgumentException("currency mismatch");
                return new Money(amount + other.amount, currency);
            }

            @Override
            public String toString() {
                return currency + " " + amount;
            }
        }

        record Temperature(double celsius) {
            Temperature {
                if (celsius < -273.15) throw new IllegalArgumentException("below absolute zero");
            }

            double fahrenheit() {
                return celsius * 9 / 5 + 32;
            }
        }
    }

    // ---------- Inheritance ----------

    // [58] Multilevel Inheritance
    static class P058_MultilevelInheritance {
        public static void main(String[] args) {
            Puppy p = new Puppy();
            p.eat();
            p.bark();
            p.play();
            System.out.println(p instanceof Animal);
        }


        static class Animal {
            void eat() { System.out.println("eating"); }
        }

        static class Dog extends Animal {
            void bark() { System.out.println("woof"); }
        }

        static class Puppy extends Dog {
            void play() { System.out.println("playing"); }
        }
    }

    // [59] super Keyword
    static class P059_SuperKeyword {
        public static void main(String[] args) {
            Manager m = new Manager("Meera", 90000, 15000);
            System.out.println(m.describe());
        }


        static class Employee {
            protected final String name;
            protected final int salary;

            Employee(String name, int salary) {
                this.name = name;
                this.salary = salary;
                System.out.println("Employee constructor");
            }

            String describe() {
                return name + " earns " + salary;
            }
        }

        static class Manager extends Employee {
            private final int bonus;

            Manager(String name, int salary, int bonus) {
                super(name, salary);
                this.bonus = bonus;
                System.out.println("Manager constructor");
            }

            @Override
            String describe() {
                return super.describe() + " + bonus " + bonus;
            }
        }
    }

    // ---------- Polymorphism ----------

    // [60] Runtime Dispatch
    static class P060_RuntimeDispatch {
        public static void main(String[] args) {
            Shape[] shapes = {new Circle(3), new Square(4), new Triangle(3, 8)};
            double total = 0;
            for (Shape s : shapes) {
                System.out.printf("%s %.2f%n", s.getClass().getSimpleName(), s.area());
                total += s.area();
            }
            System.out.printf("total %.2f%n", total);
        }


        static abstract class Shape {
            abstract double area();
        }

        static class Circle extends Shape {
            double r;
            Circle(double r) { this.r = r; }
            double area() { return Math.PI * r * r; }
        }

        static class Square extends Shape {
            double a;
            Square(double a) { this.a = a; }
            double area() { return a * a; }
        }

        static class Triangle extends Shape {
            double b, h;
            Triangle(double b, double h) { this.b = b; this.h = h; }
            double area() { return 0.5 * b * h; }
        }
    }

    // [61] Overload vs Override
    static class P061_OverloadVsOverride {
        static void visit(Object o) { System.out.println("visit(Object)"); }
        static void visit(String s) { System.out.println("visit(String)"); }

        public static void main(String[] args) {
            Object o = "text";
            visit(o);
            visit("text");

            Base b = new Derived();
            System.out.println(b.name + " " + b.who() + " " + Base.kind());
        }


        static class Base {
            String name = "base-field";
            String who() { return "Base.who"; }
            static String kind() { return "Base.kind"; }
        }

        static class Derived extends Base {
            String name = "derived-field";
            @Override
            String who() { return "Derived.who"; }
            static String kind() { return "Derived.kind"; }
        }
    }

    // ---------- Abstraction ----------

    // [62] Payment Gateway
    static class P062_PaymentGateway {
        public static void main(String[] args) {
            Payment[] payments = {new Card(), new Upi()};
            for (Payment p : payments) p.process(250);
        }


        static abstract class Payment {
            final void process(int amount) {
                validate(amount);
                pay(amount);
                System.out.println("receipt sent");
            }

            void validate(int amount) {
                if (amount <= 0) throw new IllegalArgumentException("bad amount");
            }

            abstract void pay(int amount);
        }

        static class Card extends Payment {
            void pay(int amount) { System.out.println("card charged " + amount); }
        }

        static class Upi extends Payment {
            void pay(int amount) { System.out.println("UPI transfer " + amount); }
        }
    }

    // [63] Abstract Game Loop
    static class P063_AbstractGameLoop {
        public static void main(String[] args) {
            new Countdown().run();
        }


        static abstract class Game {
            protected int turn;

            abstract boolean isOver();
            abstract void playTurn();

            void run() {
                while (!isOver()) {
                    turn++;
                    playTurn();
                }
                System.out.println("game over after " + turn + " turns");
            }
        }

        static class Countdown extends Game {
            private int value = 10;

            boolean isOver() { return value <= 0; }

            void playTurn() {
                value -= turn;
                System.out.println("turn " + turn + " value " + value);
            }
        }
    }

    // ---------- Interfaces ----------

    // [64] Multiple Interfaces
    static class P064_MultipleInterfaces {
        public static void main(String[] args) {
            Duck d = new Duck();
            d.fly();
            d.swim();
            Flyer f = d;
            f.land();
        }


        interface Flyer {
            void fly();
            default void land() { System.out.println("landing"); }
        }

        interface Swimmer {
            void swim();
        }

        static class Duck implements Flyer, Swimmer {
            public void fly() { System.out.println("duck flies"); }
            public void swim() { System.out.println("duck swims"); }
        }
    }

    // [65] Default Method Conflict
    static class P065_DefaultMethodConflict {
        public static void main(String[] args) {
            new Device().start();
            System.out.println(Camera.of(12));
        }


        interface Camera {
            default void start() { System.out.println("camera on"); }
            static String of(int mp) { return mp + "MP camera"; }
        }

        interface Phone {
            default void start() { System.out.println("phone on"); }
        }

        static class Device implements Camera, Phone {
            @Override
            public void start() {
                Camera.super.start();
                Phone.super.start();
                System.out.println("device ready");
            }
        }
    }

    // [66] Comparable and Comparator
    static class P066_ComparableAndComparator {
        record Player(String name, int score) implements Comparable<Player> {
            public int compareTo(Player o) {
                return Integer.compare(o.score, score);
            }
        }

        public static void main(String[] args) {
            Player[] team = {new Player("Kai", 40), new Player("Ana", 75), new Player("Bo", 75)};
            Arrays.sort(team);
            System.out.println(Arrays.toString(team));
            Arrays.sort(team, Comparator.comparing(Player::name));
            System.out.println(Arrays.toString(team));
        }
    }

    // ---------- Packages ----------

    // [67] Using Standard Packages
    static class P067_UsingStandardPackages {
        public static void main(String[] args) {
            StringJoiner j = new StringJoiner(", ", "[", "]");
            j.add("java.util").add("java.time");
            System.out.println(j);
            System.out.println(LocalDate.of(2026, 1, 31).plusMonths(1));
            System.out.println(sqrt(max(16, 9)));
            java.math.BigInteger big = java.math.BigInteger.TWO.pow(100);
            System.out.println(big);
        }
    }

    // [68] Build a Package at Runtime
    static class P068_BuildAPackageAtRuntime {
        public static void main(String[] args) throws Exception {
            Path root = Files.createTempDirectory("pkg");
            Path dir = Files.createDirectories(root.resolve("com/demo/util"));
            Path file = dir.resolve("Greeter.java");
            Files.writeString(file, """
                package com.demo.util;

                public class Greeter {
                    public static String greet(String who) {
                        return "Hello from com.demo.util, " + who;
                    }
                }
                """);
            int code = ToolProvider.getSystemJavaCompiler()
                    .run(null, null, null, "-d", root.toString(), file.toString());
            System.out.println("compile exit code " + code);
            try (URLClassLoader loader = new URLClassLoader(new URL[] {root.toUri().toURL()})) {
                Class<?> c = loader.loadClass("com.demo.util.Greeter");
                System.out.println(c.getPackageName());
                System.out.println(c.getMethod("greet", String.class).invoke(null, "Java"));
            }
        }
    }

    // ================= LEVEL 3: INTERMEDIATE JAVA =================

    // ---------- Exception Handling ----------

    // [69] try catch finally
    // input: 10 0
    static class P069_TryCatchFinally {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int a = in.nextInt(), b = in.nextInt();
            try {
                System.out.println(a / b);
            } catch (ArithmeticException e) {
                System.out.println("caught: " + e.getMessage());
            } finally {
                System.out.println("finally always runs");
            }
        }
    }

    // [70] Multi Catch and Stack Trace
    static class P070_MultiCatchAndStackTrace {
        static void level3(String s) { System.out.println(s.length()); }
        static void level2(String s) { level3(s); }

        public static void main(String[] args) {
            Object[] tests = {new int[2], null, "7x"};
            for (Object t : tests) {
                try {
                    if (t instanceof int[] a) a[5] = 1;
                    else if (t == null) level2(null);
                    else Integer.parseInt((String) t);
                } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
                    System.out.println(e.getClass().getSimpleName());
                } catch (NullPointerException e) {
                    System.out.println("NPE inside " + e.getStackTrace()[0].getMethodName());
                }
            }
        }
    }

    // [71] try with resources
    static class P071_TryWithResources {
        static class Resource implements AutoCloseable {
            private final String name;

            Resource(String name) {
                this.name = name;
                System.out.println("open " + name);
            }

            @Override
            public void close() {
                System.out.println("close " + name);
            }
        }

        public static void main(String[] args) {
            try (Resource a = new Resource("A"); Resource b = new Resource("B")) {
                System.out.println("working");
                throw new IllegalStateException("boom");
            } catch (IllegalStateException e) {
                System.out.println("caught " + e.getMessage());
            }
        }
    }

    // ---------- Custom Exceptions ----------

    // [72] Insufficient Funds Exception
    static class P072_InsufficientFundsException {
        static class InsufficientFundsException extends Exception {
            final int shortBy;

            InsufficientFundsException(int shortBy) {
                super("insufficient funds, short by " + shortBy);
                this.shortBy = shortBy;
            }
        }

        static int withdraw(int balance, int amount) throws InsufficientFundsException {
            if (amount > balance) throw new InsufficientFundsException(amount - balance);
            return balance - amount;
        }

        public static void main(String[] args) {
            try {
                int left = withdraw(500, 200);
                System.out.println("left " + left);
                withdraw(left, 1000);
            } catch (InsufficientFundsException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // [73] Exception Chaining
    static class P073_ExceptionChaining {
        static class ConfigException extends RuntimeException {
            ConfigException(String message, Throwable cause) {
                super(message, cause);
            }
        }

        static int port(String raw) {
            try {
                return Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                throw new ConfigException("bad port: " + raw, e);
            }
        }

        public static void main(String[] args) {
            System.out.println(port("8080"));
            try {
                port("eighty");
            } catch (ConfigException e) {
                System.out.println(e.getMessage());
                System.out.println("cause: " + e.getCause().getClass().getSimpleName());
            }
        }
    }

    // ---------- Collections Framework ----------

    // [74] Collections Utility
    static class P074_CollectionsUtility {
        public static void main(String[] args) {
            List<Integer> n = new ArrayList<>(List.of(5, 1, 4, 1, 3));
            Collections.sort(n);
            System.out.println(n);
            Collections.reverse(n);
            System.out.println(n);
            System.out.println(Collections.max(n) + " " + Collections.min(n));
            System.out.println(Collections.frequency(n, 1));
            Collections.swap(n, 0, 4);
            System.out.println(n);
        }
    }

    // [75] TreeMap and TreeSet
    static class P075_TreeMapAndTreeSet {
        public static void main(String[] args) {
            TreeSet<Integer> set = new TreeSet<>(List.of(40, 10, 30, 20));
            System.out.println(set + " floor(25)=" + set.floor(25) + " ceiling(25)=" + set.ceiling(25));
            System.out.println(set.headSet(30) + " " + set.tailSet(30));

            TreeMap<String, Integer> map = new TreeMap<>();
            map.put("pear", 3);
            map.put("apple", 5);
            map.put("mango", 7);
            System.out.println(map);
            System.out.println(map.firstKey() + " " + map.higherKey("apple"));
        }
    }

    // [76] PriorityQueue Scheduling
    static class P076_PriorityQueueScheduling {
        record Task(String name, int priority) {}

        public static void main(String[] args) {
            PriorityQueue<Task> q = new PriorityQueue<>(Comparator.comparingInt(Task::priority));
            q.add(new Task("email", 3));
            q.add(new Task("outage", 1));
            q.add(new Task("review", 2));
            while (!q.isEmpty()) System.out.println(q.poll().name());
        }
    }

    // ---------- ArrayList ----------

    // [77] ArrayList CRUD
    static class P077_ArrayListCRUD {
        public static void main(String[] args) {
            List<String> list = new ArrayList<>();
            list.add("Java");
            list.add("Python");
            list.add(1, "Go");
            System.out.println(list);
            list.set(2, "Rust");
            list.remove("Go");
            System.out.println(list + " size=" + list.size());
            System.out.println(list.get(0) + " " + list.contains("Rust") + " " + list.indexOf("Rust"));
            for (String s : list) System.out.println("- " + s);
        }
    }

    // [78] Iterator and removeIf
    static class P078_IteratorAndRemoveIf {
        public static void main(String[] args) {
            List<Integer> nums = new ArrayList<>();
            for (int i = 1; i <= 12; i++) nums.add(i);
            for (Iterator<Integer> it = nums.iterator(); it.hasNext(); ) {
                if (it.next() % 3 == 0) it.remove();
            }
            System.out.println(nums);
            nums.removeIf(x -> x % 2 == 0);
            System.out.println(nums);
            nums.replaceAll(x -> x * x);
            System.out.println(nums);
            nums.remove(Integer.valueOf(25));
            nums.remove(0);
            System.out.println(nums);
        }
    }

    // ---------- LinkedList ----------

    // [79] LinkedList as Deque
    static class P079_LinkedListAsDeque {
        public static void main(String[] args) {
            LinkedList<String> list = new LinkedList<>();
            list.add("B");
            list.addFirst("A");
            list.addLast("C");
            System.out.println(list);
            System.out.println(list.getFirst() + " " + list.getLast());
            list.removeFirst();
            list.removeLast();
            System.out.println(list + " peek=" + list.peek());
        }
    }

    // [80] ListIterator Editing
    static class P080_ListIteratorEditing {
        public static void main(String[] args) {
            LinkedList<Integer> list = new LinkedList<>(List.of(1, 2, 3, 4));
            ListIterator<Integer> it = list.listIterator();
            while (it.hasNext()) {
                int v = it.next();
                if (v % 2 == 0) it.add(v * 10);
                else it.set(v * 100);
            }
            System.out.println(list);
            while (it.hasPrevious()) System.out.print(it.previous() + " ");
            System.out.println();
        }
    }

    // ---------- HashMap ----------

    // [81] Word Frequency
    // input: to be or not to be
    static class P081_WordFrequency {
        public static void main(String[] args) {
            Map<String, Integer> freq = new TreeMap<>();
            for (String w : new Scanner(System.in).nextLine().trim().split("\\s+")) {
                freq.merge(w, 1, Integer::sum);
            }
            freq.forEach((w, c) -> System.out.println(w + "=" + c));
        }
    }

    // [82] HashMap Operations
    static class P082_HashMapOperations {
        public static void main(String[] args) {
            Map<Integer, String> users = new HashMap<>();
            users.put(1, "Asha");
            users.put(2, "Ben");
            users.putIfAbsent(2, "Zed");
            users.computeIfAbsent(3, id -> "user" + id);
            users.computeIfPresent(1, (id, n) -> n.toUpperCase());
            System.out.println(users);
            System.out.println(users.getOrDefault(9, "nobody"));
            for (Map.Entry<Integer, String> e : users.entrySet()) {
                System.out.println(e.getKey() + " -> " + e.getValue());
            }
            users.remove(2);
            System.out.println(users.containsKey(2) + " " + users.containsValue("ASHA"));
        }
    }

    // [83] LRU Cache with LinkedHashMap
    static class P083_LRUCacheWithLinkedHashMap {
        static class LruCache<K, V> extends LinkedHashMap<K, V> {
            private static final long serialVersionUID = 1L;
            private final int capacity;

            LruCache(int capacity) {
                super(16, 0.75f, true);
                this.capacity = capacity;
            }

            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > capacity;
            }
        }

        public static void main(String[] args) {
            LruCache<String, Integer> cache = new LruCache<>(2);
            cache.put("a", 1);
            cache.put("b", 2);
            cache.get("a");
            cache.put("c", 3);
            System.out.println(cache.keySet());
        }
    }

    // ---------- HashSet ----------

    // [84] Set Algebra
    static class P084_SetAlgebra {
        public static void main(String[] args) {
            Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4));
            Set<Integer> b = new HashSet<>(List.of(3, 4, 5, 6));
            Set<Integer> union = new HashSet<>(a);
            union.addAll(b);
            Set<Integer> inter = new HashSet<>(a);
            inter.retainAll(b);
            Set<Integer> diff = new HashSet<>(a);
            diff.removeAll(b);
            System.out.println("union " + union);
            System.out.println("intersection " + inter);
            System.out.println("difference " + diff);
        }
    }

    // [85] First Duplicate
    // input: 5 1 9 3 1 5
    static class P085_FirstDuplicate {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            Set<Integer> seen = new HashSet<>();
            int answer = -1;
            while (in.hasNextInt()) {
                int v = in.nextInt();
                if (!seen.add(v)) {
                    answer = v;
                    break;
                }
            }
            System.out.println(answer);
        }
    }

    // ---------- Stack ----------

    // [86] Balanced Brackets
    // input: {[()()]}
    static class P086_BalancedBrackets {
        public static void main(String[] args) {
            Deque<Character> stack = new ArrayDeque<>();
            boolean ok = true;
            for (char c : new Scanner(System.in).next().toCharArray()) {
                if ("([{".indexOf(c) >= 0) stack.push(c);
                else ok &= !stack.isEmpty() && "([{".indexOf(stack.pop()) == ")]}".indexOf(c);
            }
            System.out.println(ok && stack.isEmpty() ? "Balanced" : "Unbalanced");
        }
    }

    // [87] Stack Push Pop
    static class P087_StackPushPop {
        public static void main(String[] args) {
            Stack<Integer> s = new Stack<>();
            for (int i = 1; i <= 4; i++) {
                s.push(i * 10);
                System.out.println("push " + s);
            }
            System.out.println("peek " + s.peek() + ", search(10) " + s.search(10));
            while (!s.isEmpty()) System.out.println("pop " + s.pop() + " " + s);
        }
    }

    // ---------- Queue ----------

    // [88] Ticket Queue
    static class P088_TicketQueue {
        public static void main(String[] args) {
            Queue<String> q = new ArrayDeque<>();
            q.offer("Ann");
            q.offer("Bob");
            q.offer("Cy");
            System.out.println("front " + q.peek());
            while (!q.isEmpty()) System.out.println("serving " + q.poll() + ", waiting " + q);
        }
    }

    // [89] Round Robin Scheduler
    static class P089_RoundRobinScheduler {
        record Job(String id, int remaining) {}

        public static void main(String[] args) {
            Deque<Job> q = new ArrayDeque<>();
            q.add(new Job("P1", 7));
            q.add(new Job("P2", 3));
            q.add(new Job("P3", 5));
            int time = 0, quantum = 3;
            while (!q.isEmpty()) {
                Job j = q.poll();
                int run = Math.min(quantum, j.remaining());
                time += run;
                if (j.remaining() > run) q.add(new Job(j.id(), j.remaining() - run));
                else System.out.println(j.id() + " done at t=" + time);
            }
        }
    }

    // ---------- Generics ----------

    // [90] Generic Pair and Method
    static class P090_GenericPairAndMethod {
        record Pair<A, B>(A first, B second) {}

        static <T extends Comparable<T>> T max(T[] items) {
            T best = items[0];
            for (T item : items) if (item.compareTo(best) > 0) best = item;
            return best;
        }

        public static void main(String[] args) {
            Pair<String, Integer> p = new Pair<>("age", 30);
            System.out.println(p);
            System.out.println(max(new Integer[] {3, 11, 7}));
            System.out.println(max(new String[] {"pear", "apple", "zoo"}));
        }
    }

    // [91] Wildcards
    static class P091_Wildcards {
        static double sum(List<? extends Number> items) {
            double total = 0;
            for (Number n : items) total += n.doubleValue();
            return total;
        }

        static void fill(List<? super Integer> target, int count) {
            for (int i = 1; i <= count; i++) target.add(i);
        }

        public static void main(String[] args) {
            System.out.println(sum(List.of(1, 2, 3)));
            System.out.println(sum(List.of(1.5, 2.5)));
            List<Object> bag = new ArrayList<>();
            fill(bag, 4);
            System.out.println(bag);
        }
    }

    // [92] Generic Stack Class
    static class P092_GenericStackClass {
        static class Box<T> {
            private Object[] data = new Object[2];
            private int size;

            void push(T item) {
                if (size == data.length) data = java.util.Arrays.copyOf(data, size * 2);
                data[size++] = item;
            }

            @SuppressWarnings("unchecked")
            T pop() {
                if (size == 0) throw new IllegalStateException("empty");
                T item = (T) data[--size];
                data[size] = null;
                return item;
            }

            boolean isEmpty() { return size == 0; }
        }

        public static void main(String[] args) {
            Box<String> box = new Box<>();
            for (String s : "one two three four".split(" ")) box.push(s);
            while (!box.isEmpty()) System.out.println(box.pop());
        }
    }

    // ---------- File Handling ----------

    // [93] Write Read Append
    static class P093_WriteReadAppend {
        public static void main(String[] args) throws IOException {
            Path file = Files.createTempFile("notes", ".txt");
            Files.write(file, List.of("alpha", "beta"));
            Files.writeString(file, "gamma\n", StandardOpenOption.APPEND);
            for (String line : Files.readAllLines(file)) System.out.println(line);
            System.out.println("bytes: " + Files.size(file));
            Files.delete(file);
            System.out.println("exists: " + Files.exists(file));
        }
    }

    // [94] Buffered Reader and Writer
    static class P094_BufferedReaderAndWriter {
        public static void main(String[] args) throws IOException {
            File f = File.createTempFile("scores", ".csv");
            f.deleteOnExit();
            try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(f)))) {
                out.println("Ana,91");
                out.println("Bo,78");
                out.println("Cy,85");
            }
            try (BufferedReader in = new BufferedReader(new FileReader(f))) {
                int total = 0, n = 0;
                for (String line; (line = in.readLine()) != null; n++) {
                    String[] part = line.split(",");
                    System.out.println(part[0] + " : " + part[1]);
                    total += Integer.parseInt(part[1]);
                }
                System.out.println("average " + total / n);
            }
        }
    }

    // [95] Binary Data Streams
    static class P095_BinaryDataStreams {
        public static void main(String[] args) throws IOException {
            Path p = Files.createTempFile("data", ".bin");
            try (DataOutputStream out = new DataOutputStream(Files.newOutputStream(p))) {
                out.writeInt(42);
                out.writeDouble(3.5);
                out.writeUTF("done");
            }
            try (DataInputStream in = new DataInputStream(Files.newInputStream(p))) {
                System.out.println(in.readInt());
                System.out.println(in.readDouble());
                System.out.println(in.readUTF());
            }
            System.out.println(Files.size(p) + " bytes");
            Files.delete(p);
        }
    }

    // ---------- Serialization ----------

    // [96] Save and Load Object
    static class P096_SaveAndLoadObject {
        static class User implements Serializable {
            private static final long serialVersionUID = 1L;
            String name = "neo";
            int level = 7;
            transient String password = "secret";
        }

        public static void main(String[] args) throws IOException, ClassNotFoundException {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
                out.writeObject(new User());
            }
            try (ObjectInputStream in = new ObjectInputStream(
                    new ByteArrayInputStream(bytes.toByteArray()))) {
                User u = (User) in.readObject();
                System.out.println(u.name + " " + u.level + " " + u.password);
            }
        }
    }

    // [97] Serialize a List to File
    static class P097_SerializeAListToFile {
        record Item(String name, int qty) implements Serializable {}

        public static void main(String[] args) throws IOException, ClassNotFoundException {
            Path file = Files.createTempFile("cart", ".ser");
            List<Item> cart = new ArrayList<>(List.of(new Item("pen", 2), new Item("book", 1)));
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
                out.writeObject(cart);
            }
            try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
                List<?> loaded = (List<?>) in.readObject();
                loaded.forEach(System.out::println);
                System.out.println(loaded.equals(cart));
            }
            Files.delete(file);
        }
    }

    // ---------- Lambda Expressions ----------

    // [98] Lambda Basics
    static class P098_LambdaBasics {
        public static void main(String[] args) {
            BinaryOperator<Integer> add = (a, b) -> a + b;
            BinaryOperator<Integer> pow = (a, b) -> (int) Math.pow(a, b);
            System.out.println(add.apply(2, 3) + " " + pow.apply(2, 10));
            String[] names = {"Charlotte", "Al", "Brenda"};
            Arrays.sort(names, (a, b) -> a.length() - b.length());
            System.out.println(Arrays.toString(names));
            Runnable r = () -> System.out.println("running");
            r.run();
        }
    }

    // [99] Method References
    static class P099_MethodReferences {
        public static void main(String[] args) {
            Function<String, Integer> parse = Integer::parseInt;
            Function<String, String> upper = String::toUpperCase;
            Supplier<StringBuilder> make = StringBuilder::new;
            System.out.println(parse.apply("41") + 1);
            System.out.println(upper.apply("lambda"));
            System.out.println(make.get().append("built").reverse());
            List.of("x", "y").forEach(System.out::println);
        }
    }

    // ---------- Functional Interfaces ----------

    // [100] Built In Functional Interfaces
    static class P100_BuiltInFunctionalInterfaces {
        public static void main(String[] args) {
            Predicate<Integer> even = x -> x % 2 == 0;
            Function<Integer, Integer> twice = x -> x * 2;
            Function<Integer, Integer> inc = x -> x + 1;
            Consumer<String> shout = s -> System.out.println(s + "!");
            Supplier<String> hello = () -> "hello";
            BiFunction<Integer, Integer, Integer> gcd = (a, b) -> {
                while (b != 0) {
                    int t = a % b;
                    a = b;
                    b = t;
                }
                return a;
            };
            System.out.println(even.negate().test(4));
            System.out.println(twice.andThen(inc).apply(5) + " " + twice.compose(inc).apply(5));
            shout.accept(hello.get());
            System.out.println(gcd.apply(84, 36));
        }
    }

    // [101] Custom Functional Interface
    static class P101_CustomFunctionalInterface {
        @FunctionalInterface
        interface TriFunction {
            int apply(int a, int b, int c);

            default TriFunction negated() {
                return (a, b, c) -> -apply(a, b, c);
            }
        }

        public static void main(String[] args) {
            TriFunction sum = (a, b, c) -> a + b + c;
            TriFunction volume = (a, b, c) -> a * b * c;
            System.out.println(sum.apply(1, 2, 3));
            System.out.println(volume.apply(2, 3, 4));
            System.out.println(volume.negated().apply(2, 3, 4));
        }
    }

    // ---------- Stream API ----------

    // [102] Filter Map Reduce
    // input: 1 2 3 4 5 6
    static class P102_FilterMapReduce {
        public static void main(String[] args) {
            String line = new Scanner(System.in).nextLine().trim();
            System.out.println(Arrays.stream(line.split("\\s+"))
                    .mapToInt(Integer::parseInt)
                    .filter(x -> x % 2 == 0)
                    .map(x -> x * x)
                    .sum());
        }
    }

    // [103] Grouping and Partitioning
    static class P103_GroupingAndPartitioning {
        record Emp(String name, String dept, int salary) {}

        public static void main(String[] args) {
            List<Emp> team = List.of(new Emp("Ana", "Dev", 120), new Emp("Bo", "Ops", 90),
                    new Emp("Cy", "Dev", 100), new Emp("Di", "Ops", 95));
            Map<String, List<String>> byDept = team.stream().collect(Collectors.groupingBy(
                    Emp::dept, TreeMap::new, Collectors.mapping(Emp::name, Collectors.toList())));
            System.out.println(byDept);
            System.out.println(team.stream()
                    .collect(Collectors.partitioningBy(e -> e.salary() >= 100, Collectors.counting())));
            System.out.println(team.stream().mapToInt(Emp::salary).summaryStatistics().getAverage());
        }
    }

    // [104] Infinite Streams and flatMap
    static class P104_InfiniteStreamsAndFlatMap {
        public static void main(String[] args) {
            System.out.println(Stream.iterate(1, x -> x * 3).limit(6).toList());
            System.out.println(IntStream.rangeClosed(1, 5).reduce(1, (a, b) -> a * b));
            System.out.println(Stream.of(List.of(1, 2), List.of(3), List.of(4, 5))
                    .flatMap(List::stream).map(String::valueOf).collect(Collectors.joining("|")));
            System.out.println(Stream.of("b", "a", "b", "c").distinct().sorted().toList());
            System.out.println(Stream.iterate(new int[] {0, 1}, f -> new int[] {f[1], f[0] + f[1]})
                    .limit(10).map(f -> f[0]).toList());
        }
    }

    // ---------- Multithreading ----------

    // [105] Start and Join Threads
    static class P105_StartAndJoinThreads {
        public static void main(String[] args) throws InterruptedException {
            long[] results = new long[3];
            Thread[] workers = new Thread[3];
            for (int i = 0; i < 3; i++) {
                int id = i;
                workers[i] = new Thread(() -> {
                    for (long n = 1; n <= (id + 1) * 1000L; n++) results[id] += n;
                }, "worker-" + i);
                workers[i].start();
            }
            for (Thread t : workers) t.join();
            for (int i = 0; i < 3; i++) System.out.println(workers[i].getName() + " sum=" + results[i]);
        }
    }

    // [106] Virtual Threads
    static class P106_VirtualThreads {
        public static void main(String[] args) throws InterruptedException {
            AtomicInteger done = new AtomicInteger();
            List<Thread> threads = new ArrayList<>();
            for (int i = 0; i < 1000; i++) {
                threads.add(Thread.ofVirtual().start(() -> done.incrementAndGet()));
            }
            for (Thread t : threads) t.join();
            System.out.println("completed " + done.get() + " virtual threads");
        }
    }

    // [107] Daemon and Interrupt
    static class P107_DaemonAndInterrupt {
        public static void main(String[] args) throws InterruptedException {
            Thread sleeper = new Thread(() -> {
                try {
                    Thread.sleep(10_000);
                } catch (InterruptedException e) {
                    System.out.println("interrupted, cleaning up");
                }
            });
            sleeper.setDaemon(true);
            sleeper.start();
            Thread.sleep(50);
            sleeper.interrupt();
            sleeper.join();
            System.out.println("state " + sleeper.getState());
        }
    }

    // ---------- Synchronization ----------

    // [108] Synchronized Counter
    static class P108_SynchronizedCounter {
        static class Counter {
            private int value;

            synchronized void increment() { value++; }

            synchronized int get() { return value; }
        }

        public static void main(String[] args) throws InterruptedException {
            Counter c = new Counter();
            Runnable job = () -> {
                for (int i = 0; i < 10_000; i++) c.increment();
            };
            Thread a = new Thread(job), b = new Thread(job);
            a.start();
            b.start();
            a.join();
            b.join();
            System.out.println(c.get());
        }
    }

    // [109] Producer Consumer wait notify
    static class P109_ProducerConsumerWaitNotify {
        static final Queue<Integer> buffer = new ArrayDeque<>();

        static void produce(int item) throws InterruptedException {
            synchronized (buffer) {
                while (buffer.size() == 2) buffer.wait();
                buffer.add(item);
                buffer.notifyAll();
            }
        }

        static int consume() throws InterruptedException {
            synchronized (buffer) {
                while (buffer.isEmpty()) buffer.wait();
                int item = buffer.remove();
                buffer.notifyAll();
                return item;
            }
        }

        public static void main(String[] args) throws InterruptedException {
            Thread producer = new Thread(() -> {
                try {
                    for (int i = 1; i <= 6; i++) produce(i);
                    produce(-1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            producer.start();
            for (int item; (item = consume()) != -1; ) System.out.println("consumed " + item);
            producer.join();
        }
    }

    // [110] ReentrantLock Bank Transfer
    static class P110_ReentrantLockBankTransfer {
        static class Account {
            final int id;
            int balance = 1000;
            final ReentrantLock lock = new ReentrantLock();

            Account(int id) { this.id = id; }
        }

        static void transfer(Account from, Account to, int amount) {
            Account first = from.id < to.id ? from : to;
            Account second = first == from ? to : from;
            first.lock.lock();
            second.lock.lock();
            try {
                from.balance -= amount;
                to.balance += amount;
            } finally {
                second.lock.unlock();
                first.lock.unlock();
            }
        }

        public static void main(String[] args) throws InterruptedException {
            Account a = new Account(1), b = new Account(2);
            Thread x = new Thread(() -> { for (int i = 0; i < 1000; i++) transfer(a, b, 2); });
            Thread y = new Thread(() -> { for (int i = 0; i < 1000; i++) transfer(b, a, 1); });
            x.start();
            y.start();
            x.join();
            y.join();
            System.out.println(a.balance + " " + b.balance + " total=" + (a.balance + b.balance));
        }
    }

    // ================= LEVEL 4: ADVANCED JAVA =================

    // ---------- Advanced OOP ----------

    // [111] Sealed Hierarchy Evaluator
    static class P111_SealedHierarchyEvaluator {
        sealed interface Expr {}
        record Num(int value) implements Expr {}
        record Add(Expr left, Expr right) implements Expr {}
        record Mul(Expr left, Expr right) implements Expr {}

        static int eval(Expr e) {
            return switch (e) {
                case Num n -> n.value();
                case Add(Expr l, Expr r) -> eval(l) + eval(r);
                case Mul(Expr l, Expr r) -> eval(l) * eval(r);
            };
        }

        public static void main(String[] args) {
            Expr e = new Add(new Num(2), new Mul(new Num(3), new Num(4)));
            System.out.println(eval(e));
        }
    }

    // [112] Composition with Delegation
    static class P112_CompositionWithDelegation {
        interface Engine { String start(); }

        static class Car {
            private Engine engine;

            Car(Engine engine) { this.engine = engine; }

            void swap(Engine next) { engine = next; }

            void drive() { System.out.println(engine.start() + " -> driving"); }
        }

        public static void main(String[] args) {
            Car car = new Car(() -> "petrol engine");
            car.drive();
            car.swap(() -> "electric motor");
            car.drive();
        }
    }

    // ---------- Inner Classes ----------

    // [113] Member and Static Nested
    static class P113_MemberAndStaticNested {
        private int count = 5;

        class Inner {
            void show() { System.out.println("outer count = " + count); }
        }

        static class Nested {
            void show() { System.out.println("static nested, no outer instance"); }
        }

        public static void main(String[] args) {
            P113_MemberAndStaticNested outer = new P113_MemberAndStaticNested();
            P113_MemberAndStaticNested.Inner inner = outer.new Inner();
            inner.show();
            outer.count = 9;
            inner.show();
            new Nested().show();
        }
    }

    // [114] Local Class Iterator
    static class P114_LocalClassIterator {
        static Iterable<Integer> range(int from, int to) {
            class RangeIterator implements Iterator<Integer> {
                private int next = from;

                public boolean hasNext() { return next < to; }

                public Integer next() { return next++; }
            }
            return RangeIterator::new;
        }

        public static void main(String[] args) {
            for (int v : range(3, 8)) System.out.print(v + " ");
            System.out.println();
        }
    }

    // ---------- Anonymous Classes ----------

    // [115] Anonymous Comparator
    static class P115_AnonymousComparator {
        public static void main(String[] args) {
            Integer[] data = {4, 9, 1, 7};
            Arrays.sort(data, new Comparator<Integer>() {
                @Override
                public int compare(Integer a, Integer b) {
                    return Integer.compare(b, a);
                }
            });
            System.out.println(Arrays.toString(data));
        }
    }

    // [116] Anonymous Abstract Class
    static class P116_AnonymousAbstractClass {
        static abstract class Button {
            private int clicks;

            abstract void onClick(int count);

            void click() { onClick(++clicks); }
        }

        public static void main(String[] args) {
            Button save = new Button() {
                @Override
                void onClick(int count) {
                    System.out.println("saved (" + count + ")");
                }
            };
            save.click();
            save.click();
            System.out.println(save.getClass().isAnonymousClass());
        }
    }

    // ---------- Enums ----------

    // [117] Enum with Fields
    static class P117_EnumWithFields {
        enum Planet {
            MERCURY(3.7), EARTH(9.8), JUPITER(24.8);

            private final double gravity;

            Planet(double gravity) { this.gravity = gravity; }

            double weight(double mass) { return mass * gravity; }
        }

        public static void main(String[] args) {
            for (Planet p : Planet.values()) {
                System.out.printf("%d %s %.1f%n", p.ordinal(), p, p.weight(10));
            }
            System.out.println(Planet.valueOf("EARTH"));
        }
    }

    // [118] Enum State Machine
    static class P118_EnumStateMachine {
        enum Light {
            RED {
                Light next() { return GREEN; }
            },
            GREEN {
                Light next() { return YELLOW; }
            },
            YELLOW {
                Light next() { return RED; }
            };

            abstract Light next();
        }

        public static void main(String[] args) {
            Map<Light, Integer> seconds = new EnumMap<>(Light.class);
            seconds.put(Light.RED, 30);
            seconds.put(Light.GREEN, 25);
            seconds.put(Light.YELLOW, 5);
            Light state = Light.RED;
            for (int i = 0; i < 5; i++) {
                System.out.println(state + " " + seconds.get(state) + "s");
                state = state.next();
            }
        }
    }

    // ---------- Annotations ----------

    // [119] Custom Annotation Reader
    static class P119_CustomAnnotationReader {
        @Retention(RetentionPolicy.RUNTIME)
        @Target(ElementType.FIELD)
        @interface Column {
            String value();
        }

        static class User {
            @Column("user_id") int id = 7;
            @Column("full_name") String name = "Ira";
            String cache = "skip";
        }

        public static void main(String[] args) throws IllegalAccessException {
            User u = new User();
            for (Field f : User.class.getDeclaredFields()) {
                Column c = f.getAnnotation(Column.class);
                if (c != null) System.out.println(c.value() + " = " + f.get(u));
            }
        }
    }

    // [120] Mini Test Runner
    static class P120_MiniTestRunner {
        @Retention(RetentionPolicy.RUNTIME)
        @interface Check {}

        static class MathChecks {
            @Check static void addition() { require(2 + 2 == 4); }
            @Check static void division() { require(7 / 2 == 3); }
            @Check static void rounding() { require(0.1 + 0.2 == 0.3); }

            static void require(boolean ok) {
                if (!ok) throw new AssertionError();
            }
        }

        public static void main(String[] args) throws IllegalAccessException {
            Method[] methods = MathChecks.class.getDeclaredMethods();
            Arrays.sort(methods, Comparator.comparing(Method::getName));
            for (Method m : methods) {
                if (!m.isAnnotationPresent(Check.class)) continue;
                try {
                    m.invoke(null);
                    System.out.println("PASS " + m.getName());
                } catch (InvocationTargetException e) {
                    System.out.println("FAIL " + m.getName());
                }
            }
        }
    }

    // ---------- Reflection API ----------

    // [121] Inspect a Class
    static class P121_InspectAClass {
        static class Robot {
            private String id = "R2";
            public int battery = 80;
            public void charge(int amount) { battery += amount; }
            private void reset() { battery = 0; }
        }

        public static void main(String[] args) {
            Class<?> c = Robot.class;
            System.out.println(c.getSimpleName());
            Arrays.stream(c.getDeclaredFields())
                    .map(f -> Modifier.toString(f.getModifiers()) + " " + f.getName())
                    .sorted().forEach(System.out::println);
            Arrays.stream(c.getDeclaredMethods()).map(Method::getName).sorted()
                    .forEach(System.out::println);
        }
    }

    // [122] Private Access and Dynamic Proxy
    static class P122_PrivateAccessAndDynamicProxy {
        static class Vault {
            private String code = "1234";
        }

        public static void main(String[] args) throws Exception {
            Field f = Vault.class.getDeclaredField("code");
            f.setAccessible(true);
            System.out.println(f.get(new Vault()));

            List<String> real = new java.util.ArrayList<>();
            Object proxy = Proxy.newProxyInstance(List.class.getClassLoader(), new Class<?>[] {List.class},
                    (p, method, a) -> {
                        System.out.println("call " + method.getName());
                        return method.invoke(real, a);
                    });
            @SuppressWarnings("unchecked")
            List<String> logged = (List<String>) proxy;
            logged.add("x");
            System.out.println(logged.size());
        }
    }

    // ---------- JDBC ----------

    // [123] Create Table and Insert
    static class P123_CreateTableAndInsert {
        public static void main(String[] args) {
            String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/javalib");
            String user = System.getenv().getOrDefault("DB_USER", "java");
            String pass = System.getenv().getOrDefault("DB_PASS", "java123");
            try (Connection con = DriverManager.getConnection(url, user, pass);
                 Statement st = con.createStatement()) {
                st.execute("DROP TABLE IF EXISTS students");
                st.execute("CREATE TABLE students (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(40), marks INT)");
                try (PreparedStatement ps = con.prepareStatement("INSERT INTO students (name, marks) VALUES (?, ?)")) {
                    String[] names = {"Ana", "Bo", "Cy"};
                    int[] marks = {91, 67, 84};
                    for (int i = 0; i < names.length; i++) {
                        ps.setString(1, names[i]);
                        ps.setInt(2, marks[i]);
                        ps.addBatch();
                    }
                    System.out.println("inserted " + ps.executeBatch().length);
                }
                try (ResultSet rs = st.executeQuery("SELECT id, name, marks FROM students ORDER BY marks DESC")) {
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getInt("marks"));
                    }
                }
            } catch (SQLException e) {
                System.out.println("Database unavailable: " + e.getMessage());
            }
        }
    }

    // [124] Transaction with Rollback
    static class P124_TransactionWithRollback {
        static void show(Statement st) throws SQLException {
            try (ResultSet rs = st.executeQuery("SELECT owner, balance FROM wallet ORDER BY owner")) {
                while (rs.next()) System.out.print(rs.getString(1) + "=" + rs.getInt(2) + " ");
                System.out.println();
            }
        }

        public static void main(String[] args) {
            String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/javalib");
            String user = System.getenv().getOrDefault("DB_USER", "java");
            String pass = System.getenv().getOrDefault("DB_PASS", "java123");
            try (Connection con = DriverManager.getConnection(url, user, pass);
                 Statement st = con.createStatement()) {
                st.execute("DROP TABLE IF EXISTS wallet");
                st.execute("CREATE TABLE wallet (owner VARCHAR(20) PRIMARY KEY, balance INT CHECK (balance >= 0))");
                st.execute("INSERT INTO wallet VALUES ('amy', 100), ('raj', 50)");
                con.setAutoCommit(false);
                try {
                    st.executeUpdate("UPDATE wallet SET balance = balance + 500 WHERE owner = 'raj'");
                    st.executeUpdate("UPDATE wallet SET balance = balance - 500 WHERE owner = 'amy'");
                    con.commit();
                } catch (SQLException e) {
                    con.rollback();
                    System.out.println("rolled back");
                }
                show(st);
            } catch (SQLException e) {
                System.out.println("Database unavailable: " + e.getMessage());
            }
        }
    }

    // ---------- MySQL Connectivity ----------

    // [125] Connection and Metadata
    static class P125_ConnectionAndMetadata {
        public static void main(String[] args) {
            String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/javalib");
            String user = System.getenv().getOrDefault("DB_USER", "java");
            String pass = System.getenv().getOrDefault("DB_PASS", "java123");
            try (Connection con = DriverManager.getConnection(url, user, pass)) {
                DatabaseMetaData meta = con.getMetaData();
                System.out.println("product : " + meta.getDatabaseProductName());
                System.out.println("version : " + meta.getDatabaseProductVersion());
                System.out.println("driver  : " + meta.getDriverName());
                System.out.println("catalog : " + con.getCatalog());
            } catch (SQLException e) {
                System.out.println("Database unavailable: " + e.getMessage());
            }
        }
    }

    // [126] Search with Prepared Query
    // input: an
    static class P126_SearchWithPreparedQuery {
        public static void main(String[] args) {
            String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/javalib");
            String user = System.getenv().getOrDefault("DB_USER", "java");
            String pass = System.getenv().getOrDefault("DB_PASS", "java123");
            String term = new Scanner(System.in).nextLine();
            try (Connection con = DriverManager.getConnection(url, user, pass);
                 Statement st = con.createStatement()) {
                st.execute("DROP TABLE IF EXISTS city");
                st.execute("CREATE TABLE city (name VARCHAR(30))");
                st.execute("INSERT INTO city VALUES ('Ankara'), ('Lisbon'), ('Santiago'), ('Oslo')");
                try (PreparedStatement ps = con.prepareStatement(
                        "SELECT name FROM city WHERE LOWER(name) LIKE ? ORDER BY name")) {
                    ps.setString(1, "%" + term.toLowerCase() + "%");
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) System.out.println(rs.getString(1));
                    }
                }
            } catch (SQLException e) {
                System.out.println("Database unavailable: " + e.getMessage());
            }
        }
    }

    // ---------- Networking ----------

    // [127] URL and Address Parsing
    static class P127_URLAndAddressParsing {
        public static void main(String[] args) throws UnknownHostException {
            URI u = URI.create("https://example.com:8443/docs/java?q=streams#top");
            System.out.println(u.getScheme());
            System.out.println(u.getHost() + " " + u.getPort());
            System.out.println(u.getPath() + " | " + u.getQuery() + " | " + u.getFragment());
            InetAddress ip = InetAddress.getByName("127.0.0.1");
            System.out.println(ip.getHostAddress() + " loopback=" + ip.isLoopbackAddress());
        }
    }

    // [128] Local HTTP Server and Client
    static class P128_LocalHTTPServerAndClient {
        public static void main(String[] args) throws Exception {
            HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            server.createContext("/hello", ex -> {
                byte[] body = "{\"message\":\"hi\"}".getBytes();
                ex.getResponseHeaders().add("Content-Type", "application/json");
                ex.sendResponseHeaders(200, body.length);
                try (OutputStream out = ex.getResponseBody()) {
                    out.write(body);
                }
            });
            server.start();
            try {
                HttpClient client = HttpClient.newBuilder().proxy(HttpClient.Builder.NO_PROXY).build();
                URI uri = URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/hello");
                HttpResponse<String> res = client.send(HttpRequest.newBuilder(uri).build(),
                        HttpResponse.BodyHandlers.ofString());
                System.out.println(res.statusCode());
                System.out.println(res.body());
            } finally {
                server.stop(0);
            }
            System.exit(0);
        }
    }

    // [129] UDP Datagram
    static class P129_UDPDatagram {
        public static void main(String[] args) throws Exception {
            InetAddress local = InetAddress.getByName("127.0.0.1");
            try (DatagramSocket receiver = new DatagramSocket(0, local);
                 DatagramSocket sender = new DatagramSocket()) {
                byte[] msg = "ping over UDP".getBytes();
                sender.send(new DatagramPacket(msg, msg.length, local, receiver.getLocalPort()));
                DatagramPacket in = new DatagramPacket(new byte[256], 256);
                receiver.setSoTimeout(2000);
                receiver.receive(in);
                System.out.println(new String(in.getData(), 0, in.getLength()));
            }
        }
    }

    // ---------- Socket Programming ----------

    // [130] Echo Server and Client
    static class P130_EchoServerAndClient {
        public static void main(String[] args) throws Exception {
            try (ServerSocket server = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
                Thread echo = new Thread(() -> {
                    try (Socket s = server.accept();
                         BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                         PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
                        for (String line; (line = in.readLine()) != null; ) out.println("echo: " + line);
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }
                });
                echo.start();
                try (Socket s = new Socket(server.getInetAddress(), server.getLocalPort());
                     BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                     PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
                    for (String word : new String[] {"alpha", "beta"}) {
                        out.println(word);
                        System.out.println(in.readLine());
                    }
                }
                echo.join();
            }
        }
    }

    // [131] Multi Client Math Server
    static class P131_MultiClientMathServer {
        static void serve(Socket socket) {
            try (socket;
                 DataInputStream in = new DataInputStream(socket.getInputStream());
                 DataOutputStream out = new DataOutputStream(socket.getOutputStream())) {
                int n = in.readInt();
                out.writeLong((long) n * n);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        public static void main(String[] args) throws Exception {
            ExecutorService pool = Executors.newFixedThreadPool(3);
            try (ServerSocket server = new ServerSocket(0, 10, InetAddress.getLoopbackAddress())) {
                pool.submit(() -> {
                    for (int i = 0; i < 3; i++) {
                        Socket client = server.accept();
                        pool.submit(() -> serve(client));
                    }
                    return null;
                });
                for (int n : new int[] {4, 9, 12}) {
                    try (Socket s = new Socket(server.getInetAddress(), server.getLocalPort())) {
                        new DataOutputStream(s.getOutputStream()).writeInt(n);
                        System.out.println(n + " squared = " + new DataInputStream(s.getInputStream()).readLong());
                    }
                }
            } finally {
                pool.shutdown();
            }
        }
    }

    // ---------- Executor Framework ----------

    // [132] Fixed Thread Pool
    static class P132_FixedThreadPool {
        public static void main(String[] args) throws Exception {
            ExecutorService pool = Executors.newFixedThreadPool(4);
            List<Callable<Integer>> tasks = new ArrayList<>();
            for (int i = 1; i <= 8; i++) {
                int n = i;
                tasks.add(() -> n * n);
            }
            int total = 0;
            for (Future<Integer> f : pool.invokeAll(tasks)) total += f.get();
            pool.shutdown();
            System.out.println("sum of squares = " + total);
        }
    }

    // [133] Scheduled Executor
    static class P133_ScheduledExecutor {
        public static void main(String[] args) throws InterruptedException {
            ScheduledExecutorService timer = Executors.newSingleThreadScheduledExecutor();
            CountDownLatch latch = new CountDownLatch(3);
            timer.scheduleAtFixedRate(() -> {
                if (latch.getCount() > 0) {
                    System.out.println("tick " + (4 - latch.getCount()));
                    latch.countDown();
                }
            }, 0, 50, TimeUnit.MILLISECONDS);
            latch.await();
            timer.shutdownNow();
            System.out.println("stopped");
        }
    }

    // ---------- CompletableFuture ----------

    // [134] Chain Async Tasks
    static class P134_ChainAsyncTasks {
        public static void main(String[] args) {
            String result = CompletableFuture.supplyAsync(() -> "order-42")
                    .thenApply(String::toUpperCase)
                    .thenCompose(id -> CompletableFuture.supplyAsync(() -> id + " shipped"))
                    .join();
            System.out.println(result);

            CompletableFuture<Integer> price = CompletableFuture.supplyAsync(() -> 250);
            CompletableFuture<Integer> qty = CompletableFuture.supplyAsync(() -> 4);
            System.out.println(price.thenCombine(qty, (p, q) -> p * q).join());
        }
    }

    // [135] Error Handling and allOf
    static class P135_ErrorHandlingAndAllOf {
        public static void main(String[] args) {
            System.out.println(CompletableFuture.supplyAsync(() -> 10 / 0)
                    .exceptionally(e -> -1)
                    .join());
            List<CompletableFuture<Integer>> jobs = IntStream.rangeClosed(1, 5)
                    .mapToObj(i -> CompletableFuture.supplyAsync(() -> i * 10))
                    .toList();
            CompletableFuture.allOf(jobs.toArray(CompletableFuture[]::new)).join();
            System.out.println(jobs.stream().map(CompletableFuture::join).toList());
        }
    }

    // ---------- Java Memory Management ----------

    // [136] Heap Usage Monitor
    static class P136_HeapUsageMonitor {
        static long usedMb() {
            Runtime r = Runtime.getRuntime();
            return (r.totalMemory() - r.freeMemory()) / (1024 * 1024);
        }

        public static void main(String[] args) {
            System.out.println("before " + usedMb() + " MB");
            List<byte[]> blocks = new ArrayList<>();
            for (int i = 0; i < 20; i++) blocks.add(new byte[1024 * 1024]);
            System.out.println("allocated " + usedMb() + " MB");
            blocks.clear();
            System.gc();
            System.out.println("after gc " + usedMb() + " MB");
        }
    }

    // [137] Weak Reference and GC
    static class P137_WeakReferenceAndGC {
        public static void main(String[] args) throws InterruptedException {
            Object strong = new Object();
            WeakReference<Object> weak = new WeakReference<>(strong);
            System.out.println("alive: " + (weak.get() != null));
            strong = null;
            for (int i = 0; i < 10 && weak.get() != null; i++) {
                System.gc();
                Thread.sleep(10);
            }
            System.out.println("alive after GC: " + (weak.get() != null));
        }
    }

    // [138] Stack Depth Probe
    static class P138_StackDepthProbe {
        static int depth = 0;

        static void dive() {
            depth++;
            dive();
        }

        public static void main(String[] args) {
            try {
                dive();
            } catch (StackOverflowError e) {
                System.out.println("StackOverflowError at depth " + depth);
            }
        }
    }

    // ---------- JVM Programming Examples ----------

    // [139] JVM Properties
    static class P139_JVMProperties {
        public static void main(String[] args) {
            System.out.println("java    " + System.getProperty("java.version"));
            System.out.println("vm      " + System.getProperty("java.vm.name"));
            System.out.println("cores   " + Runtime.getRuntime().availableProcessors());
            System.out.println("maxHeap " + Runtime.getRuntime().maxMemory() / 1048576 + " MB");
            System.out.println("feature " + Runtime.version().feature());
        }
    }

    // [140] Class Loaders and Shutdown Hook
    static class P140_ClassLoadersAndShutdownHook {
        static class Lazy {
            static {
                System.out.println("Lazy initialised");
            }

            static void ping() { System.out.println("ping"); }
        }

        public static void main(String[] args) {
            System.out.println("String loader: " + String.class.getClassLoader());
            System.out.println("app class has loader: " + (P140_ClassLoadersAndShutdownHook.class.getClassLoader() != null));
            System.out.println("before first use");
            Lazy.ping();
            Thread hook = new Thread(() -> System.out.println("shutdown hook"));
            Runtime.getRuntime().addShutdownHook(hook);
            System.out.println("hook removed: " + Runtime.getRuntime().removeShutdownHook(hook));
        }
    }

    // [141] Compile Java from Java
    static class P141_CompileJavaFromJava {
        public static void main(String[] args) {
            System.out.println("compiler present: " + (ToolProvider.getSystemJavaCompiler() != null));
            System.out.println("uptime positive: " + (ManagementFactory.getRuntimeMXBean().getUptime() >= 0));
            System.out.println("threads running: " + (ManagementFactory.getThreadMXBean().getThreadCount() > 0));
            System.out.println("heap used > 0: "
                    + (ManagementFactory.getMemoryMXBean().getHeapMemoryUsage().getUsed() > 0));
        }
    }

    // ---------- Design Patterns ----------

    // [142] Singleton and Factory
    static class P142_SingletonAndFactory {
        enum Registry {
            INSTANCE;
            private int created;
        }

        interface Notifier { String send(String msg); }

        static Notifier create(String type) {
            Registry.INSTANCE.created++;
            return switch (type) {
                case "email" -> m -> "EMAIL: " + m;
                case "sms" -> m -> "SMS: " + m;
                default -> throw new IllegalArgumentException(type);
            };
        }

        public static void main(String[] args) {
            System.out.println(create("email").send("hello"));
            System.out.println(create("sms").send("code 99"));
            System.out.println("created " + Registry.INSTANCE.created);
        }
    }

    // [143] Builder
    static class P143_Builder {
        static class Pizza {
            private final String size;
            private final String toppings;

            private Pizza(Builder b) {
                size = b.size;
                toppings = b.toppings.toString();
            }

            static class Builder {
                private String size = "medium";
                private final StringBuilder toppings = new StringBuilder("cheese");

                Builder size(String s) { size = s; return this; }
                Builder topping(String t) { toppings.append(", ").append(t); return this; }
                Pizza build() { return new Pizza(this); }
            }

            @Override
            public String toString() { return size + " pizza with " + toppings; }
        }

        public static void main(String[] args) {
            System.out.println(new Pizza.Builder().size("large").topping("basil").topping("olive").build());
        }
    }

    // [144] Observer
    static class P144_Observer {
        static class Stock {
            private final List<Consumer<Integer>> watchers = new ArrayList<>();

            void subscribe(Consumer<Integer> w) { watchers.add(w); }

            void setPrice(int price) { watchers.forEach(w -> w.accept(price)); }
        }

        public static void main(String[] args) {
            Stock s = new Stock();
            s.subscribe(p -> System.out.println("chart updated: " + p));
            s.subscribe(p -> {
                if (p > 100) System.out.println("alert: above 100");
            });
            s.setPrice(95);
            s.setPrice(105);
        }
    }

    // [145] Strategy and Decorator
    static class P145_StrategyAndDecorator {
        interface Coffee {
            int cost();
            String name();
        }

        record Espresso() implements Coffee {
            public int cost() { return 80; }
            public String name() { return "espresso"; }
        }

        record Extra(Coffee base, String label, int price) implements Coffee {
            public int cost() { return base.cost() + price; }
            public String name() { return base.name() + " + " + label; }
        }

        public static void main(String[] args) {
            Coffee c = new Extra(new Extra(new Espresso(), "milk", 20), "caramel", 30);
            System.out.println(c.name() + " = " + c.cost());
            UnaryOperator<Integer> festive = x -> x * 90 / 100;
            UnaryOperator<Integer> regular = x -> x;
            System.out.println(regular.apply(c.cost()) + " / " + festive.apply(c.cost()));
        }
    }

    // ---------- SOLID Practical Examples ----------

    // [146] Single Responsibility Invoice
    static class P146_SingleResponsibilityInvoice {
        record Line(String item, int price, int qty) {}

        static class Calculator {
            int total(List<Line> lines) {
                return lines.stream().mapToInt(l -> l.price() * l.qty()).sum();
            }
        }

        static class Printer {
            void print(List<Line> lines, int total) {
                lines.forEach(l -> System.out.println(l.item() + " x" + l.qty()));
                System.out.println("total " + total);
            }
        }

        public static void main(String[] args) {
            List<Line> lines = List.of(new Line("mouse", 500, 2), new Line("pad", 150, 1));
            new Printer().print(lines, new Calculator().total(lines));
        }
    }

    // [147] Open Closed and Liskov
    static class P147_OpenClosedAndLiskov {
        interface Discount { double apply(double amount); }
        record Flat(double off) implements Discount {
            public double apply(double a) { return Math.max(0, a - off); }
        }
        record Percent(double pct) implements Discount {
            public double apply(double a) { return a * (100 - pct) / 100; }
        }

        static double checkout(double amount, List<Discount> discounts) {
            for (Discount d : discounts) amount = d.apply(amount);
            return amount;
        }

        public static void main(String[] args) {
            System.out.println(checkout(1000, List.of(new Flat(100))));
            System.out.println(checkout(1000, List.of(new Flat(100), new Percent(10))));
        }
    }

    // [148] Interface Segregation and Dependency Inversion
    static class P148_InterfaceSegregationAndDependencyInversion {
        interface Reader { List<String> all(); }
        interface Writer { void save(String value); }

        static class MemoryStore implements Reader, Writer {
            private final List<String> data = new ArrayList<>();
            public List<String> all() { return data; }
            public void save(String v) { data.add(v); }
        }

        static class SignupService {
            private final Writer writer;
            SignupService(Writer writer) { this.writer = writer; }
            void signup(String email) { writer.save(email.toLowerCase()); }
        }

        static class Report {
            private final Reader reader;
            Report(Reader reader) { this.reader = reader; }
            void print() { reader.all().forEach(System.out::println); }
        }

        public static void main(String[] args) {
            MemoryStore store = new MemoryStore();
            SignupService s = new SignupService(store);
            s.signup("A@x.com");
            s.signup("b@Y.com");
            new Report(store).print();
        }
    }

    // ================= LEVEL 5: DSA USING JAVA =================

    // ---------- Searching Algorithms ----------

    // [149] Linear Search
    // input: 5
    // input: 8 3 9 3 1
    // input: 3
    static class P149_LinearSearch {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int[] a = new int[in.nextInt()];
            for (int i = 0; i < a.length; i++) a[i] = in.nextInt();
            int target = in.nextInt(), found = -1;
            for (int i = 0; i < a.length; i++) {
                if (a[i] == target) {
                    found = i;
                    break;
                }
            }
            System.out.println(found);
        }
    }

    // [150] Binary Search
    // input: 7
    // input: 2 5 8 12 16 23 38
    // input: 23
    static class P150_BinarySearch {
        static int search(int[] a, int target) {
            int lo = 0, hi = a.length - 1;
            while (lo <= hi) {
                int mid = (lo + hi) >>> 1;
                if (a[mid] == target) return mid;
                if (a[mid] < target) lo = mid + 1;
                else hi = mid - 1;
            }
            return -1;
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int[] a = new int[in.nextInt()];
            for (int i = 0; i < a.length; i++) a[i] = in.nextInt();
            System.out.println(search(a, in.nextInt()));
        }
    }

    // [151] First and Last Occurrence
    static class P151_FirstAndLastOccurrence {
        static int bound(int[] a, int x) {
            int lo = 0, hi = a.length;
            while (lo < hi) {
                int mid = (lo + hi) / 2;
                if (a[mid] < x) lo = mid + 1;
                else hi = mid;
            }
            return lo;
        }

        public static void main(String[] args) {
            int[] a = {1, 2, 4, 4, 4, 4, 7, 9};
            int first = bound(a, 4), last = bound(a, 5) - 1;
            System.out.println("first=" + first + " last=" + last + " count=" + (last - first + 1));
        }
    }

    // [152] Search Rotated Array
    static class P152_SearchRotatedArray {
        static int search(int[] a, int t) {
            int lo = 0, hi = a.length - 1;
            while (lo <= hi) {
                int m = (lo + hi) / 2;
                if (a[m] == t) return m;
                if (a[lo] <= a[m]) {
                    if (t >= a[lo] && t < a[m]) hi = m - 1;
                    else lo = m + 1;
                } else {
                    if (t > a[m] && t <= a[hi]) lo = m + 1;
                    else hi = m - 1;
                }
            }
            return -1;
        }

        public static void main(String[] args) {
            int[] a = {15, 18, 25, 2, 3, 6, 12};
            System.out.println(search(a, 3) + " " + search(a, 18) + " " + search(a, 7));
        }
    }

    // ---------- Sorting Algorithms ----------

    // [153] Bubble Sort
    // input: 5 2 9 1 5 6
    static class P153_BubbleSort {
        public static void main(String[] args) {
            int[] a = Arrays.stream(new Scanner(System.in).nextLine().trim().split("\\s+"))
                    .mapToInt(Integer::parseInt).toArray();
            for (int end = a.length - 1; end > 0; end--) {
                boolean swapped = false;
                for (int i = 0; i < end; i++) {
                    if (a[i] > a[i + 1]) {
                        int t = a[i];
                        a[i] = a[i + 1];
                        a[i + 1] = t;
                        swapped = true;
                    }
                }
                if (!swapped) break;
            }
            StringBuilder out = new StringBuilder();
            for (int v : a) out.append(v).append(' ');
            System.out.println(out.toString().trim());
        }
    }

    // [154] Selection Sort
    static class P154_SelectionSort {
        public static void main(String[] args) {
            int[] a = {64, 25, 12, 22, 11};
            for (int i = 0; i < a.length - 1; i++) {
                int min = i;
                for (int j = i + 1; j < a.length; j++) if (a[j] < a[min]) min = j;
                int t = a[i];
                a[i] = a[min];
                a[min] = t;
                System.out.println(Arrays.toString(a));
            }
        }
    }

    // [155] Insertion Sort
    static class P155_InsertionSort {
        public static void main(String[] args) {
            int[] a = {12, 11, 13, 5, 6};
            for (int i = 1; i < a.length; i++) {
                int key = a[i], j = i - 1;
                while (j >= 0 && a[j] > key) a[j + 1] = a[j--];
                a[j + 1] = key;
                System.out.println(Arrays.toString(a));
            }
        }
    }

    // [156] Merge Sort
    static class P156_MergeSort {
        static void sort(int[] a, int lo, int hi) {
            if (hi - lo < 2) return;
            int mid = (lo + hi) / 2;
            sort(a, lo, mid);
            sort(a, mid, hi);
            int[] left = Arrays.copyOfRange(a, lo, mid);
            int i = 0, j = mid, k = lo;
            while (i < left.length && j < hi) a[k++] = a[j] < left[i] ? a[j++] : left[i++];
            while (i < left.length) a[k++] = left[i++];
        }

        public static void main(String[] args) {
            int[] a = {38, 27, 43, 3, 9, 82, 10};
            sort(a, 0, a.length);
            System.out.println(Arrays.toString(a));
        }
    }

    // [157] Quick Sort
    static class P157_QuickSort {
        static void swap(int[] a, int i, int j) {
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
        }

        static void sort(int[] a, int lo, int hi) {
            if (lo >= hi) return;
            int pivot = a[hi], p = lo;
            for (int i = lo; i < hi; i++) if (a[i] < pivot) swap(a, i, p++);
            swap(a, p, hi);
            sort(a, lo, p - 1);
            sort(a, p + 1, hi);
        }

        public static void main(String[] args) {
            int[] a = {10, 80, 30, 90, 40, 50, 70};
            sort(a, 0, a.length - 1);
            System.out.println(Arrays.toString(a));
        }
    }

    // [158] Counting and Radix Sort
    static class P158_CountingAndRadixSort {
        static void radix(int[] a) {
            int max = Arrays.stream(a).max().orElse(0);
            for (int exp = 1; max / exp > 0; exp *= 10) {
                int[] count = new int[10], out = new int[a.length];
                for (int v : a) count[v / exp % 10]++;
                for (int d = 1; d < 10; d++) count[d] += count[d - 1];
                for (int i = a.length - 1; i >= 0; i--) out[--count[a[i] / exp % 10]] = a[i];
                System.arraycopy(out, 0, a, 0, a.length);
            }
        }

        public static void main(String[] args) {
            int[] a = {170, 45, 75, 90, 802, 24, 2, 66};
            radix(a);
            System.out.println(Arrays.toString(a));
        }
    }

    // ---------- Linked Lists ----------

    // [159] Singly Linked List
    static class P159_SinglyLinkedList {
        static class Node {
            int data;
            Node next;
            Node(int data) { this.data = data; }
        }

        static Node head;

        static void append(int v) {
            Node n = new Node(v);
            if (head == null) {
                head = n;
                return;
            }
            Node c = head;
            while (c.next != null) c = c.next;
            c.next = n;
        }

        static void delete(int v) {
            Node dummy = new Node(0);
            dummy.next = head;
            for (Node c = dummy; c.next != null; c = c.next) {
                if (c.next.data == v) {
                    c.next = c.next.next;
                    break;
                }
            }
            head = dummy.next;
        }

        static void print() {
            for (Node c = head; c != null; c = c.next) System.out.print(c.data + " -> ");
            System.out.println("null");
        }

        public static void main(String[] args) {
            for (int v : new int[] {10, 20, 30, 40}) append(v);
            print();
            delete(30);
            print();
            delete(10);
            print();
        }
    }

    // [160] Reverse Linked List
    // input: 1 2 3 4 5
    static class P160_ReverseLinkedList {
        static class Node {
            int data;
            Node next;
            Node(int data) { this.data = data; }
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            Node dummy = new Node(0), tail = dummy;
            while (in.hasNextInt()) tail = tail.next = new Node(in.nextInt());
            Node prev = null, cur = dummy.next;
            while (cur != null) {
                Node next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }
            StringBuilder out = new StringBuilder();
            for (Node n = prev; n != null; n = n.next) out.append(n.data).append(' ');
            System.out.println(out.toString().trim());
        }
    }

    // [161] Cycle Detection
    static class P161_CycleDetection {
        static class Node {
            int data;
            Node next;
            Node(int data) { this.data = data; }
        }

        static Node cycleStart(Node head) {
            Node slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (slow == fast) {
                    for (slow = head; slow != fast; slow = slow.next) fast = fast.next;
                    return slow;
                }
            }
            return null;
        }

        public static void main(String[] args) {
            Node[] n = new Node[6];
            for (int i = 0; i < 6; i++) n[i] = new Node(i + 1);
            for (int i = 0; i < 5; i++) n[i].next = n[i + 1];
            System.out.println(cycleStart(n[0]) == null);
            n[5].next = n[2];
            System.out.println("cycle starts at " + cycleStart(n[0]).data);
        }
    }

    // [162] Doubly Linked List
    static class P162_DoublyLinkedList {
        static class Node {
            String data;
            Node prev, next;
            Node(String data) { this.data = data; }
        }

        public static void main(String[] args) {
            Node head = null, tail = null;
            for (String s : new String[] {"a", "b", "c"}) {
                Node n = new Node(s);
                if (head == null) head = tail = n;
                else {
                    tail.next = n;
                    n.prev = tail;
                    tail = n;
                }
            }
            for (Node c = head; c != null; c = c.next) System.out.print(c.data);
            System.out.println();
            for (Node c = tail; c != null; c = c.prev) System.out.print(c.data);
            System.out.println();
        }
    }

    // ---------- Stack and Queue ----------

    // [163] Array Stack
    static class P163_ArrayStack {
        static int[] data = new int[5];
        static int top = -1;

        static void push(int v) {
            if (top == data.length - 1) System.out.println("overflow " + v);
            else data[++top] = v;
        }

        static int pop() {
            if (top < 0) throw new IllegalStateException("underflow");
            return data[top--];
        }

        public static void main(String[] args) {
            for (int i = 1; i <= 6; i++) push(i);
            while (top >= 0) System.out.print(pop() + " ");
            System.out.println();
        }
    }

    // [164] Circular Queue
    static class P164_CircularQueue {
        static int[] q = new int[4];
        static int front = 0, size = 0;

        static boolean offer(int v) {
            if (size == q.length) return false;
            q[(front + size++) % q.length] = v;
            return true;
        }

        static int poll() {
            int v = q[front];
            front = (front + 1) % q.length;
            size--;
            return v;
        }

        public static void main(String[] args) {
            for (int i = 1; i <= 5; i++) System.out.println("offer " + i + " " + offer(i));
            System.out.println("poll " + poll());
            System.out.println("poll " + poll());
            offer(6);
            offer(7);
            while (size > 0) System.out.print(poll() + " ");
            System.out.println();
        }
    }

    // [165] Evaluate Postfix
    // input: 5 1 2 + 4 * + 3 -
    static class P165_EvaluatePostfix {
        public static void main(String[] args) {
            Deque<Integer> st = new ArrayDeque<>();
            for (String t : new Scanner(System.in).nextLine().trim().split("\\s+")) {
                if (t.matches("-?\\d+")) st.push(Integer.parseInt(t));
                else {
                    int b = st.pop(), a = st.pop();
                    st.push(switch (t) {
                        case "+" -> a + b;
                        case "-" -> a - b;
                        case "*" -> a * b;
                        default -> a / b;
                    });
                }
            }
            System.out.println(st.pop());
        }
    }

    // [166] Next Greater Element
    static class P166_NextGreaterElement {
        public static void main(String[] args) {
            int[] a = {4, 5, 2, 25, 7, 8};
            int[] res = new int[a.length];
            Arrays.fill(res, -1);
            Deque<Integer> st = new ArrayDeque<>();
            for (int i = 0; i < a.length; i++) {
                while (!st.isEmpty() && a[st.peek()] < a[i]) res[st.pop()] = a[i];
                st.push(i);
            }
            System.out.println(Arrays.toString(res));
        }
    }

    // ---------- Binary Trees ----------

    // [167] Tree Traversals
    static class P167_TreeTraversals {
        static class Node {
            int v;
            Node left, right;
            Node(int v, Node l, Node r) { this.v = v; left = l; right = r; }
        }

        static void inorder(Node n) {
            if (n == null) return;
            inorder(n.left);
            System.out.print(n.v + " ");
            inorder(n.right);
        }

        static void preorder(Node n) {
            if (n == null) return;
            System.out.print(n.v + " ");
            preorder(n.left);
            preorder(n.right);
        }

        static void postorder(Node n) {
            if (n == null) return;
            postorder(n.left);
            postorder(n.right);
            System.out.print(n.v + " ");
        }

        public static void main(String[] args) {
            Node root = new Node(1, new Node(2, new Node(4, null, null), new Node(5, null, null)),
                    new Node(3, null, new Node(6, null, null)));
            inorder(root);
            System.out.println();
            preorder(root);
            System.out.println();
            postorder(root);
            System.out.println();
        }
    }

    // [168] Level Order and Height
    static class P168_LevelOrderAndHeight {
        static class Node {
            int v;
            Node left, right;
            Node(int v) { this.v = v; }
        }

        static int height(Node n) {
            return n == null ? 0 : 1 + Math.max(height(n.left), height(n.right));
        }

        public static void main(String[] args) {
            Node[] n = new Node[8];
            for (int i = 1; i < 8; i++) n[i] = new Node(i);
            for (int i = 1; i <= 3; i++) {
                n[i].left = n[2 * i];
                n[i].right = n[2 * i + 1];
            }
            Queue<Node> q = new ArrayDeque<>();
            q.add(n[1]);
            while (!q.isEmpty()) {
                for (int k = q.size(); k > 0; k--) {
                    Node c = q.poll();
                    System.out.print(c.v + " ");
                    if (c.left != null) q.add(c.left);
                    if (c.right != null) q.add(c.right);
                }
                System.out.println();
            }
            System.out.println("height " + height(n[1]));
        }
    }

    // [169] Diameter and Mirror
    static class P169_DiameterAndMirror {
        static class Node {
            int v;
            Node left, right;
            Node(int v) { this.v = v; }
        }

        static int best;

        static int depth(Node n) {
            if (n == null) return 0;
            int l = depth(n.left), r = depth(n.right);
            best = Math.max(best, l + r);
            return 1 + Math.max(l, r);
        }

        static void mirror(Node n) {
            if (n == null) return;
            Node t = n.left;
            n.left = n.right;
            n.right = t;
            mirror(n.left);
            mirror(n.right);
        }

        static String show(Node n) {
            return n == null ? "-" : n.v + "(" + show(n.left) + "," + show(n.right) + ")";
        }

        public static void main(String[] args) {
            Node root = new Node(1);
            root.left = new Node(2);
            root.right = new Node(3);
            root.left.left = new Node(4);
            root.left.right = new Node(5);
            depth(root);
            System.out.println("diameter edges " + best);
            System.out.println(show(root));
            mirror(root);
            System.out.println(show(root));
        }
    }

    // ---------- Binary Search Trees ----------

    // [170] BST Insert and Search
    // input: 50 30 70 20 40 60 80
    static class P170_BSTInsertAndSearch {
        static class Node {
            int v;
            Node left, right;
            Node(int v) { this.v = v; }
        }

        static Node insert(Node root, int v) {
            if (root == null) return new Node(v);
            if (v < root.v) root.left = insert(root.left, v);
            else root.right = insert(root.right, v);
            return root;
        }

        static void inorder(Node n, StringBuilder out) {
            if (n == null) return;
            inorder(n.left, out);
            out.append(n.v).append(' ');
            inorder(n.right, out);
        }

        static int height(Node n) {
            return n == null ? 0 : 1 + Math.max(height(n.left), height(n.right));
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            Node root = null;
            while (in.hasNextInt()) root = insert(root, in.nextInt());
            StringBuilder out = new StringBuilder();
            inorder(root, out);
            System.out.println(out.toString().trim());
            System.out.println("height " + height(root));
        }
    }

    // [171] BST Delete
    static class P171_BSTDelete {
        static class Node {
            int v;
            Node left, right;
            Node(int v) { this.v = v; }
        }

        static Node insert(Node n, int v) {
            if (n == null) return new Node(v);
            if (v < n.v) n.left = insert(n.left, v);
            else n.right = insert(n.right, v);
            return n;
        }

        static Node delete(Node n, int v) {
            if (n == null) return null;
            if (v < n.v) n.left = delete(n.left, v);
            else if (v > n.v) n.right = delete(n.right, v);
            else {
                if (n.left == null) return n.right;
                if (n.right == null) return n.left;
                Node s = n.right;
                while (s.left != null) s = s.left;
                n.v = s.v;
                n.right = delete(n.right, s.v);
            }
            return n;
        }

        static void print(Node n) {
            if (n == null) return;
            print(n.left);
            System.out.print(n.v + " ");
            print(n.right);
        }

        public static void main(String[] args) {
            Node root = null;
            for (int v : new int[] {50, 30, 70, 20, 40, 60, 80}) root = insert(root, v);
            for (int v : new int[] {20, 30, 50}) {
                root = delete(root, v);
                print(root);
                System.out.println();
            }
        }
    }

    // [172] Validate BST and LCA
    static class P172_ValidateBSTAndLCA {
        record Node(int v, Node left, Node right) {}

        static boolean valid(Node n, long lo, long hi) {
            return n == null || n.v() > lo && n.v() < hi
                    && valid(n.left(), lo, n.v()) && valid(n.right(), n.v(), hi);
        }

        static int lca(Node n, int a, int b) {
            if (a < n.v() && b < n.v()) return lca(n.left(), a, b);
            if (a > n.v() && b > n.v()) return lca(n.right(), a, b);
            return n.v();
        }

        public static void main(String[] args) {
            Node root = new Node(20,
                    new Node(8, new Node(4, null, null), new Node(12, null, null)),
                    new Node(22, null, null));
            System.out.println(valid(root, Long.MIN_VALUE, Long.MAX_VALUE));
            System.out.println(lca(root, 4, 12) + " " + lca(root, 4, 22));
        }
    }

    // ---------- Heaps ----------

    // [173] Min Heap from Scratch
    static class P173_MinHeapFromScratch {
        static int[] h = new int[32];
        static int size;

        static void add(int v) {
            int i = size++;
            while (i > 0 && h[(i - 1) / 2] > v) {
                h[i] = h[(i - 1) / 2];
                i = (i - 1) / 2;
            }
            h[i] = v;
        }

        static int poll() {
            int top = h[0], v = h[--size], i = 0;
            while (2 * i + 1 < size) {
                int c = 2 * i + 1;
                if (c + 1 < size && h[c + 1] < h[c]) c++;
                if (h[c] >= v) break;
                h[i] = h[c];
                i = c;
            }
            h[i] = v;
            return top;
        }

        public static void main(String[] args) {
            for (int v : new int[] {9, 4, 7, 1, 8, 2}) add(v);
            while (size > 0) System.out.print(poll() + " ");
            System.out.println();
        }
    }

    // [174] Heap Sort
    static class P174_HeapSort {
        static void sift(int[] a, int i, int n) {
            while (2 * i + 1 < n) {
                int c = 2 * i + 1;
                if (c + 1 < n && a[c + 1] > a[c]) c++;
                if (a[i] >= a[c]) return;
                int t = a[i];
                a[i] = a[c];
                a[c] = t;
                i = c;
            }
        }

        public static void main(String[] args) {
            int[] a = {12, 11, 13, 5, 6, 7};
            for (int i = a.length / 2 - 1; i >= 0; i--) sift(a, i, a.length);
            for (int end = a.length - 1; end > 0; end--) {
                int t = a[0];
                a[0] = a[end];
                a[end] = t;
                sift(a, 0, end);
            }
            System.out.println(Arrays.toString(a));
        }
    }

    // [175] Kth Largest Element
    // input: 3
    // input: 7 10 4 20 15 1
    static class P175_KthLargestElement {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int k = in.nextInt();
            PriorityQueue<Integer> heap = new PriorityQueue<>();
            while (in.hasNextInt()) {
                heap.add(in.nextInt());
                if (heap.size() > k) heap.poll();
            }
            System.out.println(heap.peek());
        }
    }

    // ---------- Hashing ----------

    // [176] Two Sum
    // input: 9
    // input: 2 7 11 15
    static class P176_TwoSum {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int target = in.nextInt();
            Map<Integer, Integer> seen = new HashMap<>();
            for (int i = 0; in.hasNextInt(); i++) {
                int v = in.nextInt();
                Integer j = seen.get(target - v);
                if (j != null) {
                    System.out.println(j + " " + i);
                    return;
                }
                seen.put(v, i);
            }
            System.out.println("none");
        }
    }

    // [177] Hash Table with Chaining
    static class P177_HashTableWithChaining {
        record Entry(String key, int value) {}

        @SuppressWarnings("unchecked")
        static LinkedList<Entry>[] table = new LinkedList[4];

        static int slot(String k) {
            return Math.floorMod(k.hashCode(), table.length);
        }

        static void put(String k, int v) {
            int i = slot(k);
            if (table[i] == null) table[i] = new LinkedList<>();
            table[i].removeIf(e -> e.key().equals(k));
            table[i].add(new Entry(k, v));
        }

        static Integer get(String k) {
            if (table[slot(k)] == null) return null;
            for (Entry e : table[slot(k)]) if (e.key().equals(k)) return e.value();
            return null;
        }

        public static void main(String[] args) {
            String[] keys = {"red", "green", "blue", "cyan", "teal"};
            for (int i = 0; i < keys.length; i++) put(keys[i], i);
            put("red", 100);
            System.out.println(get("red") + " " + get("teal") + " " + get("pink"));
            for (int i = 0; i < table.length; i++) System.out.println(i + ": " + table[i]);
        }
    }

    // [178] Longest Consecutive Sequence
    static class P178_LongestConsecutiveSequence {
        public static void main(String[] args) {
            int[] a = {100, 4, 200, 1, 3, 2};
            Set<Integer> set = new HashSet<>();
            for (int v : a) set.add(v);
            int best = 0;
            for (int v : set) {
                if (set.contains(v - 1)) continue;
                int len = 1;
                while (set.contains(v + len)) len++;
                best = Math.max(best, len);
            }
            System.out.println(best);
        }
    }

    // ---------- Graphs ----------

    // [179] Adjacency List and Matrix
    static class P179_AdjacencyListAndMatrix {
        public static void main(String[] args) {
            int n = 4;
            int[][] edges = {{0, 1}, {0, 2}, {1, 2}, {2, 3}};
            List<List<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
            int[][] matrix = new int[n][n];
            for (int[] e : edges) {
                adj.get(e[0]).add(e[1]);
                adj.get(e[1]).add(e[0]);
                matrix[e[0]][e[1]] = matrix[e[1]][e[0]] = 1;
            }
            for (int i = 0; i < n; i++) System.out.println(i + " -> " + adj.get(i));
            for (int[] row : matrix) System.out.println(Arrays.toString(row));
        }
    }

    // [180] Dijkstra Shortest Path
    static class P180_DijkstraShortestPath {
        public static void main(String[] args) {
            int[][] edges = {{0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 1}, {2, 3, 5}, {3, 4, 3}};
            List<List<int[]>> g = new ArrayList<>();
            for (int i = 0; i < 5; i++) g.add(new ArrayList<>());
            for (int[] e : edges) g.get(e[0]).add(new int[] {e[1], e[2]});
            int[] dist = new int[5];
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[0] = 0;
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
            pq.add(new int[] {0, 0});
            while (!pq.isEmpty()) {
                int[] cur = pq.poll();
                if (cur[1] > dist[cur[0]]) continue;
                for (int[] e : g.get(cur[0])) {
                    int d = cur[1] + e[1];
                    if (d < dist[e[0]]) {
                        dist[e[0]] = d;
                        pq.add(new int[] {e[0], d});
                    }
                }
            }
            System.out.println(Arrays.toString(dist));
        }
    }

    // [181] Topological Sort
    static class P181_TopologicalSort {
        public static void main(String[] args) {
            String[] course = {"Basics", "OOP", "Collections", "Streams", "Projects"};
            int[][] pre = {{0, 1}, {1, 2}, {2, 3}, {1, 4}, {3, 4}};
            List<List<Integer>> g = new ArrayList<>();
            for (int i = 0; i < course.length; i++) g.add(new ArrayList<>());
            int[] indeg = new int[course.length];
            for (int[] p : pre) {
                g.get(p[0]).add(p[1]);
                indeg[p[1]]++;
            }
            Queue<Integer> q = new ArrayDeque<>();
            for (int i = 0; i < indeg.length; i++) if (indeg[i] == 0) q.add(i);
            while (!q.isEmpty()) {
                int u = q.poll();
                System.out.println(course[u]);
                for (int v : g.get(u)) if (--indeg[v] == 0) q.add(v);
            }
        }
    }

    // [182] Union Find Kruskal MST
    static class P182_UnionFindKruskalMST {
        static int[] parent;

        static int find(int x) {
            return parent[x] == x ? x : (parent[x] = find(parent[x]));
        }

        public static void main(String[] args) {
            int[][] edges = {{0, 1, 10}, {0, 2, 6}, {0, 3, 5}, {1, 3, 15}, {2, 3, 4}};
            parent = new int[] {0, 1, 2, 3};
            Arrays.sort(edges, (a, b) -> a[2] - b[2]);
            int total = 0;
            for (int[] e : edges) {
                int a = find(e[0]), b = find(e[1]);
                if (a == b) continue;
                parent[a] = b;
                total += e[2];
                System.out.println(e[0] + " - " + e[1] + " : " + e[2]);
            }
            System.out.println("MST weight " + total);
        }
    }

    // ---------- BFS and DFS ----------

    // [183] Breadth First Search
    static class P183_BreadthFirstSearch {
        public static void main(String[] args) {
            int[][] g = {{1, 2}, {0, 3, 4}, {0, 5}, {1}, {1, 5}, {2, 4}};
            boolean[] seen = new boolean[g.length];
            Queue<Integer> q = new ArrayDeque<>();
            q.add(0);
            seen[0] = true;
            while (!q.isEmpty()) {
                int u = q.poll();
                System.out.print(u + " ");
                for (int v : g[u]) {
                    if (!seen[v]) {
                        seen[v] = true;
                        q.add(v);
                    }
                }
            }
            System.out.println();
        }
    }

    // [184] Depth First Search
    static class P184_DepthFirstSearch {
        static int[][] g = {{1, 2}, {0, 3, 4}, {0, 5}, {1}, {1, 5}, {2, 4}};
        static boolean[] seen = new boolean[6];

        static void dfs(int u) {
            seen[u] = true;
            System.out.print(u + " ");
            for (int v : g[u]) if (!seen[v]) dfs(v);
        }

        public static void main(String[] args) {
            dfs(0);
            System.out.println();
        }
    }

    // [185] Count Islands
    // input: 4 5
    // input: 11000
    // input: 11010
    // input: 00100
    // input: 00011
    static class P185_CountIslands {
        static char[][] g;

        static void sink(int r, int c) {
            if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != '1') return;
            g[r][c] = '0';
            sink(r + 1, c);
            sink(r - 1, c);
            sink(r, c + 1);
            sink(r, c - 1);
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            g = new char[in.nextInt()][];
            in.nextInt();
            for (int i = 0; i < g.length; i++) g[i] = in.next().toCharArray();
            int count = 0;
            for (int r = 0; r < g.length; r++)
                for (int c = 0; c < g[0].length; c++)
                    if (g[r][c] == '1') {
                        count++;
                        sink(r, c);
                    }
            System.out.println(count);
        }
    }

    // ---------- Dynamic Programming ----------

    // [186] Memoized Fibonacci
    static class P186_MemoizedFibonacci {
        static long[] memo = new long[91];

        static long fib(int n) {
            if (n < 2) return n;
            if (memo[n] == 0) memo[n] = fib(n - 1) + fib(n - 2);
            return memo[n];
        }

        public static void main(String[] args) {
            System.out.println(fib(10));
            System.out.println(fib(90));
        }
    }

    // [187] 0 1 Knapsack
    // input: 7 4
    // input: 1 1
    // input: 3 4
    // input: 4 5
    // input: 5 7
    static class P187_01Knapsack {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int cap = in.nextInt(), n = in.nextInt();
            int[] best = new int[cap + 1];
            for (int i = 0; i < n; i++) {
                int w = in.nextInt(), v = in.nextInt();
                for (int c = cap; c >= w; c--) best[c] = Math.max(best[c], best[c - w] + v);
            }
            System.out.println(best[cap]);
        }
    }

    // [188] Longest Common Subsequence
    // input: ACADEMY ABRACADABRA
    static class P188_LongestCommonSubsequence {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            String a = in.next(), b = in.next();
            int[][] dp = new int[a.length() + 1][b.length() + 1];
            for (int i = a.length() - 1; i >= 0; i--)
                for (int j = b.length() - 1; j >= 0; j--)
                    dp[i][j] = a.charAt(i) == b.charAt(j)
                            ? 1 + dp[i + 1][j + 1] : Math.max(dp[i + 1][j], dp[i][j + 1]);
            StringBuilder s = new StringBuilder();
            for (int i = 0, j = 0; i < a.length() && j < b.length(); ) {
                if (a.charAt(i) == b.charAt(j)) {
                    s.append(a.charAt(i++));
                    j++;
                } else if (dp[i + 1][j] >= dp[i][j + 1]) i++;
                else j++;
            }
            System.out.println(dp[0][0] + " " + s);
        }
    }

    // [189] Coin Change
    // input: 63
    // input: 1 5 10 21 25
    static class P189_CoinChange {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int amount = in.nextInt();
            int[] dp = new int[amount + 1];
            Arrays.fill(dp, amount + 1);
            dp[0] = 0;
            while (in.hasNextInt()) {
                int c = in.nextInt();
                for (int a = c; a <= amount; a++) dp[a] = Math.min(dp[a], dp[a - c] + 1);
            }
            System.out.println(dp[amount] > amount ? -1 : dp[amount]);
        }
    }

    // [190] Longest Increasing Subsequence
    static class P190_LongestIncreasingSubsequence {
        public static void main(String[] args) {
            int[] a = {10, 9, 2, 5, 3, 7, 101, 18};
            int[] tails = new int[a.length];
            int len = 0;
            for (int v : a) {
                int i = Arrays.binarySearch(tails, 0, len, v);
                if (i < 0) i = -i - 1;
                tails[i] = v;
                if (i == len) len++;
            }
            System.out.println(len);
        }
    }

    // ---------- Greedy Algorithms ----------

    // [191] Activity Selection
    static class P191_ActivitySelection {
        public static void main(String[] args) {
            int[][] act = {{5, 9}, {1, 2}, {3, 4}, {0, 6}, {5, 7}, {8, 9}};
            Arrays.sort(act, (a, b) -> a[1] - b[1]);
            int end = -1, count = 0;
            for (int[] a : act) {
                if (a[0] > end) {
                    System.out.println(Arrays.toString(a));
                    end = a[1];
                    count++;
                }
            }
            System.out.println("chosen " + count);
        }
    }

    // [192] Fractional Knapsack
    static class P192_FractionalKnapsack {
        record Item(double value, double weight) {}

        public static void main(String[] args) {
            Item[] items = {new Item(60, 10), new Item(100, 20), new Item(120, 30)};
            Arrays.sort(items, (a, b) -> Double.compare(b.value() / b.weight(), a.value() / a.weight()));
            double cap = 50, total = 0;
            for (Item i : items) {
                double take = Math.min(cap, i.weight());
                total += i.value() * take / i.weight();
                cap -= take;
            }
            System.out.println(total);
        }
    }

    // [193] Huffman Coding
    static class P193_HuffmanCoding {
        record Node(int freq, char ch, Node left, Node right) {}

        static void codes(Node n, String path) {
            if (n.left() == null) {
                System.out.println(n.ch() + " " + path);
                return;
            }
            codes(n.left(), path + "0");
            codes(n.right(), path + "1");
        }

        public static void main(String[] args) {
            char[] chars = {'a', 'b', 'c', 'd', 'e', 'f'};
            int[] freq = {45, 13, 12, 16, 9, 5};
            PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.freq() - b.freq());
            for (int i = 0; i < chars.length; i++) pq.add(new Node(freq[i], chars[i], null, null));
            while (pq.size() > 1) {
                Node a = pq.poll(), b = pq.poll();
                pq.add(new Node(a.freq() + b.freq(), '*', a, b));
            }
            codes(pq.poll(), "");
        }
    }

    // ---------- Backtracking ----------

    // [194] N Queens
    // input: 4
    static class P194_NQueens {
        static int n, solutions;
        static int[] col;

        static void place(int row) {
            if (row == n) {
                solutions++;
                for (int c : col) System.out.println(".".repeat(c) + "Q" + ".".repeat(n - c - 1));
                System.out.println();
                return;
            }
            for (int c = 0; c < n; c++) {
                boolean safe = true;
                for (int r = 0; r < row && safe; r++) safe = col[r] != c && Math.abs(col[r] - c) != row - r;
                if (safe) {
                    col[row] = c;
                    place(row + 1);
                }
            }
        }

        public static void main(String[] args) {
            n = new Scanner(System.in).nextInt();
            col = new int[n];
            place(0);
            System.out.println("solutions " + solutions);
        }
    }

    // [195] Permutations
    // input: abc
    static class P195_Permutations {
        static void permute(String done, String left) {
            if (left.isEmpty()) System.out.println(done);
            for (int i = 0; i < left.length(); i++) {
                permute(done + left.charAt(i), left.substring(0, i) + left.substring(i + 1));
            }
        }

        public static void main(String[] args) {
            permute("", new Scanner(System.in).next());
        }
    }

    // [196] Sudoku Solver 4x4
    static class P196_SudokuSolver4x4 {
        static int[][] g = {{1, 0, 0, 4}, {0, 0, 1, 0}, {0, 1, 0, 0}, {4, 0, 0, 1}};

        static boolean ok(int r, int c, int v) {
            for (int i = 0; i < 4; i++) if (g[r][i] == v || g[i][c] == v) return false;
            for (int i = r / 2 * 2; i < r / 2 * 2 + 2; i++)
                for (int j = c / 2 * 2; j < c / 2 * 2 + 2; j++) if (g[i][j] == v) return false;
            return true;
        }

        static boolean solve(int cell) {
            if (cell == 16) return true;
            int r = cell / 4, c = cell % 4;
            if (g[r][c] != 0) return solve(cell + 1);
            for (int v = 1; v <= 4; v++) {
                if (!ok(r, c, v)) continue;
                g[r][c] = v;
                if (solve(cell + 1)) return true;
                g[r][c] = 0;
            }
            return false;
        }

        public static void main(String[] args) {
            System.out.println(solve(0));
            for (int[] row : g) System.out.println(java.util.Arrays.toString(row));
        }
    }

    // ---------- Sliding Window ----------

    // [197] Max Sum Window
    // input: 3
    // input: 2 1 5 1 3 2
    static class P197_MaxSumWindow {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int k = Integer.parseInt(in.nextLine().trim());
            int[] a = Arrays.stream(in.nextLine().trim().split("\\s+")).mapToInt(Integer::parseInt).toArray();
            int sum = 0, best = Integer.MIN_VALUE;
            for (int i = 0; i < a.length; i++) {
                sum += a[i];
                if (i >= k) sum -= a[i - k];
                if (i >= k - 1) best = Math.max(best, sum);
            }
            System.out.println(best);
        }
    }

    // [198] Longest Unique Substring
    // input: abcabcbbxyz
    static class P198_LongestUniqueSubstring {
        public static void main(String[] args) {
            String s = new Scanner(System.in).next();
            Map<Character, Integer> last = new HashMap<>();
            int best = 0;
            for (int r = 0, l = 0; r < s.length(); r++) {
                Integer p = last.put(s.charAt(r), r);
                if (p != null) l = Math.max(l, p + 1);
                best = Math.max(best, r - l + 1);
            }
            System.out.println(best);
        }
    }

    // [199] Sliding Window Maximum
    static class P199_SlidingWindowMaximum {
        public static void main(String[] args) {
            int[] a = {1, 3, -1, -3, 5, 3, 6, 7};
            int k = 3;
            Deque<Integer> d = new ArrayDeque<>();
            for (int i = 0; i < a.length; i++) {
                while (!d.isEmpty() && a[d.peekLast()] <= a[i]) d.pollLast();
                d.add(i);
                if (d.peek() <= i - k) d.poll();
                if (i >= k - 1) System.out.print(a[d.peek()] + " ");
            }
            System.out.println();
        }
    }

    // ---------- Two Pointers ----------

    // [200] Pair with Target Sum
    static class P200_PairWithTargetSum {
        public static void main(String[] args) {
            int[] a = {1, 3, 4, 6, 8, 11};
            int target = 14, i = 0, j = a.length - 1;
            while (i < j) {
                int sum = a[i] + a[j];
                if (sum == target) {
                    System.out.println(a[i] + " + " + a[j]);
                    i++;
                    j--;
                } else if (sum < target) i++;
                else j--;
            }
        }
    }

    // [201] Remove Duplicates In Place
    static class P201_RemoveDuplicatesInPlace {
        public static void main(String[] args) {
            int[] a = {1, 1, 2, 2, 2, 3, 4, 4, 5};
            int w = 1;
            for (int r = 1; r < a.length; r++) if (a[r] != a[w - 1]) a[w++] = a[r];
            System.out.println(w + " " + Arrays.toString(Arrays.copyOf(a, w)));
        }
    }

    // [202] Trapping Rain Water
    // input: 0 1 0 2 1 0 1 3 2 1 2 1
    static class P202_TrappingRainWater {
        public static void main(String[] args) {
            int[] h = Arrays.stream(new Scanner(System.in).nextLine().trim().split("\\s+"))
                    .mapToInt(Integer::parseInt).toArray();
            int i = 0, j = h.length - 1, left = 0, right = 0, water = 0;
            while (i <= j) {
                if (left <= right) {
                    left = Math.max(left, h[i]);
                    water += left - h[i++];
                } else {
                    right = Math.max(right, h[j]);
                    water += right - h[j--];
                }
            }
            System.out.println(water);
        }
    }

    // ---------- Tries ----------

    // [203] Trie Insert and Search
    static class P203_TrieInsertAndSearch {
        static class Trie {
            private final Trie[] next = new Trie[26];
            private boolean word;

            void insert(String s) {
                Trie t = this;
                for (char c : s.toCharArray()) {
                    if (t.next[c - 'a'] == null) t.next[c - 'a'] = new Trie();
                    t = t.next[c - 'a'];
                }
                t.word = true;
            }

            Trie walk(String s) {
                Trie t = this;
                for (int i = 0; t != null && i < s.length(); i++) t = t.next[s.charAt(i) - 'a'];
                return t;
            }
        }

        public static void main(String[] args) {
            Trie root = new Trie();
            for (String w : "java jar jam jvm".split(" ")) root.insert(w);
            System.out.println(root.walk("jar").word);
            System.out.println(root.walk("ja").word);
            System.out.println(root.walk("jv") != null);
            System.out.println(root.walk("py") != null);
        }
    }

    // [204] Autocomplete
    // input: car
    static class P204_Autocomplete {
        static class Node {
            Map<Character, Node> next = new TreeMap<>();
            boolean end;
        }

        static void collect(Node n, String prefix) {
            if (n.end) System.out.println(prefix);
            n.next.forEach((c, child) -> collect(child, prefix + c));
        }

        public static void main(String[] args) {
            Node root = new Node();
            for (String w : new String[] {"car", "cart", "carbon", "cat", "dog"}) {
                Node n = root;
                for (char c : w.toCharArray()) n = n.next.computeIfAbsent(c, k -> new Node());
                n.end = true;
            }
            String p = new Scanner(System.in).next();
            Node n = root;
            for (int i = 0; n != null && i < p.length(); i++) n = n.next.get(p.charAt(i));
            if (n == null) System.out.println("no match");
            else collect(n, p);
        }
    }

    // ---------- Advanced Problem Solving ----------

    // [205] Maximum Subarray Kadane
    // input: -2 1 -3 4 -1 2 1 -5 4
    static class P205_MaximumSubarrayKadane {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            long best = Long.MIN_VALUE, run = 0;
            while (in.hasNextInt()) {
                int v = in.nextInt();
                run = Math.max(v, run + v);
                best = Math.max(best, run);
            }
            System.out.println(best);
        }
    }

    // [206] Merge Intervals
    static class P206_MergeIntervals {
        public static void main(String[] args) {
            int[][] in = {{8, 10}, {1, 3}, {15, 18}, {2, 6}, {17, 20}};
            Arrays.sort(in, (a, b) -> a[0] - b[0]);
            List<int[]> out = new ArrayList<>();
            for (int[] cur : in) {
                if (!out.isEmpty() && cur[0] <= out.get(out.size() - 1)[1]) {
                    int[] last = out.get(out.size() - 1);
                    last[1] = Math.max(last[1], cur[1]);
                } else out.add(cur);
            }
            out.forEach(x -> System.out.println(Arrays.toString(x)));
        }
    }

    // [207] Sieve and Modular Power
    static class P207_SieveAndModularPower {
        static long power(long b, long e, long mod) {
            long r = 1;
            for (b %= mod; e > 0; e >>= 1, b = b * b % mod) {
                if ((e & 1) == 1) r = r * b % mod;
            }
            return r;
        }

        public static void main(String[] args) {
            boolean[] composite = new boolean[100_001];
            int count = 0;
            for (int i = 2; i <= 100_000; i++) {
                if (composite[i]) continue;
                count++;
                for (long j = (long) i * i; j <= 100_000; j += i) composite[(int) j] = true;
            }
            System.out.println("primes up to 100000: " + count);
            System.out.println(power(2, 1_000_000, 1_000_000_007));
        }
    }

    // ================= LEVEL 6: REAL-WORLD JAVA PROJECTS =================

    // ---------- Calculator ----------

    // [208] Expression Calculator
    // input: 2 + 3 * (4 - 1) / 2
    static class P208_ExpressionCalculator {
        static String s;
        static int p;

        static double expression() {
            double v = term();
            while (p < s.length() && (s.charAt(p) == '+' || s.charAt(p) == '-')) {
                v = s.charAt(p++) == '+' ? v + term() : v - term();
            }
            return v;
        }

        static double term() {
            double v = factor();
            while (p < s.length() && (s.charAt(p) == '*' || s.charAt(p) == '/')) {
                v = s.charAt(p++) == '*' ? v * factor() : v / factor();
            }
            return v;
        }

        static double factor() {
            if (s.charAt(p) == '-') {
                p++;
                return -factor();
            }
            if (s.charAt(p) == '(') {
                p++;
                double v = expression();
                p++;
                return v;
            }
            int start = p;
            while (p < s.length() && (Character.isDigit(s.charAt(p)) || s.charAt(p) == '.')) p++;
            return Double.parseDouble(s.substring(start, p));
        }

        public static void main(String[] args) {
            s = new Scanner(System.in).nextLine().replace(" ", "");
            System.out.printf("%.2f%n", expression());
        }
    }

    // [209] Menu Calculator
    // input: 12 + 30
    // input: 9 / 0
    // input: 6 ^ 3
    // input: quit
    static class P209_MenuCalculator {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            while (in.hasNextDouble()) {
                double a = in.nextDouble();
                String op = in.next();
                double b = in.nextDouble();
                String result = switch (op) {
                    case "+" -> String.valueOf(a + b);
                    case "-" -> String.valueOf(a - b);
                    case "*" -> String.valueOf(a * b);
                    case "/" -> b == 0 ? "cannot divide by zero" : String.valueOf(a / b);
                    case "^" -> String.valueOf(Math.pow(a, b));
                    default -> "unknown operator";
                };
                System.out.println(a + " " + op + " " + b + " = " + result);
            }
            System.out.println("calculator closed");
        }
    }

    // ---------- ATM Simulation ----------

    // [210] ATM Machine
    // input: 1234
    // input: balance
    // input: withdraw 700
    // input: withdraw 9000
    // input: deposit 250
    // input: history
    // input: exit
    static class P210_ATMMachine {
        static int balance = 5000;
        static final List<String> history = new ArrayList<>();

        static void withdraw(int amt) {
            if (amt <= 0 || amt % 100 != 0) System.out.println("Enter multiples of 100");
            else if (amt > balance) System.out.println("Insufficient balance");
            else {
                balance -= amt;
                history.add("withdraw " + amt);
                System.out.println("Collect cash: " + amt);
            }
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            for (int tries = 1; !in.nextLine().equals("1234"); tries++) {
                System.out.println("Wrong PIN");
                if (tries == 3 || !in.hasNextLine()) {
                    System.out.println("Card blocked");
                    return;
                }
            }
            while (in.hasNext()) {
                switch (in.next()) {
                    case "balance" -> System.out.println("Balance: " + balance);
                    case "withdraw" -> withdraw(in.nextInt());
                    case "deposit" -> {
                        int amt = in.nextInt();
                        balance += amt;
                        history.add("deposit " + amt);
                        System.out.println("Deposited " + amt);
                    }
                    case "history" -> history.forEach(System.out::println);
                    case "exit" -> {
                        System.out.println("Thank you. Final balance " + balance);
                        return;
                    }
                    default -> System.out.println("Unknown option");
                }
            }
        }
    }

    // ---------- Banking Management System ----------

    // [211] Bank with Accounts and Interest
    // input: open Asha 1000
    // input: open Ben 500
    // input: transfer 1001 1002 300
    // input: transfer 1002 1001 5000
    // input: interest
    // input: list
    static class P211_BankWithAccountsAndInterest {
        static abstract class Account {
            final int number;
            final String owner;
            protected double balance;

            Account(int number, String owner, double balance) {
                this.number = number;
                this.owner = owner;
                this.balance = balance;
            }

            abstract double rate();

            void withdraw(double amt) {
                if (amt <= 0 || amt > balance) throw new IllegalArgumentException("insufficient funds");
                balance -= amt;
            }
        }

        static class Savings extends Account {
            Savings(int n, String o, double b) { super(n, o, b); }
            double rate() { return 0.04; }
        }

        static class Bank {
            private final Map<Integer, Account> accounts = new LinkedHashMap<>();
            private int next = 1001;

            Account open(String owner, double amount) {
                Account a = new Savings(next++, owner, amount);
                accounts.put(a.number, a);
                return a;
            }

            void transfer(int from, int to, double amt) {
                Account a = accounts.get(from), b = accounts.get(to);
                if (a == null || b == null) throw new IllegalArgumentException("no such account");
                a.withdraw(amt);
                b.balance += amt;
            }

            void addInterest() {
                accounts.values().forEach(a -> a.balance += a.balance * a.rate());
            }

            void list() {
                accounts.values().forEach(a -> System.out.printf("%d %-6s %.2f%n", a.number, a.owner, a.balance));
            }
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            Bank bank = new Bank();
            while (in.hasNext()) {
                try {
                    switch (in.next()) {
                        case "open" -> System.out.println("opened " + bank.open(in.next(), in.nextDouble()).number);
                        case "transfer" -> {
                            bank.transfer(in.nextInt(), in.nextInt(), in.nextDouble());
                            System.out.println("transfer ok");
                        }
                        case "interest" -> bank.addInterest();
                        case "list" -> bank.list();
                        default -> System.out.println("unknown command");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("error: " + e.getMessage());
                }
            }
        }
    }

    // ---------- Student Management System ----------

    // [212] Student Records
    // input: add 1 Ravi 78
    // input: add 2 Sara 92
    // input: add 3 Omar 35
    // input: add 2 Dup 10
    // input: rank
    // input: find 3
    // input: remove 3
    // input: stats
    static class P212_StudentRecords {
        record Student(int roll, String name, int marks) {
            String grade() {
                return marks >= 90 ? "A" : marks >= 75 ? "B" : marks >= 40 ? "C" : "F";
            }
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            Map<Integer, Student> db = new TreeMap<>();
            while (in.hasNext()) {
                switch (in.next()) {
                    case "add" -> {
                        Student s = new Student(in.nextInt(), in.next(), in.nextInt());
                        System.out.println(db.putIfAbsent(s.roll(), s) == null
                                ? "added " + s.name() : "roll " + s.roll() + " exists");
                    }
                    case "rank" -> db.values().stream()
                            .sorted(Comparator.comparingInt(Student::marks).reversed())
                            .forEach(s -> System.out.println(s.name() + " " + s.marks() + " " + s.grade()));
                    case "find" -> {
                        Student s = db.get(in.nextInt());
                        System.out.println(s == null ? "not found" : s);
                    }
                    case "remove" -> System.out.println(db.remove(in.nextInt()) != null ? "removed" : "not found");
                    case "stats" -> System.out.println("count=" + db.size() + " average="
                            + db.values().stream().mapToInt(Student::marks).average().orElse(0));
                    default -> System.out.println("unknown command");
                }
            }
        }
    }

    // [213] Gradebook Saved to CSV
    static class P213_GradebookSavedToCSV {
        record Row(String name, int math, int code) {
            String csv() { return name + "," + math + "," + code; }

            static Row parse(String line) {
                String[] p = line.split(",");
                return new Row(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2]));
            }
        }

        public static void main(String[] args) throws IOException {
            Path file = Files.createTempFile("grades", ".csv");
            List<Row> rows = List.of(new Row("Ana", 88, 95), new Row("Bo", 70, 64), new Row("Cy", 91, 82));
            Files.write(file, rows.stream().map(Row::csv).collect(Collectors.toList()));
            List<Row> loaded = Files.readAllLines(file).stream().map(Row::parse).toList();
            loaded.forEach(r -> System.out.printf("%-4s total=%d%n", r.name(), r.math() + r.code()));
            System.out.println("topper in code: "
                    + loaded.stream().max((a, b) -> a.code() - b.code()).orElseThrow().name());
            Files.delete(file);
        }
    }

    // ---------- Library Management System ----------

    // [214] Library Issue and Return
    // input: add Dune
    // input: add Emma
    // input: issue Dune Kiran
    // input: issue Dune Lee
    // input: return Dune
    // input: issue Dune Lee
    // input: status
    static class P214_LibraryIssueAndReturn {
        static class Book {
            final String title;
            private String holder;

            Book(String title) { this.title = title; }

            boolean issue(String member) {
                if (holder != null) return false;
                holder = member;
                return true;
            }

            boolean giveBack() {
                if (holder == null) return false;
                holder = null;
                return true;
            }

            String status() { return title + ": " + (holder == null ? "available" : "with " + holder); }
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            Map<String, Book> shelf = new LinkedHashMap<>();
            while (in.hasNext()) {
                String cmd = in.next();
                if (cmd.equals("status")) {
                    shelf.values().forEach(b -> System.out.println(b.status()));
                    continue;
                }
                String title = in.next();
                if (cmd.equals("add")) {
                    shelf.put(title, new Book(title));
                    System.out.println("added " + title);
                    continue;
                }
                Book book = shelf.get(title);
                if (book == null) System.out.println("unknown book");
                else if (cmd.equals("issue")) {
                    String member = in.next();
                    System.out.println(book.issue(member) ? "issued to " + member : "not available");
                } else System.out.println(book.giveBack() ? "returned" : "was not issued");
            }
        }
    }

    // ---------- Employee Management System ----------

    // [215] Payroll Report
    static class P215_PayrollReport {
        static abstract class Employee {
            final String name, dept;

            Employee(String name, String dept) {
                this.name = name;
                this.dept = dept;
            }

            abstract double pay();
        }

        static class FullTime extends Employee {
            private final double monthly;

            FullTime(String n, String d, double monthly) {
                super(n, d);
                this.monthly = monthly;
            }

            double pay() { return monthly * 1.10; }
        }

        static class Contractor extends Employee {
            private final int hours;
            private final double rate;

            Contractor(String n, String d, int hours, double rate) {
                super(n, d);
                this.hours = hours;
                this.rate = rate;
            }

            double pay() { return hours * rate; }
        }

        public static void main(String[] args) {
            List<Employee> staff = List.of(
                    new FullTime("Nia", "Engineering", 8000),
                    new Contractor("Raj", "Design", 120, 40),
                    new FullTime("Tom", "Design", 6000),
                    new Contractor("Uma", "Engineering", 80, 75));
            staff.stream()
                    .sorted(Comparator.comparingDouble(Employee::pay).reversed())
                    .forEach(e -> System.out.printf("%-4s %-12s %.2f%n", e.name, e.dept, e.pay()));
            Map<String, Double> byDept = staff.stream().collect(Collectors.groupingBy(
                    e -> e.dept, TreeMap::new, Collectors.summingDouble(Employee::pay)));
            byDept.forEach((d, total) -> System.out.printf("%s total %.2f%n", d, total));
        }
    }

    // ---------- Inventory Management System ----------

    // [216] Stock Control
    // input: add pen 100 10
    // input: add pad 4 55
    // input: sell pen 30
    // input: sell pad 9
    // input: restock pad 20
    // input: low 10
    // input: value
    // input: report
    static class P216_StockControl {
        static class Product {
            int qty;
            final double price;

            Product(int qty, double price) {
                this.qty = qty;
                this.price = price;
            }
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            Map<String, Product> stock = new TreeMap<>();
            while (in.hasNext()) {
                String cmd = in.next();
                switch (cmd) {
                    case "add" -> stock.put(in.next(), new Product(in.nextInt(), in.nextDouble()));
                    case "sell", "restock" -> {
                        String name = in.next();
                        int n = in.nextInt();
                        Product p = stock.get(name);
                        if (p == null) System.out.println("no such item");
                        else if (cmd.equals("sell") && n > p.qty) System.out.println("only " + p.qty + " " + name);
                        else {
                            p.qty += cmd.equals("sell") ? -n : n;
                            System.out.println(name + " now " + p.qty);
                        }
                    }
                    case "low" -> {
                        int limit = in.nextInt();
                        stock.forEach((k, p) -> {
                            if (p.qty < limit) System.out.println("low stock: " + k);
                        });
                    }
                    case "value" -> System.out.println("value "
                            + stock.values().stream().mapToDouble(p -> p.qty * p.price).sum());
                    case "report" -> stock.forEach((k, p) -> System.out.println(k + " x" + p.qty + " @" + p.price));
                    default -> System.out.println("unknown command");
                }
            }
        }
    }

    // ---------- Hospital Management System ----------

    // [217] Emergency Triage Desk
    // input: admit Mina 3
    // input: admit Joel 1
    // input: admit Pia 2
    // input: admit Sam 1
    // input: treat
    // input: treat
    // input: waiting
    // input: treat
    // input: treat
    // input: treat
    static class P217_EmergencyTriageDesk {
        record Patient(int token, String name, int severity) {}

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            PriorityQueue<Patient> queue = new PriorityQueue<>(
                    Comparator.comparingInt(Patient::severity).thenComparingInt(Patient::token));
            int token = 0;
            while (in.hasNext()) {
                switch (in.next()) {
                    case "admit" -> {
                        Patient p = new Patient(++token, in.next(), in.nextInt());
                        queue.add(p);
                        System.out.println("token " + p.token() + " for " + p.name());
                    }
                    case "treat" -> {
                        Patient p = queue.poll();
                        System.out.println(p == null ? "no patients" : "treating " + p.name());
                    }
                    case "waiting" -> System.out.println("waiting: " + queue.size());
                    default -> System.out.println("unknown command");
                }
            }
        }
    }

    // [218] Appointment Scheduler
    static class P218_AppointmentScheduler {
        static final Map<String, TreeMap<LocalTime, String>> book = new TreeMap<>();

        static void reserve(String doctor, String time, String patient) {
            LocalTime t = LocalTime.parse(time);
            TreeMap<LocalTime, String> day = book.computeIfAbsent(doctor, d -> new TreeMap<>());
            LocalTime before = day.floorKey(t), after = day.ceilingKey(t);
            boolean clash = before != null && before.plusMinutes(30).isAfter(t)
                    || after != null && t.plusMinutes(30).isAfter(after);
            if (clash) System.out.println("clash: " + patient + " at " + time);
            else {
                day.put(t, patient);
                System.out.println("booked " + patient + " with " + doctor + " at " + time);
            }
        }

        public static void main(String[] args) {
            reserve("Dr.Rao", "10:00", "Ali");
            reserve("Dr.Rao", "10:15", "Bea");
            reserve("Dr.Rao", "10:30", "Cem");
            reserve("Dr.Kim", "10:00", "Dee");
            book.forEach((d, slots) -> System.out.println(d + " " + slots));
        }
    }

    // ---------- Chat Application ----------

    // [219] Multi User Chat Room
    static class P219_MultiUserChatRoom {
        static final List<PrintWriter> members = new CopyOnWriteArrayList<>();

        static BufferedReader reader(Socket s) throws IOException {
            return new BufferedReader(new InputStreamReader(s.getInputStream()));
        }

        static void handle(Socket s) {
            try (s) {
                BufferedReader in = reader(s);
                PrintWriter out = new PrintWriter(s.getOutputStream(), true);
                members.add(out);
                String name = in.readLine();
                out.println("welcome " + name);
                for (String msg; (msg = in.readLine()) != null; ) {
                    for (PrintWriter m : members) m.println(name + ": " + msg);
                }
                members.remove(out);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        public static void main(String[] args) throws IOException {
            try (ServerSocket server = new ServerSocket(0, 5, InetAddress.getLoopbackAddress())) {
                Thread acceptor = new Thread(() -> {
                    try {
                        while (true) {
                            Socket s = server.accept();
                            new Thread(() -> handle(s)).start();
                        }
                    } catch (IOException closed) {
                        System.out.println("server closed");
                    }
                });
                acceptor.start();
                try (Socket a = new Socket(server.getInetAddress(), server.getLocalPort());
                     Socket b = new Socket(server.getInetAddress(), server.getLocalPort())) {
                    PrintWriter outA = new PrintWriter(a.getOutputStream(), true);
                    PrintWriter outB = new PrintWriter(b.getOutputStream(), true);
                    BufferedReader inA = reader(a), inB = reader(b);
                    outA.println("alice");
                    System.out.println(inA.readLine());
                    outB.println("bob");
                    System.out.println(inB.readLine());
                    outA.println("hi bob");
                    System.out.println("bob sees -> " + inB.readLine());
                    System.out.println("alice sees -> " + inA.readLine());
                    outB.println("hello alice");
                    System.out.println("alice sees -> " + inA.readLine());
                }
            }
        }
    }

    // ---------- File Management System ----------

    // [220] Console File Manager
    // input: mkdir docs
    // input: write docs/a.txt hello world
    // input: write docs/b.txt java files
    // input: copy docs/a.txt docs/c.txt
    // input: delete docs/b.txt
    // input: cat docs/c.txt
    // input: tree
    static class P220_ConsoleFileManager {
        static Path root;

        static Path safe(String name) {
            Path p = root.resolve(name).normalize();
            if (!p.startsWith(root)) throw new IllegalArgumentException("outside sandbox");
            return p;
        }

        public static void main(String[] args) throws IOException {
            root = Files.createTempDirectory("fm");
            Scanner in = new Scanner(System.in);
            while (in.hasNext()) {
                try {
                    switch (in.next()) {
                        case "mkdir" -> Files.createDirectories(safe(in.next()));
                        case "write" -> Files.writeString(safe(in.next()), in.nextLine().strip());
                        case "copy" -> Files.copy(safe(in.next()), safe(in.next()));
                        case "delete" -> Files.delete(safe(in.next()));
                        case "cat" -> System.out.println(Files.readString(safe(in.next())));
                        case "tree" -> {
                            try (Stream<Path> walk = Files.walk(root)) {
                                walk.filter(p -> !p.equals(root)).sorted().forEach(p -> System.out.println(
                                        "  ".repeat(root.relativize(p).getNameCount() - 1) + p.getFileName()));
                            }
                        }
                        default -> System.out.println("unknown command");
                    }
                } catch (IOException | IllegalArgumentException e) {
                    System.out.println("error: " + e.getClass().getSimpleName());
                }
            }
            try (Stream<Path> walk = Files.walk(root)) {
                walk.sorted(Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
            }
        }
    }

    // ---------- Console-Based AI Assistant ----------

    // [221] Rule Based Assistant
    // input: hello
    // input: my name is Dev
    // input: calculate 12 * 9
    // input: tell me about loops
    // input: what is my name
    // input: bye
    static class P221_RuleBasedAssistant {
        static final Map<Pattern, Function<Matcher, String>> rules = new LinkedHashMap<>();
        static String name = "friend";

        static void rule(String regex, Function<Matcher, String> reply) {
            rules.put(Pattern.compile(regex, Pattern.CASE_INSENSITIVE), reply);
        }

        static String answer(String text) {
            for (var e : rules.entrySet()) {
                Matcher m = e.getKey().matcher(text);
                if (m.find()) return e.getValue().apply(m);
            }
            return "Try: calculate 2 + 2, loops, arrays, or bye.";
        }

        public static void main(String[] args) {
            rule("my name is (\\w+)", m -> "Nice to meet you, " + (name = m.group(1)));
            rule("what is my name", m -> "You are " + name);
            rule("calculate (-?\\d+) *([+*/-]) *(-?\\d+)", m -> {
                long a = Long.parseLong(m.group(1)), b = Long.parseLong(m.group(3));
                return switch (m.group(2)) {
                    case "+" -> "= " + (a + b);
                    case "-" -> "= " + (a - b);
                    case "*" -> "= " + (a * b);
                    default -> b == 0 ? "cannot divide by zero" : "= " + (double) a / b;
                };
            });
            rule("\\bloops?\\b", m -> "for (int i = 0; i < 3; i++) System.out.println(i);");
            rule("\\barrays?\\b", m -> "int[] a = {1, 2, 3}; System.out.println(a.length);");
            rule("\\b(hi|hello)\\b", m -> "Hello, " + name + "!");

            Scanner in = new Scanner(System.in);
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                System.out.println("you> " + line);
                if (line.equalsIgnoreCase("bye")) {
                    System.out.println("bot> Goodbye, " + name);
                    break;
                }
                System.out.println("bot> " + answer(line));
            }
        }
    }

    // [222] Naive Bayes Intent Classifier
    // input: please book a table for two
    // input: will it rain today
    // input: play some jazz music
    static class P222_NaiveBayesIntentClassifier {
        static final Map<String, Map<String, Integer>> counts = new LinkedHashMap<>();
        static final Map<String, Integer> totals = new HashMap<>();

        static void train(String intent, String... samples) {
            for (String s : samples) {
                for (String w : s.split(" ")) {
                    counts.computeIfAbsent(intent, k -> new HashMap<>()).merge(w, 1, Integer::sum);
                    totals.merge(intent, 1, Integer::sum);
                }
            }
        }

        static String classify(String text) {
            String best = null;
            double bestScore = Double.NEGATIVE_INFINITY;
            for (String intent : counts.keySet()) {
                double score = 0;
                for (String w : text.toLowerCase().split("\\s+")) {
                    score += Math.log((counts.get(intent).getOrDefault(w, 0) + 1.0) / (totals.get(intent) + 50));
                }
                if (score > bestScore) {
                    bestScore = score;
                    best = intent;
                }
            }
            return best;
        }

        public static void main(String[] args) {
            train("BOOKING", "book a table", "reserve a seat for dinner", "book two tickets");
            train("WEATHER", "is it going to rain", "weather today", "how hot is it today");
            train("MUSIC", "play a song", "play jazz music", "turn on the radio");
            Scanner in = new Scanner(System.in);
            while (in.hasNextLine()) {
                String line = in.nextLine();
                System.out.println(line + " -> " + classify(line));
            }
        }
    }

    // ---------- JDBC Database Application ----------

    // [223] Task Manager CRUD
    // input: add Learn-JDBC
    // input: add Build-app
    // input: done 1
    // input: list
    // input: delete 2
    // input: list
    static class P223_TaskManagerCRUD {
        static int update(Connection con, String sql, Object value) throws SQLException {
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setObject(1, value);
                return ps.executeUpdate();
            }
        }

        static void list(Connection con) throws SQLException {
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT id, title, done FROM tasks ORDER BY id")) {
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " [" + (rs.getBoolean(3) ? "x" : " ") + "] " + rs.getString(2));
                }
            }
        }

        public static void main(String[] args) {
            String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/javalib");
            String user = System.getenv().getOrDefault("DB_USER", "java");
            String pass = System.getenv().getOrDefault("DB_PASS", "java123");
            Scanner in = new Scanner(System.in);
            try (Connection con = DriverManager.getConnection(url, user, pass)) {
                try (Statement st = con.createStatement()) {
                    st.execute("DROP TABLE IF EXISTS tasks");
                    st.execute("CREATE TABLE tasks (id INT AUTO_INCREMENT PRIMARY KEY, "
                            + "title VARCHAR(80), done BOOLEAN DEFAULT FALSE)");
                }
                while (in.hasNext()) {
                    switch (in.next()) {
                        case "add" -> update(con, "INSERT INTO tasks (title) VALUES (?)", in.next());
                        case "done" -> update(con, "UPDATE tasks SET done = TRUE WHERE id = ?", in.nextInt());
                        case "delete" -> update(con, "DELETE FROM tasks WHERE id = ?", in.nextInt());
                        case "list" -> {
                            System.out.println("-- tasks --");
                            list(con);
                        }
                        default -> System.out.println("unknown command");
                    }
                }
            } catch (SQLException e) {
                System.out.println("Database unavailable: " + e.getMessage());
            }
        }
    }

    static final Program[] PROGRAMS = {
        new Program(1, "Hello World", "Hello World", P001_HelloWorld::main),
        new Program(2, "Hello World", "Print Formats", P002_PrintFormats::main),
        new Program(3, "Hello World", "ASCII Banner", P003_ASCIIBanner::main),
        new Program(4, "Variables and Data Types", "Primitive Types", P004_PrimitiveTypes::main),
        new Program(5, "Variables and Data Types", "Type Ranges", P005_TypeRanges::main),
        new Program(6, "Variables and Data Types", "Swap Two Variables", P006_SwapTwoVariables::main),
        new Program(7, "Operators", "Arithmetic and Relational", P007_ArithmeticAndRelational::main),
        new Program(8, "Operators", "Bitwise and Shift", P008_BitwiseAndShift::main),
        new Program(9, "Operators", "Ternary and Short Circuit", P009_TernaryAndShortCircuit::main),
        new Program(10, "User Input (Scanner)", "Greet the User", P010_GreetTheUser::main),
        new Program(11, "User Input (Scanner)", "Sum Until End of Input", P011_SumUntilEndOfInput::main),
        new Program(12, "User Input (Scanner)", "Fast Input Reader", P012_FastInputReader::main),
        new Program(13, "Type Casting", "Widening and Narrowing", P013_WideningAndNarrowing::main),
        new Program(14, "Type Casting", "Parse Strings to Numbers", P014_ParseStringsToNumbers::main),
        new Program(15, "If-Else", "Grade Calculator", P015_GradeCalculator::main),
        new Program(16, "If-Else", "Leap Year Checker", P016_LeapYearChecker::main),
        new Program(17, "If-Else", "Largest of Three", P017_LargestOfThree::main),
        new Program(18, "Switch", "Day of Week", P018_DayOfWeek::main),
        new Program(19, "Switch", "Pattern Matching Switch", P019_PatternMatchingSwitch::main),
        new Program(20, "Switch", "Menu with Fall Through", P020_MenuWithFallThrough::main),
        new Program(21, "Loops", "For Loop Table", P021_ForLoopTable::main),
        new Program(22, "Loops", "While Loop Digit Sum", P022_WhileLoopDigitSum::main),
        new Program(23, "Loops", "Do While Menu", P023_DoWhileMenu::main),
        new Program(24, "Loops", "Labelled Break and Continue", P024_LabelledBreakAndContinue::main),
        new Program(25, "Loops", "Prime Numbers up to N", P025_PrimeNumbersUpToN::main),
        new Program(26, "Pattern Programming", "Star Pyramid", P026_StarPyramid::main),
        new Program(27, "Pattern Programming", "Diamond", P027_Diamond::main),
        new Program(28, "Pattern Programming", "Pascal Triangle", P028_PascalTriangle::main),
        new Program(29, "Pattern Programming", "Floyd and Number Pyramid", P029_FloydAndNumberPyramid::main),
        new Program(30, "Pattern Programming", "Hollow Butterfly", P030_HollowButterfly::main),
        new Program(31, "Methods", "Method Overloading", P031_MethodOverloading::main),
        new Program(32, "Methods", "Varargs", P032_Varargs::main),
        new Program(33, "Methods", "Pass by Value", P033_PassByValue::main),
        new Program(34, "Arrays", "Array Statistics", P034_ArrayStatistics::main),
        new Program(35, "Arrays", "Reverse and Rotate", P035_ReverseAndRotate::main),
        new Program(36, "Arrays", "Arrays Utility Class", P036_ArraysUtilityClass::main),
        new Program(37, "2D Arrays", "Matrix Multiplication", P037_MatrixMultiplication::main),
        new Program(38, "2D Arrays", "Spiral Traversal", P038_SpiralTraversal::main),
        new Program(39, "2D Arrays", "Transpose and Jagged Array", P039_TransposeAndJaggedArray::main),
        new Program(40, "Strings", "String Methods", P040_StringMethods::main),
        new Program(41, "Strings", "Palindrome Checker", P041_PalindromeChecker::main),
        new Program(42, "Strings", "Anagram and Frequency", P042_AnagramAndFrequency::main),
        new Program(43, "Strings", "String Pool and Equality", P043_StringPoolAndEquality::main),
        new Program(44, "StringBuilder", "StringBuilder Operations", P044_StringBuilderOperations::main),
        new Program(45, "StringBuilder", "Run Length Encoding", P045_RunLengthEncoding::main),
        new Program(46, "Recursion", "Factorial", P046_Factorial::main),
        new Program(47, "Recursion", "Fibonacci", P047_Fibonacci::main),
        new Program(48, "Recursion", "Tower of Hanoi", P048_TowerOfHanoi::main),
        new Program(49, "Recursion", "Power Set", P049_PowerSet::main),
        new Program(50, "Classes and Objects", "Student Objects", P050_StudentObjects::main),
        new Program(51, "Classes and Objects", "equals hashCode toString", P051_EqualsHashCodeToString::main),
        new Program(52, "Constructors", "Constructor Chaining", P052_ConstructorChaining::main),
        new Program(53, "Constructors", "Copy Constructor", P053_CopyConstructor::main),
        new Program(54, "Static and Final", "Static Counter", P054_StaticCounter::main),
        new Program(55, "Static and Final", "Final Fields and Constants", P055_FinalFieldsAndConstants::main),
        new Program(56, "Encapsulation", "Bank Account Guard", P056_BankAccountGuard::main),
        new Program(57, "Encapsulation", "Immutable Class", P057_ImmutableClass::main),
        new Program(58, "Inheritance", "Multilevel Inheritance", P058_MultilevelInheritance::main),
        new Program(59, "Inheritance", "super Keyword", P059_SuperKeyword::main),
        new Program(60, "Polymorphism", "Runtime Dispatch", P060_RuntimeDispatch::main),
        new Program(61, "Polymorphism", "Overload vs Override", P061_OverloadVsOverride::main),
        new Program(62, "Abstraction", "Payment Gateway", P062_PaymentGateway::main),
        new Program(63, "Abstraction", "Abstract Game Loop", P063_AbstractGameLoop::main),
        new Program(64, "Interfaces", "Multiple Interfaces", P064_MultipleInterfaces::main),
        new Program(65, "Interfaces", "Default Method Conflict", P065_DefaultMethodConflict::main),
        new Program(66, "Interfaces", "Comparable and Comparator", P066_ComparableAndComparator::main),
        new Program(67, "Packages", "Using Standard Packages", P067_UsingStandardPackages::main),
        new Program(68, "Packages", "Build a Package at Runtime", P068_BuildAPackageAtRuntime::main),
        new Program(69, "Exception Handling", "try catch finally", P069_TryCatchFinally::main),
        new Program(70, "Exception Handling", "Multi Catch and Stack Trace", P070_MultiCatchAndStackTrace::main),
        new Program(71, "Exception Handling", "try with resources", P071_TryWithResources::main),
        new Program(72, "Custom Exceptions", "Insufficient Funds Exception", P072_InsufficientFundsException::main),
        new Program(73, "Custom Exceptions", "Exception Chaining", P073_ExceptionChaining::main),
        new Program(74, "Collections Framework", "Collections Utility", P074_CollectionsUtility::main),
        new Program(75, "Collections Framework", "TreeMap and TreeSet", P075_TreeMapAndTreeSet::main),
        new Program(76, "Collections Framework", "PriorityQueue Scheduling", P076_PriorityQueueScheduling::main),
        new Program(77, "ArrayList", "ArrayList CRUD", P077_ArrayListCRUD::main),
        new Program(78, "ArrayList", "Iterator and removeIf", P078_IteratorAndRemoveIf::main),
        new Program(79, "LinkedList", "LinkedList as Deque", P079_LinkedListAsDeque::main),
        new Program(80, "LinkedList", "ListIterator Editing", P080_ListIteratorEditing::main),
        new Program(81, "HashMap", "Word Frequency", P081_WordFrequency::main),
        new Program(82, "HashMap", "HashMap Operations", P082_HashMapOperations::main),
        new Program(83, "HashMap", "LRU Cache with LinkedHashMap", P083_LRUCacheWithLinkedHashMap::main),
        new Program(84, "HashSet", "Set Algebra", P084_SetAlgebra::main),
        new Program(85, "HashSet", "First Duplicate", P085_FirstDuplicate::main),
        new Program(86, "Stack", "Balanced Brackets", P086_BalancedBrackets::main),
        new Program(87, "Stack", "Stack Push Pop", P087_StackPushPop::main),
        new Program(88, "Queue", "Ticket Queue", P088_TicketQueue::main),
        new Program(89, "Queue", "Round Robin Scheduler", P089_RoundRobinScheduler::main),
        new Program(90, "Generics", "Generic Pair and Method", P090_GenericPairAndMethod::main),
        new Program(91, "Generics", "Wildcards", P091_Wildcards::main),
        new Program(92, "Generics", "Generic Stack Class", P092_GenericStackClass::main),
        new Program(93, "File Handling", "Write Read Append", P093_WriteReadAppend::main),
        new Program(94, "File Handling", "Buffered Reader and Writer", P094_BufferedReaderAndWriter::main),
        new Program(95, "File Handling", "Binary Data Streams", P095_BinaryDataStreams::main),
        new Program(96, "Serialization", "Save and Load Object", P096_SaveAndLoadObject::main),
        new Program(97, "Serialization", "Serialize a List to File", P097_SerializeAListToFile::main),
        new Program(98, "Lambda Expressions", "Lambda Basics", P098_LambdaBasics::main),
        new Program(99, "Lambda Expressions", "Method References", P099_MethodReferences::main),
        new Program(100, "Functional Interfaces", "Built In Functional Interfaces", P100_BuiltInFunctionalInterfaces::main),
        new Program(101, "Functional Interfaces", "Custom Functional Interface", P101_CustomFunctionalInterface::main),
        new Program(102, "Stream API", "Filter Map Reduce", P102_FilterMapReduce::main),
        new Program(103, "Stream API", "Grouping and Partitioning", P103_GroupingAndPartitioning::main),
        new Program(104, "Stream API", "Infinite Streams and flatMap", P104_InfiniteStreamsAndFlatMap::main),
        new Program(105, "Multithreading", "Start and Join Threads", P105_StartAndJoinThreads::main),
        new Program(106, "Multithreading", "Virtual Threads", P106_VirtualThreads::main),
        new Program(107, "Multithreading", "Daemon and Interrupt", P107_DaemonAndInterrupt::main),
        new Program(108, "Synchronization", "Synchronized Counter", P108_SynchronizedCounter::main),
        new Program(109, "Synchronization", "Producer Consumer wait notify", P109_ProducerConsumerWaitNotify::main),
        new Program(110, "Synchronization", "ReentrantLock Bank Transfer", P110_ReentrantLockBankTransfer::main),
        new Program(111, "Advanced OOP", "Sealed Hierarchy Evaluator", P111_SealedHierarchyEvaluator::main),
        new Program(112, "Advanced OOP", "Composition with Delegation", P112_CompositionWithDelegation::main),
        new Program(113, "Inner Classes", "Member and Static Nested", P113_MemberAndStaticNested::main),
        new Program(114, "Inner Classes", "Local Class Iterator", P114_LocalClassIterator::main),
        new Program(115, "Anonymous Classes", "Anonymous Comparator", P115_AnonymousComparator::main),
        new Program(116, "Anonymous Classes", "Anonymous Abstract Class", P116_AnonymousAbstractClass::main),
        new Program(117, "Enums", "Enum with Fields", P117_EnumWithFields::main),
        new Program(118, "Enums", "Enum State Machine", P118_EnumStateMachine::main),
        new Program(119, "Annotations", "Custom Annotation Reader", P119_CustomAnnotationReader::main),
        new Program(120, "Annotations", "Mini Test Runner", P120_MiniTestRunner::main),
        new Program(121, "Reflection API", "Inspect a Class", P121_InspectAClass::main),
        new Program(122, "Reflection API", "Private Access and Dynamic Proxy", P122_PrivateAccessAndDynamicProxy::main),
        new Program(123, "JDBC", "Create Table and Insert", P123_CreateTableAndInsert::main),
        new Program(124, "JDBC", "Transaction with Rollback", P124_TransactionWithRollback::main),
        new Program(125, "MySQL Connectivity", "Connection and Metadata", P125_ConnectionAndMetadata::main),
        new Program(126, "MySQL Connectivity", "Search with Prepared Query", P126_SearchWithPreparedQuery::main),
        new Program(127, "Networking", "URL and Address Parsing", P127_URLAndAddressParsing::main),
        new Program(128, "Networking", "Local HTTP Server and Client", P128_LocalHTTPServerAndClient::main),
        new Program(129, "Networking", "UDP Datagram", P129_UDPDatagram::main),
        new Program(130, "Socket Programming", "Echo Server and Client", P130_EchoServerAndClient::main),
        new Program(131, "Socket Programming", "Multi Client Math Server", P131_MultiClientMathServer::main),
        new Program(132, "Executor Framework", "Fixed Thread Pool", P132_FixedThreadPool::main),
        new Program(133, "Executor Framework", "Scheduled Executor", P133_ScheduledExecutor::main),
        new Program(134, "CompletableFuture", "Chain Async Tasks", P134_ChainAsyncTasks::main),
        new Program(135, "CompletableFuture", "Error Handling and allOf", P135_ErrorHandlingAndAllOf::main),
        new Program(136, "Java Memory Management", "Heap Usage Monitor", P136_HeapUsageMonitor::main),
        new Program(137, "Java Memory Management", "Weak Reference and GC", P137_WeakReferenceAndGC::main),
        new Program(138, "Java Memory Management", "Stack Depth Probe", P138_StackDepthProbe::main),
        new Program(139, "JVM Programming Examples", "JVM Properties", P139_JVMProperties::main),
        new Program(140, "JVM Programming Examples", "Class Loaders and Shutdown Hook", P140_ClassLoadersAndShutdownHook::main),
        new Program(141, "JVM Programming Examples", "Compile Java from Java", P141_CompileJavaFromJava::main),
        new Program(142, "Design Patterns", "Singleton and Factory", P142_SingletonAndFactory::main),
        new Program(143, "Design Patterns", "Builder", P143_Builder::main),
        new Program(144, "Design Patterns", "Observer", P144_Observer::main),
        new Program(145, "Design Patterns", "Strategy and Decorator", P145_StrategyAndDecorator::main),
        new Program(146, "SOLID Practical Examples", "Single Responsibility Invoice", P146_SingleResponsibilityInvoice::main),
        new Program(147, "SOLID Practical Examples", "Open Closed and Liskov", P147_OpenClosedAndLiskov::main),
        new Program(148, "SOLID Practical Examples", "Interface Segregation and Dependency Inversion", P148_InterfaceSegregationAndDependencyInversion::main),
        new Program(149, "Searching Algorithms", "Linear Search", P149_LinearSearch::main),
        new Program(150, "Searching Algorithms", "Binary Search", P150_BinarySearch::main),
        new Program(151, "Searching Algorithms", "First and Last Occurrence", P151_FirstAndLastOccurrence::main),
        new Program(152, "Searching Algorithms", "Search Rotated Array", P152_SearchRotatedArray::main),
        new Program(153, "Sorting Algorithms", "Bubble Sort", P153_BubbleSort::main),
        new Program(154, "Sorting Algorithms", "Selection Sort", P154_SelectionSort::main),
        new Program(155, "Sorting Algorithms", "Insertion Sort", P155_InsertionSort::main),
        new Program(156, "Sorting Algorithms", "Merge Sort", P156_MergeSort::main),
        new Program(157, "Sorting Algorithms", "Quick Sort", P157_QuickSort::main),
        new Program(158, "Sorting Algorithms", "Counting and Radix Sort", P158_CountingAndRadixSort::main),
        new Program(159, "Linked Lists", "Singly Linked List", P159_SinglyLinkedList::main),
        new Program(160, "Linked Lists", "Reverse Linked List", P160_ReverseLinkedList::main),
        new Program(161, "Linked Lists", "Cycle Detection", P161_CycleDetection::main),
        new Program(162, "Linked Lists", "Doubly Linked List", P162_DoublyLinkedList::main),
        new Program(163, "Stack and Queue", "Array Stack", P163_ArrayStack::main),
        new Program(164, "Stack and Queue", "Circular Queue", P164_CircularQueue::main),
        new Program(165, "Stack and Queue", "Evaluate Postfix", P165_EvaluatePostfix::main),
        new Program(166, "Stack and Queue", "Next Greater Element", P166_NextGreaterElement::main),
        new Program(167, "Binary Trees", "Tree Traversals", P167_TreeTraversals::main),
        new Program(168, "Binary Trees", "Level Order and Height", P168_LevelOrderAndHeight::main),
        new Program(169, "Binary Trees", "Diameter and Mirror", P169_DiameterAndMirror::main),
        new Program(170, "Binary Search Trees", "BST Insert and Search", P170_BSTInsertAndSearch::main),
        new Program(171, "Binary Search Trees", "BST Delete", P171_BSTDelete::main),
        new Program(172, "Binary Search Trees", "Validate BST and LCA", P172_ValidateBSTAndLCA::main),
        new Program(173, "Heaps", "Min Heap from Scratch", P173_MinHeapFromScratch::main),
        new Program(174, "Heaps", "Heap Sort", P174_HeapSort::main),
        new Program(175, "Heaps", "Kth Largest Element", P175_KthLargestElement::main),
        new Program(176, "Hashing", "Two Sum", P176_TwoSum::main),
        new Program(177, "Hashing", "Hash Table with Chaining", P177_HashTableWithChaining::main),
        new Program(178, "Hashing", "Longest Consecutive Sequence", P178_LongestConsecutiveSequence::main),
        new Program(179, "Graphs", "Adjacency List and Matrix", P179_AdjacencyListAndMatrix::main),
        new Program(180, "Graphs", "Dijkstra Shortest Path", P180_DijkstraShortestPath::main),
        new Program(181, "Graphs", "Topological Sort", P181_TopologicalSort::main),
        new Program(182, "Graphs", "Union Find Kruskal MST", P182_UnionFindKruskalMST::main),
        new Program(183, "BFS and DFS", "Breadth First Search", P183_BreadthFirstSearch::main),
        new Program(184, "BFS and DFS", "Depth First Search", P184_DepthFirstSearch::main),
        new Program(185, "BFS and DFS", "Count Islands", P185_CountIslands::main),
        new Program(186, "Dynamic Programming", "Memoized Fibonacci", P186_MemoizedFibonacci::main),
        new Program(187, "Dynamic Programming", "0 1 Knapsack", P187_01Knapsack::main),
        new Program(188, "Dynamic Programming", "Longest Common Subsequence", P188_LongestCommonSubsequence::main),
        new Program(189, "Dynamic Programming", "Coin Change", P189_CoinChange::main),
        new Program(190, "Dynamic Programming", "Longest Increasing Subsequence", P190_LongestIncreasingSubsequence::main),
        new Program(191, "Greedy Algorithms", "Activity Selection", P191_ActivitySelection::main),
        new Program(192, "Greedy Algorithms", "Fractional Knapsack", P192_FractionalKnapsack::main),
        new Program(193, "Greedy Algorithms", "Huffman Coding", P193_HuffmanCoding::main),
        new Program(194, "Backtracking", "N Queens", P194_NQueens::main),
        new Program(195, "Backtracking", "Permutations", P195_Permutations::main),
        new Program(196, "Backtracking", "Sudoku Solver 4x4", P196_SudokuSolver4x4::main),
        new Program(197, "Sliding Window", "Max Sum Window", P197_MaxSumWindow::main),
        new Program(198, "Sliding Window", "Longest Unique Substring", P198_LongestUniqueSubstring::main),
        new Program(199, "Sliding Window", "Sliding Window Maximum", P199_SlidingWindowMaximum::main),
        new Program(200, "Two Pointers", "Pair with Target Sum", P200_PairWithTargetSum::main),
        new Program(201, "Two Pointers", "Remove Duplicates In Place", P201_RemoveDuplicatesInPlace::main),
        new Program(202, "Two Pointers", "Trapping Rain Water", P202_TrappingRainWater::main),
        new Program(203, "Tries", "Trie Insert and Search", P203_TrieInsertAndSearch::main),
        new Program(204, "Tries", "Autocomplete", P204_Autocomplete::main),
        new Program(205, "Advanced Problem Solving", "Maximum Subarray Kadane", P205_MaximumSubarrayKadane::main),
        new Program(206, "Advanced Problem Solving", "Merge Intervals", P206_MergeIntervals::main),
        new Program(207, "Advanced Problem Solving", "Sieve and Modular Power", P207_SieveAndModularPower::main),
        new Program(208, "Calculator", "Expression Calculator", P208_ExpressionCalculator::main),
        new Program(209, "Calculator", "Menu Calculator", P209_MenuCalculator::main),
        new Program(210, "ATM Simulation", "ATM Machine", P210_ATMMachine::main),
        new Program(211, "Banking Management System", "Bank with Accounts and Interest", P211_BankWithAccountsAndInterest::main),
        new Program(212, "Student Management System", "Student Records", P212_StudentRecords::main),
        new Program(213, "Student Management System", "Gradebook Saved to CSV", P213_GradebookSavedToCSV::main),
        new Program(214, "Library Management System", "Library Issue and Return", P214_LibraryIssueAndReturn::main),
        new Program(215, "Employee Management System", "Payroll Report", P215_PayrollReport::main),
        new Program(216, "Inventory Management System", "Stock Control", P216_StockControl::main),
        new Program(217, "Hospital Management System", "Emergency Triage Desk", P217_EmergencyTriageDesk::main),
        new Program(218, "Hospital Management System", "Appointment Scheduler", P218_AppointmentScheduler::main),
        new Program(219, "Chat Application", "Multi User Chat Room", P219_MultiUserChatRoom::main),
        new Program(220, "File Management System", "Console File Manager", P220_ConsoleFileManager::main),
        new Program(221, "Console-Based AI Assistant", "Rule Based Assistant", P221_RuleBasedAssistant::main),
        new Program(222, "Console-Based AI Assistant", "Naive Bayes Intent Classifier", P222_NaiveBayesIntentClassifier::main),
        new Program(223, "JDBC Database Application", "Task Manager CRUD", P223_TaskManagerCRUD::main),
    };

    static void list(String filter) {
        for (Program p : PROGRAMS) {
            if ((p.topic() + " " + p.name()).toLowerCase().contains(filter.toLowerCase())) {
                System.out.printf("%3d  %-28s %s%n", p.id(), p.topic(), p.name());
            }
        }
    }

    // reads one line without buffering, so the chosen program receives the rest of the input
    static String readLine() throws java.io.IOException {
        StringBuilder line = new StringBuilder();
        for (int c; (c = System.in.read()) != -1 && c != '\n'; ) line.append((char) c);
        return line.toString().trim();
    }

    public static void main(String[] args) throws Exception {
        String choice = args.length > 0 ? args[0] : "";
        while (!choice.matches("\\d+")) {
            list(choice.equals("list") ? "" : choice);
            if (choice.equals("list")) return;
            System.out.print("Program number, search word, or q: ");
            choice = readLine();
            if (choice.equals("q") || choice.isEmpty()) return;
        }
        int id = Integer.parseInt(choice);
        if (id < 1 || id > PROGRAMS.length) {
            System.out.println("Choose 1.." + PROGRAMS.length);
            return;
        }
        System.out.println("--- " + PROGRAMS[id - 1].name() + " ---");
        PROGRAMS[id - 1].code().run(new String[0]);
    }
}
