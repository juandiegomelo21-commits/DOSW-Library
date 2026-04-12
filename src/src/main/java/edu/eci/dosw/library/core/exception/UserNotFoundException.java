package edu.eci.dosw.library.core.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String userId) {
        super("Usuario no encontrado con ID: " + userId);
    }
    public UserNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
