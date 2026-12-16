# Student Management System

A Java desktop application developed as an academic project at VIZJA University in January 2026.

## Features
- Add, list and delete student records by ID
- Swing graphical user interface
- SQLite persistence using JDBC
- Prepared SQL statements and basic input validation
- Data access object (DAO) structure

## Requirements
- JDK 25
- Apache Maven

## Run
From the project directory:

```sh
mvn compile exec:java -Dexec.mainClass=com.example.sms.StudentApp
```

Alternatively, import the Maven project into IntelliJ IDEA and run `StudentApp.java`.
The application creates `students.db` and its table automatically. Use fictional student records for demonstrations.

## Limitations
The application does not currently support editing existing records. Database errors are logged to the console.

## Author
Emre Sumer — Computer Science, Artificial Intelligence specialization.
