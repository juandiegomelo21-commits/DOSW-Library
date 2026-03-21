package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.dto.BookRequestDTO;
import edu.eci.dosw.library.dto.BookResponseDTO;
import edu.eci.dosw.library.mapper.BookMapper;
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

    @Mock private BookService bookService;
    @Mock private BookMapper bookMapper;
    @InjectMocks private BookController bookController;

    private Book book;
    private BookResponseDTO responseDTO;
    private BookRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        book = new Book("B001", "Clean Code", "Martin", true);

        responseDTO = new BookResponseDTO();
        responseDTO.setId("B001");
        responseDTO.setTitle("Clean Code");
        responseDTO.setAvailable(true);
        responseDTO.setAvailableCopies(2);

        requestDTO = new BookRequestDTO();
        requestDTO.setId("B001");
        requestDTO.setTitle("Clean Code");
        requestDTO.setAuthor("Martin");
        requestDTO.setCopies(2);
    }

    @Test
    void testGetAllBooks_success() {
        when(bookService.getAllBooks()).thenReturn(List.of(book));
        when(bookService.getAvailableCopies("B001")).thenReturn(2);
        when(bookMapper.toDTO(any(), anyInt())).thenReturn(responseDTO);
        ResponseEntity<List<BookResponseDTO>> response = bookController.getAllBooks();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void testGetBookById_success() {
        when(bookService.getBookById("B001")).thenReturn(book);
        when(bookService.getAvailableCopies("B001")).thenReturn(2);
        when(bookMapper.toDTO(any(), anyInt())).thenReturn(responseDTO);
        ResponseEntity<BookResponseDTO> response = bookController.getBookById("B001");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("B001", response.getBody().getId());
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
        when(bookMapper.toModel(any())).thenReturn(book);
        when(bookService.addBook(any(), anyInt())).thenReturn(book);
        when(bookMapper.toDTO(any(), anyInt())).thenReturn(responseDTO);
        ResponseEntity<BookResponseDTO> response = bookController.addBook(requestDTO);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("B001", response.getBody().getId());
    }

    @Test
    void testUpdateAvailability_success() {
        responseDTO.setAvailable(false);
        when(bookService.updateBookAvailability("B001", false)).thenReturn(book);
        when(bookService.getAvailableCopies("B001")).thenReturn(0);
        when(bookMapper.toDTO(any(), anyInt())).thenReturn(responseDTO);
        ResponseEntity<BookResponseDTO> response = bookController.updateAvailability(
                "B001", Map.of("available", false));
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }
}