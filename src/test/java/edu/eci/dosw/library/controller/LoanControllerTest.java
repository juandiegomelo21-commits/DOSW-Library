package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.exception.BookNotAvailableException;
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
import java.util.Map;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LoanControllerTest {

    @Mock
    private LoanService loanService;

    @InjectMocks
    private LoanController loanController;

    private Loan loan;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        Book book = new Book("B001", "Clean Code", "Martin", true);
        User user = new User("U001", "Juan");
        loan = new Loan("L001", book, user);
    }

    @Test
    void testGetAllLoans_success() {
        when(loanService.getAllLoans()).thenReturn(List.of(loan));
        ResponseEntity<List<Loan>> response = loanController.getAllLoans();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        assertEquals("L001", response.getBody().get(0).getId());
    }

    @Test
    void testCreateLoan_success() {
        when(loanService.createLoan("B001", "U001")).thenReturn(loan);
        ResponseEntity<Loan> response = loanController.createLoan(
                Map.of("bookId", "B001", "userId", "U001"));
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("L001", response.getBody().getId());
    }

    @Test
    void testCreateLoan_bookNotAvailable() {
        when(loanService.createLoan("B001", "U001"))
                .thenThrow(new BookNotAvailableException("B001"));
        assertThrows(BookNotAvailableException.class,
                () -> loanController.createLoan(
                        Map.of("bookId", "B001", "userId", "U001")));
    }

    @Test
    void testReturnBook_success() {
        loan.setStatus(Loan.LoanStatus.RETURNED);
        when(loanService.returnBook("L001")).thenReturn(loan);
        ResponseEntity<Loan> response = loanController.returnBook("L001");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(Loan.LoanStatus.RETURNED, response.getBody().getStatus());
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
        ResponseEntity<List<Loan>> response = loanController.getLoansByUser("U001");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }
}