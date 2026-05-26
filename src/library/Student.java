package library;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private String department;
    private ArrayList<Book> borrowedBooks;

    public Student(int id, String name, String department) {
        super(id, name);
        this.department = department;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(Book book) throws CustomExceptions.BorrowLimitExceededException {
        if (borrowedBooks.size() >= 3) {
            throw new CustomExceptions.BorrowLimitExceededException(
                "Student '" + getName() + "' (ID: " + getId() + ") has reached the maximum borrowing limit of 3 books."
            );
        }
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) throws CustomExceptions.BookNotBorrowedException {
        if (!borrowedBooks.contains(book)) {
            throw new CustomExceptions.BookNotBorrowedException(
                "Book '" + book.getBookName() + "' (ID: " + book.getBookId() + ") was not borrowed by student '" + getName() + "'."
            );
        }
        borrowedBooks.remove(book);
    }

    @Override
    public void displayDetails() {
        System.out.println("----------------------------------------------");
        System.out.println("Student ID    : " + getId());
        System.out.println("Name          : " + getName());
        System.out.println("Department    : " + department);
        System.out.println("Books Borrowed: " + borrowedBooks.size() + "/3");
        if (borrowedBooks.isEmpty()) {
            System.out.println("  No books currently borrowed.");
        } else {
            System.out.println("  Borrowed Books List:");
            for (Book book : borrowedBooks) {
                System.out.println("  - [ID: " + book.getBookId() + "] " + book.getBookName() + " by " + book.getAuthorName());
            }
        }
        System.out.println("----------------------------------------------");
    }
}
