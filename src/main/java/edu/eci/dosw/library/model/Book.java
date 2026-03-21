package edu.eci.dosw.library.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Representa un libro disponible en la biblioteca")
public class Book {

    @Schema(description = "Identificador único del libro", example = "B001")
    private String id;

    @NotBlank(message = "El título no puede estar vacío")
    @Schema(description = "Título del libro", example = "Clean Code")
    private String title;

    @NotBlank(message = "El autor no puede estar vacío")
    @Schema(description = "Autor del libro", example = "Robert C. Martin")
    private String author;

    @Schema(description = "Indica si el libro tiene ejemplares disponibles")
    private boolean available = true;
}