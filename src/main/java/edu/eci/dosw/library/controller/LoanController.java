package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.model.Loan;
import edu.eci.dosw.library.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/loans")
@Tag(name = "Loans", description = "Gestión de préstamos de la biblioteca")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    @Operation(summary = "Crear un préstamo")
    public ResponseEntity<Loan> createLoan(@RequestBody Map<String, String> body) {
        String bookId = body.get("bookId");
        String userId = body.get("userId");
        return ResponseEntity.status(HttpStatus.CREATED).body(loanService.createLoan(bookId, userId));
    }

    @PatchMapping("/{loanId}/return")
    @Operation(summary = "Devolver un libro")
    public ResponseEntity<Loan> returnBook(@PathVariable String loanId) {
        return ResponseEntity.ok(loanService.returnBook(loanId));
    }

    @GetMapping
    @Operation(summary = "Obtener todos los préstamos")
    public ResponseEntity<List<Loan>> getAllLoans() {
        return ResponseEntity.ok(loanService.getAllLoans());
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Obtener préstamos por usuario")
    public ResponseEntity<List<Loan>> getLoansByUser(@PathVariable String userId) {
        return ResponseEntity.ok(loanService.getLoansByUser(userId));
    }
}
