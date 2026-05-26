package library;

import java.util.List;
import java.util.Scanner;
import library.CustomExceptions.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("      WELCOME TO COLLEGE LIBRARY MANAGEMENT SYSTEM       ");
        System.out.println("==========================================================");
        
        System.out.println("System initialized by:");
        library.getLibrarian().displayDetails();
        System.out.println();

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = readIntegerInput("Enter your choice (1-10): ");
            System.out.println();

            switch (choice) {
                case 1:
                    handleAddBook();
                    break;
                case 2:
                    library.displayAllBooks();
                    break;
                case 3:
                    handleAddStudent();
                    break;
                case 4:
                    handleIssueBook();
                    break;
                case 5:
                    handleReturnBook();
                    break;
                case 6:
                    handleViewStudentDetails();
                    break;
                case 7:
                    handleViewLibrarianProfile();
                    break;
                case 8:
                    handleSearchBookByAuthor();
                    break;
                case 9:
                    handleSearchStudentById();
                    break;
                case 10:
                    System.out.println("Thank you for using College Library Management System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please select a number between 1 and 10.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("===== Library Management System =====");
        System.out.println("1. Add Book");
        System.out.println("2. View Books");
        System.out.println("3. Add Student");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. View Student Details");
        System.out.println("7. View Librarian Profile");
        System.out.println("8. Search Book by Author");
        System.out.println("9. Search Student by ID");
        System.out.println("10. Exit");
        System.out.println("=====================================");
    }

    private static String readStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readIntegerInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid integer number.");
            }
        }
    }

    private static void handleAddBook() {
        System.out.println("--- Add a New Book ---");
        int bookId = readIntegerInput("Enter Book ID (Integer): ");
        String title = readStringInput("Enter Book Title: ");
        while (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            title = readStringInput("Enter Book Title: ");
        }
        String author = readStringInput("Enter Author Name: ");
        while (author.isEmpty()) {
            System.out.println("Author name cannot be empty.");
            author = readStringInput("Enter Author Name: ");
        }

        try {
            Book book = new Book(bookId, title, author);
            library.addBook(book);
            System.out.println("Success: Book '" + title + "' added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleAddStudent() {
        System.out.println("--- Add a New Student ---");
        int studentId = readIntegerInput("Enter Student ID (Integer): ");
        String name = readStringInput("Enter Student Name: ");
        while (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            name = readStringInput("Enter Student Name: ");
        }
        String department = readStringInput("Enter Department: ");
        while (department.isEmpty()) {
            System.out.println("Department cannot be empty.");
            department = readStringInput("Enter Department: ");
        }

        try {
            Student student = new Student(studentId, name, department);
            library.addStudent(student);
            System.out.println("Success: Student '" + name + "' added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleIssueBook() {
        System.out.println("--- Issue a Book ---");
        int studentId = readIntegerInput("Enter Student ID: ");
        int bookId = readIntegerInput("Enter Book ID: ");

        try {
            library.issueBook(studentId, bookId);
        } catch (BookNotFoundException | StudentNotFoundException | 
                 BookAlreadyIssuedException | BorrowLimitExceededException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    private static void handleReturnBook() {
        System.out.println("--- Return a Book ---");
        int studentId = readIntegerInput("Enter Student ID: ");
        int bookId = readIntegerInput("Enter Book ID: ");
        int daysBorrowed = readIntegerInput("Enter number of days borrowed: ");

        try {
            library.returnBook(studentId, bookId, daysBorrowed);
        } catch (BookNotFoundException | StudentNotFoundException | BookNotBorrowedException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    private static void handleViewStudentDetails() {
        System.out.println("--- View Student Details ---");
        int studentId = readIntegerInput("Enter Student ID: ");

        try {
            Student student = library.findStudentById(studentId);
            student.displayDetails();
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleViewLibrarianProfile() {
        library.getLibrarian().displayDetails();
    }

    private static void handleSearchBookByAuthor() {
        System.out.println("--- Search Book by Author ---");
        String author = readStringInput("Enter Author's Name (or part of it): ");
        if (author.isEmpty()) {
            System.out.println("Search query cannot be empty.");
            return;
        }

        List<Book> matches = library.searchBookByAuthor(author);
        if (matches.isEmpty()) {
            System.out.println("No books found by author: " + author);
        } else {
            System.out.println("\nMatching Books Found:");
            System.out.printf("| %-7s | %-25s | %-20s | %-12s |\n", "Book ID", "Title", "Author", "Status");
            System.out.println("------------------------------------------------------------------------");
            for (Book book : matches) {
                book.displayBookDetails();
            }
        }
    }

    private static void handleSearchStudentById() {
        System.out.println("--- Search Student by ID ---");
        int studentId = readIntegerInput("Enter Student ID: ");

        try {
            Student student = library.findStudentById(studentId);
            System.out.println("Student Record Found:");
            student.displayDetails();
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
