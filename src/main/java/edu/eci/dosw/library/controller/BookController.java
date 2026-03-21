package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.dto.BookRequestDTO;
import edu.eci.dosw.library.dto.BookResponseDTO;
import edu.eci.dosw.library.mapper.BookMapper;
import edu.eci.dosw.library.model.Book;
import edu.eci.dosw.library.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Books", description = "Gestión de libros de la biblioteca")
public class BookController {

    private final BookService bookService;
    private final BookMapper bookMapper;

    public BookController(BookService bookService, BookMapper bookMapper) {
        this.bookService = bookService;
        this.bookMapper = bookMapper;
    }

    @PostMapping
    @Operation(summary = "Agregar un libro")
    public ResponseEntity<BookResponseDTO> addBook(@Valid @RequestBody BookRequestDTO dto) {
        Book book = bookMapper.toModel(dto);
        Book saved = bookService.addBook(book, dto.getCopies());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookMapper.toDTO(saved, dto.getCopies()));
    }

    @GetMapping
    @Operation(summary = "Obtener todos los libros")
    public ResponseEntity<List<BookResponseDTO>> getAllBooks() {
        List<BookResponseDTO> result = bookService.getAllBooks().stream()
                .map(b -> bookMapper.toDTO(b, bookService.getAvailableCopies(b.getId())))
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un libro por ID")
    public ResponseEntity<BookResponseDTO> getBookById(@PathVariable String id) {
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(bookMapper.toDTO(book, bookService.getAvailableCopies(id)));
    }

    @PatchMapping("/{id}/availability")
    @Operation(summary = "Actualizar disponibilidad de un libro")
    public ResponseEntity<BookResponseDTO> updateAvailability(@PathVariable String id,
                                                              @RequestBody Map<String, Boolean> body) {
        Book book = bookService.updateBookAvailability(id, body.get("available"));
        return ResponseEntity.ok(bookMapper.toDTO(book, bookService.getAvailableCopies(id)));
    }
}