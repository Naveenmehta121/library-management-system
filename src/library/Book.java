package library;

public class Book {
    private int bookId;
    private String bookName;
    private String authorName;
    private boolean isAvailable;

    public Book(int bookId, String bookName, String authorName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.isAvailable = true;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void displayBookDetails() {
        System.out.printf("| %-7d | %-25s | %-20s | %-12s |\n",
            bookId,
            bookName.length() > 25 ? bookName.substring(0, 22) + "..." : bookName,
            authorName.length() > 20 ? authorName.substring(0, 17) + "..." : authorName,
            isAvailable ? "Available" : "Issued"
        );
    }
}
