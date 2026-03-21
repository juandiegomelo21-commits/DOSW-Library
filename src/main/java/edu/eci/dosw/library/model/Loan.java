package edu.eci.dosw.library.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "Representa el préstamo de un libro a un usuario")
public class Loan {

    public enum LoanStatus {
        ACTIVE, RETURNED
    }

    @Schema(description = "Identificador único del préstamo")
    private String id;

    @Schema(description = "Libro prestado")
    private Book book;

    @Schema(description = "Usuario que realizó el préstamo")
    private User user;

    @Schema(description = "Fecha en que se realizó el préstamo")
    private LocalDate loanDate;

    @Schema(description = "Fecha en que se devolvió el libro")
    private LocalDate returnDate;

    @Schema(description = "Estado del préstamo: ACTIVE o RETURNED")
    private LoanStatus status;

    public Loan(String id, Book book, User user) {
        this.id = id;
        this.book = book;
        this.user = user;
        this.loanDate = LocalDate.now();
        this.status = LoanStatus.ACTIVE;
    }
}
