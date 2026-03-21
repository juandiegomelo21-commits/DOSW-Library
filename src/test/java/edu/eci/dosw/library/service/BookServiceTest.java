package edu.eci.dosw.library.service;

import edu.eci.dosw.library.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class BookServiceTest {

    private BookService bookService;

    @BeforeEach
    void setUp() {
        bookService = new BookService();
    }

    @Test
    void testAddBook_success() {
        Book book = new Book("B001", "Clean Code", "Martin", true);
        Book result = bookService.addBook(book, 3);
        assertNotNull(result);
        assertEquals("B001", result.getId());
        assertEquals(3, bookService.getAvailableCopies("B001"));
    }

    @Test
    void testAddBook_zeroCopies_throwsException() {
        Book book = new Book("B001", "Clean Code", "Martin", true);
        assertThrows(IllegalArgumentException.class, () -> bookService.addBook(book, 0));
    }

    @Test
    void testAddBook_nullBook_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> bookService.addBook(null, 1));
    }

    @Test
    void testGetAllBooks_returnsList() {
        bookService.addBook(new Book("B001", "Clean Code", "Martin", true), 1);
        bookService.addBook(new Book("B002", "TDD", "Beck", true), 2);
        List<Book> books = bookService.getAllBooks();
        assertEquals(2, books.size());
    }

    @Test
    void testGetBookById_success() {
        bookService.addBook(new Book("B001", "Clean Code", "Martin", true), 1);
        Book result = bookService.getBookById("B001");
        assertEquals("Clean Code", result.getTitle());
    }

    @Test
    void testGetBookById_notFound_throwsException() {
        assertThrows(NoSuchElementException.class, () -> bookService.getBookById("UNKNOWN"));
    }

    @Test
    void testGetBookById_emptyId_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> bookService.getBookById(""));
    }

    @Test
    void testUpdateBookAvailability_success() {
        bookService.addBook(new Book("B001", "Clean Code", "Martin", true), 1);
        Book result = bookService.updateBookAvailability("B001", false);
        assertFalse(result.isAvailable());
    }

    @Test
    void testUpdateBookAvailability_notFound_throwsException() {
        assertThrows(NoSuchElementException.class,
                () -> bookService.updateBookAvailability("UNKNOWN", false));
    }

    @Test
    void testDecreaseCopies_makesUnavailableWhenZero() {
        bookService.addBook(new Book("B001", "Clean Code", "Martin", true), 1);
        bookService.decreaseCopies("B001");
        assertEquals(0, bookService.getAvailableCopies("B001"));
        assertFalse(bookService.getBookById("B001").isAvailable());
    }

    @Test
    void testIncreaseCopies_makesAvailable() {
        bookService.addBook(new Book("B001", "Clean Code", "Martin", true), 1);
        bookService.decreaseCopies("B001");
        bookService.increaseCopies("B001");
        assertEquals(1, bookService.getAvailableCopies("B001"));
        assertTrue(bookService.getBookById("B001").isAvailable());
    }
}
