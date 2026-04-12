package edu.eci.dosw.library.core.util;

public class ValidationUtil {

    private ValidationUtil() {}

    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " no puede estar vacío");
        }
    }

    public static void validateNotNull(Object obj, String name) {
        if (obj == null) {
            throw new IllegalArgumentException(name + " no puede ser nulo");
        }
    }

    public static void validateCopies(int availableCopies, int totalCopies) {
        if (availableCopies < 0 || totalCopies < 0) {
            throw new IllegalArgumentException("Las copias no pueden ser negativas");
        }
        if (availableCopies > totalCopies) {
            throw new IllegalArgumentException("Las copias disponibles no pueden exceder el total");
        }
    }
}
