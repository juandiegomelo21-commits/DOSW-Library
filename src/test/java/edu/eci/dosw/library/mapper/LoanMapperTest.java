package edu.eci.dosw.library.mapper;

import edu.eci.dosw.library.dto.LoanResponseDTO;
import edu.eci.dosw.library.model.Book;
import edu.eci.dosw.library.model.Loan;
import edu.eci.dosw.library.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoanMapperTest {

    private LoanMapper loanMapper;

    @BeforeEach
    void setUp() {
        loanMapper = new LoanMapper();
    }

    @Test
    void testToDTO_success() {
        Book book = new Book("B001", "Clean Code", "Martin", true);
        User user = new User("U001", "Juan");
        Loan loan = new Loan("L001", book, user);

        LoanResponseDTO dto = loanMapper.toDTO(loan);
        assertEquals("L001", dto.getId());
        assertEquals("B001", dto.getBookId());
        assertEquals("Clean Code", dto.getBookTitle());
        assertEquals("U001", dto.getUserId());
        assertEquals("Juan", dto.getUserName());
        assertEquals("ACTIVE", dto.getStatus());
        assertNotNull(dto.getLoanDate());
        assertNull(dto.getReturnDate());
    }

    @Test
    void testToDTO_returned() {
        Book book = new Book("B001", "Clean Code", "Martin", true);
        User user = new User("U001", "Juan");
        Loan loan = new Loan("L001", book, user);
        loan.setStatus(Loan.LoanStatus.RETURNED);

        LoanResponseDTO dto = loanMapper.toDTO(loan);
        assertEquals("RETURNED", dto.getStatus());
    }
}
