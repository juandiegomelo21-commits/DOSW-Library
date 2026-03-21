package edu.eci.dosw.library.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequestDTO {

    @NotBlank(message = "El ID no puede estar vacío")
    private String id;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;
}