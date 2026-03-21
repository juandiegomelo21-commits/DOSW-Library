package edu.eci.dosw.library.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class LoanResponseDTO {
    private String id;
    private String bookId;
    private String bookTitle;
    private String userId;
    private String userName;
    private LocalDate loanDate;
    private LocalDate returnDate;
    private String status;
}
