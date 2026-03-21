package edu.eci.dosw.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class BookRequestDTO {

    @NotBlank(message = "El ID no puede estar vacío")
    private String id;

    @NotBlank(message = "El título no puede estar vacío")
    private String title;

    @NotBlank(message = "El autor no puede estar vacío")
    private String author;

    @Min(value = 1, message = "Las copias deben ser al menos 1")
    private int copies;
}