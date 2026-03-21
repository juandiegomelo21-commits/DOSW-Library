package edu.eci.dosw.library.service;

import edu.eci.dosw.library.exception.BookNotAvailableException;
import edu.eci.dosw.library.model.Book;
import edu.eci.dosw.library.model.Loan;
import edu.eci.dosw.library.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class LoanServiceTest {

    private BookService bookService;
    private UserService userService;
    private LoanService loanService;

    @BeforeEach
    void setUp() {
        bookService = new BookService();
        userService = new UserService();
        loanService = new LoanService(bookService, userService);

        bookService.addBook(new Book("B001", "Clean Code", "Martin", true), 2);
        bookService.addBook(new Book("B002", "TDD", "Beck", true), 1);
        userService.registerUser(new User("U001", "Juan"));
        userService.registerUser(new User("U002", "Maria"));
    }

    @Test
    void testCreateLoan_success() {
        Loan loan = loanService.createLoan("B001", "U001");
        assertNotNull(loan);
        assertEquals(Loan.LoanStatus.ACTIVE, loan.getStatus());
        assertEquals("B001", loan.getBook().getId());
        assertEquals("U001", loan.getUser().getId());
    }

    @Test
    void testCreateLoan_decreasesCopies() {
        loanService.createLoan("B002", "U001");
        assertEquals(0, bookService.getAvailableCopies("B002"));
    }

    @Test
    void testCreateLoan_bookNotAvailable_throwsException() {
        loanService.createLoan("B002", "U001");
        assertThrows(BookNotAvailableException.class,
                () -> loanService.createLoan("B002", "U002"));
    }

    @Test
    void testCreateLoan_bookNotFound_throwsException() {
        assertThrows(NoSuchElementException.class,
                () -> loanService.createLoan("UNKNOWN", "U001"));
    }

    @Test
    void testCreateLoan_userNotFound_throwsException() {
        assertThrows(NoSuchElementException.class,
                () -> loanService.createLoan("B001", "UNKNOWN"));
    }

    @Test
    void testCreateLoan_emptyBookId_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> loanService.createLoan("", "U001"));
    }

    @Test
    void testCreateLoan_emptyUserId_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> loanService.createLoan("B001", ""));
    }

    @Test
    void testReturnBook_success() {
        Loan loan = loanService.createLoan("B001", "U001");
        Loan returned = loanService.returnBook(loan.getId());
        assertEquals(Loan.LoanStatus.RETURNED, returned.getStatus());
        assertNotNull(returned.getReturnDate());
    }

    @Test
    void testReturnBook_increasesCopies() {
        loanService.createLoan("B002", "U001");
        Loan loan = loanService.getAllLoans().get(0);
        loanService.returnBook(loan.getId());
        assertEquals(1, bookService.getAvailableCopies("B002"));
    }

    @Test
    void testReturnBook_alreadyReturned_throwsException() {
        Loan loan = loanService.createLoan("B001", "U001");
        loanService.returnBook(loan.getId());
        assertThrows(IllegalStateException.class,
                () -> loanService.returnBook(loan.getId()));
    }

    @Test
    void testReturnBook_notFound_throwsException() {
        assertThrows(NoSuchElementException.class,
                () -> loanService.returnBook("UNKNOWN"));
    }

    @Test
    void testGetAllLoans_empty() {
        assertTrue(loanService.getAllLoans().isEmpty());
    }

    @Test
    void testGetAllLoans_returnsList() {
        loanService.createLoan("B001", "U001");
        loanService.createLoan("B001", "U002");
        assertEquals(2, loanService.getAllLoans().size());
    }

    @Test
    void testGetLoansByUser_success() {
        loanService.createLoan("B001", "U001");
        loanService.createLoan("B001", "U002");
        List<Loan> loans = loanService.getLoansByUser("U001");
        assertEquals(1, loans.size());
    }

    @Test
    void testGetLoansByUser_emptyId_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> loanService.getLoansByUser(""));
    }
}
