package edu.eci.dosw.library.controller.dto;

import edu.eci.dosw.library.core.model.Loan;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanDTO {
    private String id;
    private String bookId;
    private String userId;
    private Date loanDate;
    private Date returnDate;
    private Date actualReturnDate;
    private boolean status;

    public static LoanDTO modelToDTO(Loan loan) {
        if (loan == null) return null;
        LoanDTO dto = new LoanDTO();
        dto.setId(loan.getId());
        dto.setBookId(loan.getBook() != null ? loan.getBook().getId() : null);
        dto.setUserId(loan.getUser() != null ? loan.getUser().getId() : null);
        dto.setLoanDate(loan.getLoanDate());
        dto.setReturnDate(loan.getReturnDate());
        dto.setActualReturnDate(loan.getActualReturnDate());
        dto.setStatus(loan.isStatus());
        return dto;
    }
}
