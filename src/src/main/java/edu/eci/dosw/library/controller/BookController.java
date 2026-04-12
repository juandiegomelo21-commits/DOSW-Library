package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.controller.dto.BookDTO;
import edu.eci.dosw.library.core.model.Book;
import edu.eci.dosw.library.core.service.IBookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Libros", description = "API para gestión de libros de la biblioteca")
public class BookController {

    private final IBookService bookService;

    public BookController(IBookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    @Operation(summary = "Agregar nuevo libro", description = "Crea un nuevo libro en el sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Libro agregado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Error en los datos")
    })
    public ResponseEntity<BookDTO> addBook(@RequestBody BookDTO bookDTO) {
        Book book = bookService.addBook(bookDTO.getTitle(), bookDTO.getAuthor(), bookDTO.getTotalCopies());
        return ResponseEntity.status(HttpStatus.CREATED).body(BookDTO.modelToDTO(book));
    }

    @GetMapping
    @Operation(summary = "Obtener todos los libros")
    @ApiResponse(responseCode = "200", description = "Lista de libros obtenida")
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        List<BookDTO> books = bookService.getAllBooks().stream()
                .map(BookDTO::modelToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{bookId}")
    @Operation(summary = "Obtener libro por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libro encontrado"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    public ResponseEntity<BookDTO> getBookById(
            @Parameter(description = "ID del libro", example = "BK_abc123")
            @PathVariable String bookId) {
        return ResponseEntity.ok(BookDTO.modelToDTO(bookService.getBookById(bookId)));
    }

    @PutMapping("/{bookId}/availability")
    @Operation(summary = "Actualizar copias disponibles")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Disponibilidad actualizada"),
            @ApiResponse(responseCode = "400", description = "Error en los datos"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    public ResponseEntity<BookDTO> updateBookAvailability(
            @Parameter(description = "ID del libro", example = "BK_abc123")
            @PathVariable String bookId,
            @Parameter(description = "Nuevas copias disponibles", example = "3")
            @RequestParam int availableCopies) {
        Book book = bookService.updateBookAvailability(bookId, availableCopies);
        return ResponseEntity.ok(BookDTO.modelToDTO(book));
    }
}
