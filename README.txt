Smart Student Management System
1. Run database.sql in MySQL Workbench.
2. Set your MySQL username and password in DBConnection.java.
3. Download MySQL Connector/J from https://dev.mysql.com/downloads/connector/j/ and place its JAR in the lib folder.
4. Open terminal in this folder (Windows):
   javac -cp ".;lib/mysql-connector-j.jar" *.java
   java -cp ".;lib/mysql-connector-j.jar" Main
On Linux/macOS replace the classpath semicolon with a colon.
Demo emails are fixed; repeated demo runs can cause duplicate-email errors. Counter is per program session.
