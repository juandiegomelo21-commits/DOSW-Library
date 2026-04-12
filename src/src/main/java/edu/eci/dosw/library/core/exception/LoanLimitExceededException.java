package edu.eci.dosw.library.core.exception;

public class LoanLimitExceededException extends RuntimeException {
    public LoanLimitExceededException(String userId, int limit) {
        super("El usuario con ID '" + userId + "' ha alcanzado el límite de " + limit + " préstamos activos");
    }
    public LoanLimitExceededException(String message) {
        super(message);
    }
}
