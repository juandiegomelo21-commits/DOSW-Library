package edu.eci.dosw.library.service;

import edu.eci.dosw.library.exception.BookNotAvailableException;
import edu.eci.dosw.library.model.Book;
import edu.eci.dosw.library.model.Loan;
import edu.eci.dosw.library.model.User;
import edu.eci.dosw.library.util.ValidationUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class LoanService {

    private static final Logger log = LoggerFactory.getLogger(LoanService.class);

    private final List<Loan> loans = new ArrayList<>();
    private final BookService bookService;
    private final UserService userService;

    public LoanService(BookService bookService, UserService userService) {
        this.bookService = bookService;
        this.userService = userService;
    }

    public Loan createLoan(String bookId, String userId) {
        ValidationUtil.validateNotEmpty(bookId, "Book ID");
        ValidationUtil.validateNotEmpty(userId, "User ID");

        Book book = bookService.getBookById(bookId);
        User user = userService.getUserById(userId);

        if (!book.isAvailable() || bookService.getAvailableCopies(bookId) == 0) {
            throw new BookNotAvailableException(bookId);
        }

        bookService.decreaseCopies(bookId);
        String loanId = UUID.randomUUID().toString();
        Loan loan = new Loan(loanId, book, user);
        loans.add(loan);
        log.info("Préstamo creado: libro {} para usuario {}", bookId, userId);
        return loan;
    }

    public Loan returnBook(String loanId) {
        ValidationUtil.validateNotEmpty(loanId, "Loan ID");
        Loan loan = loans.stream()
                .filter(l -> l.getId().equals(loanId))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Préstamo no encontrado con ID: " + loanId));

        if (loan.getStatus() == Loan.LoanStatus.RETURNED) {
            throw new IllegalStateException("El préstamo ya fue devuelto: " + loanId);
        }

        loan.setStatus(Loan.LoanStatus.RETURNED);
        loan.setReturnDate(LocalDate.now());
        bookService.increaseCopies(loan.getBook().getId());
        log.info("Libro devuelto. Préstamo: {}", loanId);
        return loan;
    }

    public List<Loan> getAllLoans() {
        return Collections.unmodifiableList(loans);
    }

    public List<Loan> getLoansByUser(String userId) {
        ValidationUtil.validateNotEmpty(userId, "User ID");
        return loans.stream()
                .filter(l -> l.getUser().getId().equals(userId))
                .toList();
    }
}

