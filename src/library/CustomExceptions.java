package library;

public class CustomExceptions {

    public static class BookNotFoundException extends Exception {
        public BookNotFoundException(String message) {
            super(message);
        }
    }

    public static class StudentNotFoundException extends Exception {
        public StudentNotFoundException(String message) {
            super(message);
        }
    }

    public static class BookAlreadyIssuedException extends Exception {
        public BookAlreadyIssuedException(String message) {
            super(message);
        }
    }

    public static class BorrowLimitExceededException extends Exception {
        public BorrowLimitExceededException(String message) {
            super(message);
        }
    }

    public static class BookNotBorrowedException extends Exception {
        public BookNotBorrowedException(String message) {
            super(message);
        }
    }
}
