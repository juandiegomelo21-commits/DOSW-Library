package edu.eci.dosw.library.core.exception;

public class BookNotAvailableException extends RuntimeException {
    public BookNotAvailableException(String bookId, String title) {
        super("El libro '" + title + "' (ID: " + bookId + ") no tiene copias disponibles");
    }
    public BookNotAvailableException(String message) {
        super(message);
    }
}
