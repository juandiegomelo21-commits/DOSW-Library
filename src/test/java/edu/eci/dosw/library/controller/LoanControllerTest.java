package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.dto.LoanRequestDTO;
import edu.eci.dosw.library.dto.LoanResponseDTO;
import edu.eci.dosw.library.exception.BookNotAvailableException;
import edu.eci.dosw.library.mapper.LoanMapper;
import edu.eci.dosw.library.model.Book;
import edu.eci.dosw.library.model.Loan;
import edu.eci.dosw.library.model.User;
import edu.eci.dosw.library.service.LoanService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class LoanControllerTest {

    @Mock private LoanService loanService;
    @Mock private LoanMapper loanMapper;
    @InjectMocks private LoanController loanController;

    private Loan loan;
    private LoanResponseDTO responseDTO;
    private LoanRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        Book book = new Book("B001", "Clean Code", "Martin", true);
        User user = new User("U001", "Juan");
        loan = new Loan("L001", book, user);

        responseDTO = new LoanResponseDTO();
        responseDTO.setId("L001");
        responseDTO.setBookId("B001");
        responseDTO.setUserId("U001");
        responseDTO.setStatus("ACTIVE");

        requestDTO = new LoanRequestDTO();
        requestDTO.setBookId("B001");
        requestDTO.setUserId("U001");
    }

    @Test
    void testGetAllLoans_success() {
        when(loanService.getAllLoans()).thenReturn(List.of(loan));
        when(loanMapper.toDTO(any())).thenReturn(responseDTO);
        ResponseEntity<List<LoanResponseDTO>> response = loanController.getAllLoans();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void testCreateLoan_success() {
        when(loanService.createLoan("B001", "U001")).thenReturn(loan);
        when(loanMapper.toDTO(any())).thenReturn(responseDTO);
        ResponseEntity<LoanResponseDTO> response = loanController.createLoan(requestDTO);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("L001", response.getBody().getId());
    }

    @Test
    void testCreateLoan_bookNotAvailable() {
        when(loanService.createLoan("B001", "U001"))
                .thenThrow(new BookNotAvailableException("B001"));
        assertThrows(BookNotAvailableException.class,
                () -> loanController.createLoan(requestDTO));
    }

    @Test
    void testReturnBook_success() {
        responseDTO.setStatus("RETURNED");
        when(loanService.returnBook("L001")).thenReturn(loan);
        when(loanMapper.toDTO(any())).thenReturn(responseDTO);
        ResponseEntity<LoanResponseDTO> response = loanController.returnBook("L001");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("RETURNED", response.getBody().getStatus());
    }

    @Test
    void testReturnBook_notFound() {
        when(loanService.returnBook("UNKNOWN"))
                .thenThrow(new NoSuchElementException("No encontrado"));
        assertThrows(NoSuchElementException.class,
                () -> loanController.returnBook("UNKNOWN"));
    }

    @Test
    void testGetLoansByUser_success() {
        when(loanService.getLoansByUser("U001")).thenReturn(List.of(loan));
        when(loanMapper.toDTO(any())).thenReturn(responseDTO);
        ResponseEntity<List<LoanResponseDTO>> response = loanController.getLoansByUser("U001");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }
}