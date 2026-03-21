package edu.eci.dosw.library.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Representa un usuario registrado en el sistema")
public class User {

    @Schema(description = "Identificador único del usuario", example = "U001")
    private String id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Schema(description = "Nombre completo del usuario", example = "Juan Pérez")
    private String name;
}