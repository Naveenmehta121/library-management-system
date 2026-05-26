# College Library Management System

A robust, terminal-based **Library Management System** built in Java, illustrating clean Object-Oriented Programming (OOP) design patterns, structured exception handling, and interactive command-line workflows.

---

## 🚀 Key Features

*   **Interactive Command-Line Interface (CLI):** Seamless menu-driven navigation with input validation and exception catching (protects against crash on invalid inputs).
*   **Comprehensive Inventory Management:** 
    *   Add and view books with automatic tabular formatting.
    *   Add and manage student profiles.
*   **Borrow & Return Operations:**
    *   Issue books to students with validation checks (availability, existence, and borrow limits).
    *   Return books with dynamic overdue fine calculation logic.
*   **Robust Search Capabilities:**
    *   Search for books by author using partial, case-insensitive queries.
    *   Locate student profiles and view their current borrowed books.
*   **Automated Sample Data:** Pre-populates the inventory with sample books and student profiles for immediate testing.

---

## 🛠️ Software Architecture & OOP Implementation

This project was built from the ground up to showcase core **Object-Oriented Programming (OOP)** principles:

```mermaid
classDiagram
    class Person {
        <<abstract>>
        -int id
        -String name
        +getId() int
        +getName() String
        +displayDetails()* void
    }
    class Student {
        -String department
        -ArrayList~Book~ borrowedBooks
        +borrowBook(Book book) void
        +returnBook(Book book) void
        +displayDetails() void
    }
    class Librarian {
        -String employeeId
        +getEmployeeId() String
        +displayDetails() void
    }
    class Book {
        -int bookId
        -String bookName
        -String authorName
        -boolean isAvailable
        +displayBookDetails() void
    }
    class LibraryOperations {
        <<interface>>
        +issueBook(int studentId, int bookId)* void
        +returnBook(int studentId, int bookId)* void
    }
    class Library {
        -ArrayList~Book~ books
        -ArrayList~Student~ students
        -Librarian librarian
        +addBook(Book book) void
        +addStudent(Student student) void
        +issueBook(int studentId, int bookId) void
        +returnBook(int studentId, int bookId, int daysBorrowed) void
    }

    Person <|-- Student : Inherits
    Person <|-- Librarian : Inherits
    LibraryOperations <|.. Library : Implements
    Library "1" *-- "many" Book : Manages
    Library "1" *-- "many" Student : Manages
    Library "1" *-- "1" Librarian : Has
```

### 1. Abstraction
*   **`LibraryOperations.java`**: Defines the contract for core transaction operations (`issueBook` and `returnBook`), separating the system's operational specification from its concrete implementation.
*   **`Person.java`**: An abstract base class that acts as a blueprint for library actors.

### 2. Encapsulation
*   All model classes (`Book`, `Person`, `Student`, `Librarian`) declare data fields as `private`.
*   Data access and modification are restricted to public getters and setters, ensuring state integrity (e.g., verifying that a newly issued book's availability state is correctly toggled).

### 3. Inheritance
*   `Student` and `Librarian` inherit from the abstract class `Person`, reusing common fields such as `id` and `name` and invoking the superclass constructor (`super(id, name)`).

### 4. Polymorphism
*   **Method Overriding:** The abstract method `displayDetails()` from `Person` is overridden in both `Student` and `Librarian` to display specialized profiles dynamically at runtime.
*   **Method Overloading:** The `Library` class features an overloaded `returnBook` method:
    *   `returnBook(int studentId, int bookId)` handles standard returns.
    *   `returnBook(int studentId, int bookId, int daysBorrowed)` adds custom overdue tracking and calculates late return fines.

### 5. Custom Exception Handling
Business rules are enforced through custom exceptions inside `CustomExceptions.java`:
*   `BookNotFoundException`: Thrown if a requested book ID does not exist.
*   `StudentNotFoundException`: Thrown if a student ID is not registered.
*   `BookAlreadyIssuedException`: Prevents double-booking of an already checked-out book.
*   `BorrowLimitExceededException`: Prevents students from borrowing more than the maximum limit of **3 books**.
*   `BookNotBorrowedException`: Prevents students from returning books they did not borrow.

---

## 📂 Project Directory Structure

```text
library-management-system/
│
├── bin/                       # Compiled bytecode (.class files)
├── src/                       # Source files (.java files)
│   └── library/               # Core codebase package
│       ├── Book.java          # Book entity model
│       ├── Person.java        # Abstract base class for actors
│       ├── Student.java       # Student entity (inherits Person)
│       ├── Librarian.java     # Librarian entity (inherits Person)
│       ├── LibraryOperations  # Transaction operations interface
│       ├── Library.java       # Controller class managing collections & logic
│       ├── CustomExceptions   # Nested class container for custom exceptions
│       └── Main.java          # CLI Driver and menu loop handler
│
└── README.md                  # Project documentation
```

---

## ⚙️ Setup and Run Instructions

### Prerequisites
*   Java Development Kit (JDK) 8 or higher installed.
*   Verify your JDK version via terminal:
    ```bash
    java -version
    ```

### Compilation
1.  Open your terminal/command prompt and navigate to the project directory root.
2.  Compile all files and output the compiled classes to the `bin/` directory:
    ```bash
    javac -d bin src/library/*.java
    ```

### Execution
Run the compiled application by specifying the classpath (`bin`) and the main package driver:
```bash
java -cp bin library.Main
```

---

## 🕹️ Menu Walkthrough

Upon starting the program, the console welcomes you with the Librarian's profile and displays the active operations menu:

```text
==========================================================
      WELCOME TO COLLEGE LIBRARY MANAGEMENT SYSTEM       
==========================================================
System initialized by:
==========================================================
Librarian Profile
ID           : 1
Name         : Mr. John Smith
Employee ID  : LIB-9901
==========================================================

===== Library Management System =====
1. Add Book
2. View Books
3. Add Student
4. Issue Book
5. Return Book
6. View Student Details
7. View Librarian Profile
8. Search Book by Author
9. Search Student by ID
10. Exit
=====================================
Enter your choice (1-10): 
```

### Business Rules Summary

| Policy / Limit | Value | Action |
| :--- | :--- | :--- |
| **Max Borrow Limit** | 3 Books | Throws `BorrowLimitExceededException` if exceeded |
| **Standard Borrow Duration** | 14 Days | Used to determine overdue status |
| **Overdue Fine Rate** | $2.00 / day | Charged for every day kept beyond the 14-day limit |
