package edu.eci.dosw.library.service;

import edu.eci.dosw.library.model.Book;
import edu.eci.dosw.library.util.ValidationUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BookService {

    private static final Logger log = LoggerFactory.getLogger(BookService.class);

    private final Map<String, Book> books = new HashMap<>();
    private final Map<String, Integer> copies = new HashMap<>();

    public Book addBook(Book book, int numCopies) {
        ValidationUtil.validateNotNull(book, "Book");
        ValidationUtil.validateNotEmpty(book.getId(), "Book ID");
        if (numCopies <= 0) throw new IllegalArgumentException("Las copias deben ser mayor a 0");
        books.put(book.getId(), book);
        copies.put(book.getId(), numCopies);
        book.setAvailable(true);
        log.info("Libro agregado: {} con {} copias", book.getTitle(), numCopies);
        return book;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Book getBookById(String id) {
        ValidationUtil.validateNotEmpty(id, "Book ID");
        Book book = books.get(id);
        if (book == null) throw new NoSuchElementException("Libro no encontrado con ID: " + id);
        return book;
    }

    public Book updateBookAvailability(String id, boolean available) {
        Book book = getBookById(id);
        book.setAvailable(available);
        log.info("Disponibilidad del libro {} actualizada a {}", id, available);
        return book;
    }

    public int getAvailableCopies(String id) {
        ValidationUtil.validateNotEmpty(id, "Book ID");
        return copies.getOrDefault(id, 0);
    }

    public void decreaseCopies(String id) {
        int current = getAvailableCopies(id);
        int updated = current - 1;
        copies.put(id, updated);
        if (updated == 0) books.get(id).setAvailable(false);
        log.info("Copias del libro {} reducidas a {}", id, updated);
    }

    public void increaseCopies(String id) {
        int updated = getAvailableCopies(id) + 1;
        copies.put(id, updated);
        books.get(id).setAvailable(true);
        log.info("Copias del libro {} aumentadas a {}", id, updated);
    }
}