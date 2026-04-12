package edu.eci.dosw.library.core.service;

import edu.eci.dosw.library.core.exception.BookNotAvailableException;
import edu.eci.dosw.library.core.model.Book;
import edu.eci.dosw.library.core.util.IdGeneratorUtil;
import edu.eci.dosw.library.core.util.ValidationUtil;
import edu.eci.dosw.library.persistence.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService implements IBookService {

    private static final Logger log = LoggerFactory.getLogger(BookService.class);
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book addBook(String title, String author, int totalCopies) {
        ValidationUtil.validateNotEmpty(title, "Título del libro");
        ValidationUtil.validateNotEmpty(author, "Autor del libro");
        if (totalCopies <= 0) throw new IllegalArgumentException("El número de copias debe ser mayor a cero");

        Book book = new Book();
        book.setId(IdGeneratorUtil.generateBookId());
        book.setTitle(title);
        book.setAuthor(author);
        book.setTotalCopies(totalCopies);
        book.setAvailableCopies(totalCopies);

        log.info("Libro agregado: {} con {} copias", title, totalCopies);
        return bookRepository.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(String bookId) {
        ValidationUtil.validateNotEmpty(bookId, "ID del libro");
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado con ID: " + bookId));
    }

    @Override
    public boolean isBookAvailable(String bookId) {
        return getBookById(bookId).getAvailableCopies() > 0;
    }

    @Override
    public void decreaseAvailableCopies(String bookId) {
        Book book = getBookById(bookId);
        if (book.getAvailableCopies() <= 0) {
            throw new BookNotAvailableException(bookId, book.getTitle());
        }
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);
        log.info("Copias del libro {} reducidas a {}", bookId, book.getAvailableCopies());
    }

    @Override
    public void increaseAvailableCopies(String bookId) {
        Book book = getBookById(bookId);
        if (book.getAvailableCopies() >= book.getTotalCopies()) {
            throw new IllegalArgumentException(
                    "No se pueden aumentar más copias: el libro '" + book.getTitle() + "' ya está en el máximo");
        }
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);
        log.info("Copias del libro {} aumentadas a {}", bookId, book.getAvailableCopies());
    }

    @Override
    public Book updateBookAvailability(String bookId, int newAvailableCopies) {
        Book book = getBookById(bookId);
        ValidationUtil.validateCopies(newAvailableCopies, book.getTotalCopies());
        book.setAvailableCopies(newAvailableCopies);
        return bookRepository.save(book);
    }
}
