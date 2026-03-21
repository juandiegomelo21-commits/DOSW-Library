package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.model.Book;
import edu.eci.dosw.library.service.BookService;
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
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class BookControllerTest {

    @Mock
    private BookService bookService;

    @InjectMocks
    private BookController bookController;

    private Book book;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        book = new Book("B001", "Clean Code", "Martin", true);
    }

    @Test
    void testGetAllBooks_success() {
        when(bookService.getAllBooks()).thenReturn(List.of(book));
        ResponseEntity<List<Book>> response = bookController.getAllBooks();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        assertEquals("B001", response.getBody().get(0).getId());
    }

    @Test
    void testGetBookById_success() {
        when(bookService.getBookById("B001")).thenReturn(book);
        ResponseEntity<Book> response = bookController.getBookById("B001");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Clean Code", response.getBody().getTitle());
    }

    @Test
    void testGetBookById_notFound() {
        when(bookService.getBookById("UNKNOWN"))
                .thenThrow(new NoSuchElementException("No encontrado"));
        assertThrows(NoSuchElementException.class,
                () -> bookController.getBookById("UNKNOWN"));
    }

    @Test
    void testAddBook_success() {
        when(bookService.addBook(any(Book.class), anyInt())).thenReturn(book);
        ResponseEntity<Book> response = bookController.addBook(book, 2);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("B001", response.getBody().getId());
    }

    @Test
    void testUpdateAvailability_success() {
        book.setAvailable(false);
        when(bookService.updateBookAvailability("B001", false)).thenReturn(book);
        ResponseEntity<Book> response = bookController.updateAvailability(
                "B001", Map.of("available", false));
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertFalse(response.getBody().isAvailable());
    }
}