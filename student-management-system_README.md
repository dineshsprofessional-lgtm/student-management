# Java Student Management System

A console-based Student Management System built in Java demonstrating core **Methods, Collections Framework, Exception Handling, and File I/O** concepts.

## Features
- **CRUD Operations:** Add, edit, delete, and view student records.
- **Collection Framework Integration:**
  - `HashMap<Integer, Student>` for O(1) lookup, updates, and deletion by Student ID.
  - `HashSet<String>` for enforcing unique student email registration.
  - `ArrayList<Student>` with `Comparator` sorting for ordered display.
- **Method Overloading:** Overloaded `searchStudent()` methods supporting lookup by exact ID (`int`) or partial name (`String`).
- **Exception Handling:** Custom `StudentValidationException` (`throw` / `throws`) for duplicate checks and GPA bounds validation (`0.0 - 10.0`), alongside `try-catch` input handling.
- **Persistent Storage:** Automatic loading and saving to `students.csv` using `BufferedReader` and `BufferedWriter` with try-with-resources.

## Repository Structure
```text
student-management-system/
├── .gitignore
├── README.md
└── src/
    ├── StudentValidationException.java
    ├── Student.java
    ├── StudentManager.java
    └── StudentManagementApp.java
```

## How to Run

1. **Compile the source files:**
   ```bash
   javac -d out src/*.java
   ```

2. **Run the application:**
   ```bash
   java -cp out StudentManagementApp
   ```
