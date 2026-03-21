package edu.eci.dosw.library.exception;

public class BookNotAvailableException extends RuntimeException {
    public BookNotAvailableException(String bookId) {
        super("El libro con ID '" + bookId + "' no está disponible");
    }
}