Java Basic to Advanced Programming Library

  java LibraryServer.java        then open http://localhost:8080   (full run, tests, tracing)
  java Main.java                 terminal menu of every program
  java Main.java 46              run one program

JDK 21 or newer.

JDBC / MySQL programs:
  1. Put mysql-connector-j.jar in a folder named lib next to these files.
  2. CREATE DATABASE javalib;
     CREATE USER 'java'@'localhost' IDENTIFIED BY 'java123';
     GRANT ALL ON javalib.* TO 'java'@'localhost';
     (or set DB_URL, DB_USER, DB_PASS)
  3. From a terminal:  java -cp "lib/*" Main.java 123
  These programs drop and recreate the tables students, wallet, city and tasks.
