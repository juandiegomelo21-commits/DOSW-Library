package edu.eci.dosw.library.service;

import edu.eci.dosw.library.core.exception.BookNotAvailableException;
import edu.eci.dosw.library.core.exception.LoanLimitExceededException;
import edu.eci.dosw.library.core.exception.UserNotFoundException;
import edu.eci.dosw.library.core.model.Book;
import edu.eci.dosw.library.core.model.Loan;
import edu.eci.dosw.library.core.model.User;
import edu.eci.dosw.library.core.service.IBookService;
import edu.eci.dosw.library.core.service.IUserService;
import edu.eci.dosw.library.core.service.LoanService;
import edu.eci.dosw.library.persistence.LoanRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias - LoanService")
class LoanServiceTest {

    @Mock private LoanRepository loanRepository;
    @Mock private IBookService bookService;
    @Mock private IUserService userService;

    @InjectMocks
    private LoanService loanService;

    private User testUser;
    private Book testBook;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId("USR_test01");
        testUser.setName("Juan Perez");

        testBook = new Book();
        testBook.setId("BK_test01");
        testBook.setTitle("El Quijote");
        testBook.setAuthor("Cervantes");
        testBook.setTotalCopies(3);
        testBook.setAvailableCopies(3);
    }

    @Test
    @DisplayName("createLoan: crea prestamo exitosamente")
    void createLoan_success() {
        when(userService.getUserById("USR_test01")).thenReturn(testUser);
        when(bookService.getBookById("BK_test01")).thenReturn(testBook);
        when(bookService.isBookAvailable("BK_test01")).thenReturn(true);
        when(loanRepository.findActiveByUserId("USR_test01")).thenReturn(Collections.emptyList());
        when(loanRepository.save(any(Loan.class))).thenAnswer(i -> i.getArgument(0));

        Loan loan = loanService.createLoan("USR_test01", "BK_test01");

        assertNotNull(loan);
        assertTrue(loan.getId().startsWith("LN_"));
        assertTrue(loan.isStatus());
        assertNotNull(loan.getLoanDate());
        assertNotNull(loan.getReturnDate());
        verify(bookService).decreaseAvailableCopies("BK_test01");
    }

    @Test
    @DisplayName("createLoan: lanza excepcion si userId vacio")
    void createLoan_emptyUserId_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> loanService.createLoan("", "BK_test01"));
    }

    @Test
    @DisplayName("createLoan: lanza excepcion si bookId vacio")
    void createLoan_emptyBookId_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> loanService.createLoan("USR_test01", ""));
    }

    @Test
    @DisplayName("createLoan: lanza UserNotFoundException si usuario no existe")
    void createLoan_userNotFound_throws() {
        when(userService.getUserById("USR_x")).thenThrow(new UserNotFoundException("USR_x"));
        assertThrows(UserNotFoundException.class,
                () -> loanService.createLoan("USR_x", "BK_test01"));
        verify(bookService, never()).decreaseAvailableCopies(anyString());
    }

    @Test
    @DisplayName("createLoan: lanza BookNotAvailableException si no hay copias")
    void createLoan_bookNotAvailable_throws() {
        when(userService.getUserById("USR_test01")).thenReturn(testUser);
        when(bookService.getBookById("BK_test01")).thenReturn(testBook);
        when(loanRepository.findActiveByUserId("USR_test01")).thenReturn(Collections.emptyList());
        when(bookService.isBookAvailable("BK_test01")).thenReturn(false);

        assertThrows(BookNotAvailableException.class,
                () -> loanService.createLoan("USR_test01", "BK_test01"));
        verify(bookService, never()).decreaseAvailableCopies(anyString());
    }

    @Test
    @DisplayName("createLoan: lanza LoanLimitExceededException al superar el limite")
    void createLoan_limitExceeded_throws() {
        List<Loan> activeLoans = new ArrayList<>();
        for (int i = 0; i < LoanService.MAX_ACTIVE_LOANS; i++) {
            activeLoans.add(new Loan());
        }
        when(userService.getUserById("USR_test01")).thenReturn(testUser);
        when(bookService.getBookById("BK_test01")).thenReturn(testBook);
        when(loanRepository.findActiveByUserId("USR_test01")).thenReturn(activeLoans);

        assertThrows(LoanLimitExceededException.class,
                () -> loanService.createLoan("USR_test01", "BK_test01"));
    }

    @Test
    @DisplayName("returnLoan: registra devolucion correctamente")
    void returnLoan_success() {
        Loan loan = new Loan();
        loan.setId("LN_test01");
        loan.setBook(testBook);
        loan.setUser(testUser);
        loan.setStatus(true);

        when(loanRepository.findById("LN_test01")).thenReturn(Optional.of(loan));
        when(loanRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        Loan returned = loanService.returnLoan("LN_test01");

        assertFalse(returned.isStatus());
        assertNotNull(returned.getActualReturnDate());
        verify(bookService).increaseAvailableCopies(testBook.getId());
    }

    @Test
    @DisplayName("returnLoan: lanza excepcion si ya fue devuelto")
    void returnLoan_alreadyReturned_throws() {
        Loan loan = new Loan();
        loan.setId("LN_test01");
        loan.setStatus(false);
        when(loanRepository.findById("LN_test01")).thenReturn(Optional.of(loan));

        assertThrows(IllegalArgumentException.class,
                () -> loanService.returnLoan("LN_test01"));
    }

    @Test
    @DisplayName("returnLoan: lanza excepcion si prestamo no existe")
    void returnLoan_notFound_throws() {
        when(loanRepository.findById("LN_x")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class,
                () -> loanService.returnLoan("LN_x"));
    }

    @Test
    @DisplayName("getAllLoans: retorna lista vacia si no hay prestamos")
    void getAllLoans_empty() {
        when(loanRepository.findAll()).thenReturn(Collections.emptyList());
        assertTrue(loanService.getAllLoans().isEmpty());
    }

    @Test
    @DisplayName("getLoanById: retorna el prestamo correcto")
    void getLoanById_found() {
        Loan loan = new Loan();
        loan.setId("LN_test01");
        when(loanRepository.findById("LN_test01")).thenReturn(Optional.of(loan));

        assertEquals("LN_test01", loanService.getLoanById("LN_test01").getId());
    }

    @Test
    @DisplayName("getLoanById: lanza excepcion si no existe")
    void getLoanById_notFound_throws() {
        when(loanRepository.findById("LN_x")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> loanService.getLoanById("LN_x"));
    }
}
