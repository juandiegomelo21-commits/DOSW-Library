package edu.eci.dosw.library.dto;

import lombok.Data;

@Data
public class BookResponseDTO {
    private String id;
    private String title;
    private String author;
    private boolean available;
    private int availableCopies;
}