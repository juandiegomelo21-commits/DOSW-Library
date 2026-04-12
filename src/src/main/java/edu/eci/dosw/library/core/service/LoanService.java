package edu.eci.dosw.library.core.service;

import edu.eci.dosw.library.core.exception.BookNotAvailableException;
import edu.eci.dosw.library.core.exception.LoanLimitExceededException;
import edu.eci.dosw.library.core.model.Book;
import edu.eci.dosw.library.core.model.Loan;
import edu.eci.dosw.library.core.model.User;
import edu.eci.dosw.library.core.util.DateUtil;
import edu.eci.dosw.library.core.util.IdGeneratorUtil;
import edu.eci.dosw.library.core.util.ValidationUtil;
import edu.eci.dosw.library.persistence.LoanRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService implements ILoanService {

    private static final Logger log = LoggerFactory.getLogger(LoanService.class);
    public static final int MAX_ACTIVE_LOANS = 5;
    private static final int LOAN_DURATION_DAYS = 14;

    private final LoanRepository loanRepository;
    private final IBookService bookService;
    private final IUserService userService;

    public LoanService(LoanRepository loanRepository, IBookService bookService, IUserService userService) {
        this.loanRepository = loanRepository;
        this.bookService = bookService;
        this.userService = userService;
    }

    @Override
    public Loan createLoan(String userId, String bookId) {
        ValidationUtil.validateNotEmpty(userId, "ID del usuario");
        ValidationUtil.validateNotEmpty(bookId, "ID del libro");

        User user = userService.getUserById(userId);
        Book book = bookService.getBookById(bookId);

        long activeLoans = loanRepository.findActiveByUserId(userId).size();
        if (activeLoans >= MAX_ACTIVE_LOANS) {
            throw new LoanLimitExceededException(userId, MAX_ACTIVE_LOANS);
        }

        if (!bookService.isBookAvailable(bookId)) {
            throw new BookNotAvailableException(bookId, book.getTitle());
        }

        Loan loan = new Loan();
        loan.setId(IdGeneratorUtil.generateLoanId());
        loan.setUser(user);
        loan.setBook(book);
        loan.setLoanDate(DateUtil.now());
        loan.setReturnDate(DateUtil.addDays(DateUtil.now(), LOAN_DURATION_DAYS));
        loan.setStatus(true);

        bookService.decreaseAvailableCopies(bookId);
        log.info("Préstamo creado: libro {} para usuario {}", bookId, userId);
        return loanRepository.save(loan);
    }

    @Override
    public Loan returnLoan(String loanId) {
        ValidationUtil.validateNotEmpty(loanId, "ID del préstamo");
        Loan loan = getLoanById(loanId);

        if (!loan.isStatus()) {
            throw new IllegalArgumentException("El préstamo con ID '" + loanId + "' ya ha sido devuelto");
        }

        loan.setStatus(false);
        loan.setActualReturnDate(DateUtil.now());
        bookService.increaseAvailableCopies(loan.getBook().getId());
        log.info("Libro devuelto. Préstamo: {}", loanId);
        return loanRepository.save(loan);
    }

    @Override
    public Loan getLoanById(String loanId) {
        ValidationUtil.validateNotEmpty(loanId, "ID del préstamo");
        return loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Préstamo no encontrado con ID: " + loanId));
    }

    @Override
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }
}
