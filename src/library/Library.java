package library;

import java.util.ArrayList;
import java.util.List;
import library.CustomExceptions.*;

public class Library implements LibraryOperations {
    private ArrayList<Book> books;
    private ArrayList<Student> students;
    private Librarian librarian;

    private static final int STANDARD_BORROW_DAYS = 14;
    private static final double FINE_PER_DAY = 2.0;

    public Library() {
        this.books = new ArrayList<>();
        this.students = new ArrayList<>();
        this.librarian = new Librarian(1, "Mr. John Smith", "LIB-9901");
        prepopulateData();
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public Librarian getLibrarian() {
        return librarian;
    }

    public void setLibrarian(Librarian librarian) {
        this.librarian = librarian;
    }

    public void addBook(Book book) {
        for (Book b : books) {
            if (b.getBookId() == book.getBookId()) {
                throw new IllegalArgumentException("Failure: A book with ID " + book.getBookId() + " already exists.");
            }
        }
        books.add(book);
    }

    public void addStudent(Student student) {
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                throw new IllegalArgumentException("Failure: A student with ID " + student.getId() + " already exists.");
            }
        }
        students.add(student);
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The library has no books currently.");
            return;
        }
        System.out.println("\n========================================================================");
        System.out.println("                         LIBRARY BOOKS LIST                             ");
        System.out.println("========================================================================");
        System.out.printf("| %-7s | %-25s | %-20s | %-12s |\n", "Book ID", "Title", "Author", "Status");
        System.out.println("------------------------------------------------------------------------");
        for (Book book : books) {
            book.displayBookDetails();
        }
        System.out.println("========================================================================\n");
    }

    @Override
    public void issueBook(int studentId, int bookId) throws Exception {
        Student student = findStudentById(studentId);
        Book book = findBookById(bookId);

        if (!book.isAvailable()) {
            throw new BookAlreadyIssuedException(
                "Failure: Book '" + book.getBookName() + "' (ID: " + bookId + ") is already issued to another student."
            );
        }

        student.borrowBook(book);
        book.setAvailable(false);
        
        System.out.println("Success: Book '" + book.getBookName() + "' (ID: " + bookId + 
                           ") successfully issued to student '" + student.getName() + "' (ID: " + studentId + ").");
    }

    @Override
    public void returnBook(int studentId, int bookId) throws Exception {
        Student student = findStudentById(studentId);
        Book book = findBookById(bookId);

        student.returnBook(book);
        book.setAvailable(true);

        System.out.println("Success: Book '" + book.getBookName() + "' (ID: " + bookId + 
                           ") successfully returned by student '" + student.getName() + "' (ID: " + studentId + ").");
    }

    public void returnBook(int studentId, int bookId, int daysBorrowed) throws Exception {
        returnBook(studentId, bookId);
        
        if (daysBorrowed > STANDARD_BORROW_DAYS) {
            int overdueDays = daysBorrowed - STANDARD_BORROW_DAYS;
            double fine = overdueDays * FINE_PER_DAY;
            System.out.printf("Overdue Warning: Book was kept for %d days (Limit is %d days).\n", daysBorrowed, STANDARD_BORROW_DAYS);
            System.out.printf("Late Return Fine: $%.2f charged for %d overdue days.\n", fine, overdueDays);
        } else {
            System.out.println("Returned on time! No fine incurred.");
        }
    }

    public List<Book> searchBookByAuthor(String author) {
        List<Book> foundBooks = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthorName().toLowerCase().contains(author.toLowerCase())) {
                foundBooks.add(b);
            }
        }
        return foundBooks;
    }

    public Student findStudentById(int studentId) throws StudentNotFoundException {
        for (Student s : students) {
            if (s.getId() == studentId) {
                return s;
            }
        }
        throw new StudentNotFoundException("Failure: Student with ID " + studentId + " not found.");
    }

    private Book findBookById(int bookId) throws BookNotFoundException {
        for (Book b : books) {
            if (b.getBookId() == bookId) {
                return b;
            }
        }
        throw new BookNotFoundException("Failure: Book with ID " + bookId + " not found.");
    }

    private void prepopulateData() {
        books.add(new Book(101, "Introduction to Algorithms", "Thomas H. Cormen"));
        books.add(new Book(102, "Clean Code", "Robert C. Martin"));
        books.add(new Book(103, "Effective Java", "Joshua Bloch"));
        books.add(new Book(104, "Design Patterns", "Erich Gamma"));
        books.add(new Book(105, "The Pragmatic Programmer", "Andy Hunt"));

        students.add(new Student(1, "Alice Vance", "Computer Science"));
        students.add(new Student(2, "Bob Miller", "Electrical Engineering"));
        students.add(new Student(3, "Charlie Green", "Mechanical Engineering"));
    }
}
