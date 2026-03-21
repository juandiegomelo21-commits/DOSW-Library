package edu.eci.dosw.library.controller;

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

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    @Operation(summary = "Agregar un libro", description = "Agrega un libro con su cantidad de copias")
    public ResponseEntity<Book> addBook(@Valid @RequestBody Book book,
                                        @RequestParam(defaultValue = "1") int copies) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.addBook(book, copies));
    }

    @GetMapping
    @Operation(summary = "Obtener todos los libros")
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un libro por ID")
    public ResponseEntity<Book> getBookById(@PathVariable String id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PatchMapping("/{id}/availability")
    @Operation(summary = "Actualizar disponibilidad de un libro")
    public ResponseEntity<Book> updateAvailability(@PathVariable String id,
                                                   @RequestBody Map<String, Boolean> body) {
        boolean available = body.get("available");
        return ResponseEntity.ok(bookService.updateBookAvailability(id, available));
    }
}
