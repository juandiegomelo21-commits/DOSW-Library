package edu.eci.dosw.library.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoanRequestDTO {

    @NotBlank(message = "El ID del libro no puede estar vacío")
    private String bookId;

    @NotBlank(message = "El ID del usuario no puede estar vacío")
    private String userId;
}
