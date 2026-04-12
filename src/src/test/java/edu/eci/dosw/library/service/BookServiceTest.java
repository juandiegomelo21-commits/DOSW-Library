package edu.eci.dosw.library.service;

import edu.eci.dosw.library.core.exception.BookNotAvailableException;
import edu.eci.dosw.library.core.model.Book;
import edu.eci.dosw.library.core.service.BookService;
import edu.eci.dosw.library.persistence.BookRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias - BookService")
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    @DisplayName("addBook: agrega libro exitosamente")
    void addBook_success() {
        when(bookRepository.save(any(Book.class))).thenAnswer(i -> i.getArgument(0));

        Book book = bookService.addBook("El Quijote", "Cervantes", 3);

        assertNotNull(book);
        assertTrue(book.getId().startsWith("BK_"));
        assertEquals("El Quijote", book.getTitle());
        assertEquals(3, book.getTotalCopies());
        assertEquals(3, book.getAvailableCopies());
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    @DisplayName("addBook: lanza excepcion si titulo vacio")
    void addBook_emptyTitle_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> bookService.addBook("", "Cervantes", 3));
    }

    @Test
    @DisplayName("addBook: lanza excepcion si copias son cero")
    void addBook_zeroCopies_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> bookService.addBook("Titulo", "Autor", 0));
    }

    @Test
    @DisplayName("addBook: lanza excepcion si copias son negativas")
    void addBook_negativeCopies_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> bookService.addBook("Titulo", "Autor", -1));
    }

    @Test
    @DisplayName("getAllBooks: retorna lista vacia si no hay libros")
    void getAllBooks_empty() {
        when(bookRepository.findAll()).thenReturn(Collections.emptyList());
        assertTrue(bookService.getAllBooks().isEmpty());
    }

    @Test
    @DisplayName("getAllBooks: retorna todos los libros")
    void getAllBooks_returnsAll() {
        when(bookRepository.findAll()).thenReturn(List.of(
                new Book("BK_1", "Libro A", "Autor A", 2, 2),
                new Book("BK_2", "Libro B", "Autor B", 1, 1)
        ));
        assertEquals(2, bookService.getAllBooks().size());
    }

    @Test
    @DisplayName("getBookById: retorna el libro correcto")
    void getBookById_found() {
        Book mock = new Book("BK_1", "El Quijote", "Cervantes", 3, 3);
        when(bookRepository.findById("BK_1")).thenReturn(Optional.of(mock));

        Book result = bookService.getBookById("BK_1");
        assertEquals("BK_1", result.getId());
    }

    @Test
    @DisplayName("getBookById: lanza excepcion si no existe")
    void getBookById_notFound_throws() {
        when(bookRepository.findById("BK_x")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> bookService.getBookById("BK_x"));
    }

    @Test
    @DisplayName("isBookAvailable: true cuando hay copias")
    void isBookAvailable_true() {
        when(bookRepository.findById("BK_1")).thenReturn(Optional.of(new Book("BK_1", "T", "A", 2, 2)));
        assertTrue(bookService.isBookAvailable("BK_1"));
    }

    @Test
    @DisplayName("isBookAvailable: false cuando no hay copias")
    void isBookAvailable_false() {
        when(bookRepository.findById("BK_1")).thenReturn(Optional.of(new Book("BK_1", "T", "A", 0, 1)));
        assertFalse(bookService.isBookAvailable("BK_1"));
    }

    @Test
    @DisplayName("decreaseAvailableCopies: reduce en uno")
    void decreaseCopies_success() {
        Book mock = new Book("BK_1", "T", "A", 3, 3);
        when(bookRepository.findById("BK_1")).thenReturn(Optional.of(mock));
        when(bookRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        bookService.decreaseAvailableCopies("BK_1");
        assertEquals(2, mock.getAvailableCopies());
        verify(bookRepository).save(mock);
    }

    @Test
    @DisplayName("decreaseAvailableCopies: lanza excepcion si no hay copias")
    void decreaseCopies_noCopies_throws() {
        when(bookRepository.findById("BK_1")).thenReturn(Optional.of(new Book("BK_1", "T", "A", 0, 1)));
        assertThrows(BookNotAvailableException.class, () -> bookService.decreaseAvailableCopies("BK_1"));
    }

    @Test
    @DisplayName("increaseAvailableCopies: aumenta en uno")
    void increaseCopies_success() {
        Book mock = new Book("BK_1", "T", "A", 2, 3);
        when(bookRepository.findById("BK_1")).thenReturn(Optional.of(mock));
        when(bookRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        bookService.increaseAvailableCopies("BK_1");
        assertEquals(3, mock.getAvailableCopies());
    }

    @Test
    @DisplayName("increaseAvailableCopies: lanza excepcion si ya esta en maximo")
    void increaseCopies_atMax_throws() {
        when(bookRepository.findById("BK_1")).thenReturn(Optional.of(new Book("BK_1", "T", "A", 3, 3)));
        assertThrows(IllegalArgumentException.class, () -> bookService.increaseAvailableCopies("BK_1"));
    }

    @Test
    @DisplayName("updateBookAvailability: actualiza copias disponibles")
    void updateAvailability_success() {
        Book mock = new Book("BK_1", "T", "A", 5, 5);
        when(bookRepository.findById("BK_1")).thenReturn(Optional.of(mock));
        when(bookRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        Book result = bookService.updateBookAvailability("BK_1", 3);
        assertEquals(3, result.getAvailableCopies());
    }

    @Test
    @DisplayName("updateBookAvailability: lanza excepcion si supera el total")
    void updateAvailability_exceedsTotal_throws() {
        when(bookRepository.findById("BK_1")).thenReturn(Optional.of(new Book("BK_1", "T", "A", 3, 3)));
        assertThrows(IllegalArgumentException.class, () -> bookService.updateBookAvailability("BK_1", 5));
    }
}
