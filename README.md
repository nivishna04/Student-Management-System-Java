# Student Management System (Java)

A beginner-friendly console project for the Codomax Digital Solutions internship module:
**Methods, Collections & Exceptions**.

## Features
- Add, view, search, update and delete student records (CRUD).
- `ArrayList` stores student records.
- `HashMap` looks up students by ID.
- `HashSet` prevents duplicate IDs.
- Methods and method overloading organize the program.
- `try-catch` handles invalid number input and file errors.
- `BufferedReader` and `BufferedWriter` load/save records in `students.txt`.
- Records are loaded when the program starts and saved when you choose Save and Exit.

## Concepts demonstrated
1. Methods, parameters and return values.
2. Method overloading (`addStudent()` and `addStudent(int, String, int, String)`).
3. Class-level and local variable scope.
4. Java Collections Framework: `ArrayList`, `HashMap`, `HashSet`.
5. Exception handling: `try-catch`.
6. File input/output with try-with-resources.

## Requirements
- JDK 8 or later
- VS Code, IntelliJ IDEA, Eclipse, or a terminal

## Run from terminal
Open a terminal in this project folder and run:

```bash
javac -d out src/StudentManagementSystem.java
java -cp out StudentManagementSystem
```

On Windows PowerShell, the same commands work if `javac` and `java` are available on PATH.

## Menu
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Save and Exit

## Data file
The program creates `students.txt` in the folder from which it is run. Each line stores:
`id|name|age|course`

## Suggested GitHub repository description
A Java console-based Student Management System demonstrating methods, method overloading, Java collections, exception handling, and file handling.

## Before submitting
- Run the program and test all menu options.
- Add screenshots of the running application to a `screenshots` folder if desired.
- Push the complete project to a public GitHub repository.
- Add your GitHub repository URL to the internship submission form.
