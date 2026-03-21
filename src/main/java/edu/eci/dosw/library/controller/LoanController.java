package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.dto.LoanRequestDTO;
import edu.eci.dosw.library.dto.LoanResponseDTO;
import edu.eci.dosw.library.mapper.LoanMapper;
import edu.eci.dosw.library.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@Tag(name = "Loans", description = "Gestión de préstamos de la biblioteca")
public class LoanController {

    private final LoanService loanService;
    private final LoanMapper loanMapper;

    public LoanController(LoanService loanService, LoanMapper loanMapper) {
        this.loanService = loanService;
        this.loanMapper = loanMapper;
    }

    @PostMapping
    @Operation(summary = "Crear un préstamo")
    public ResponseEntity<LoanResponseDTO> createLoan(@Valid @RequestBody LoanRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(loanMapper.toDTO(loanService.createLoan(dto.getBookId(), dto.getUserId())));
    }

    @PatchMapping("/{loanId}/return")
    @Operation(summary = "Devolver un libro")
    public ResponseEntity<LoanResponseDTO> returnBook(@PathVariable String loanId) {
        return ResponseEntity.ok(loanMapper.toDTO(loanService.returnBook(loanId)));
    }

    @GetMapping
    @Operation(summary = "Obtener todos los préstamos")
    public ResponseEntity<List<LoanResponseDTO>> getAllLoans() {
        return ResponseEntity.ok(loanService.getAllLoans().stream()
                .map(loanMapper::toDTO).toList());
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Obtener préstamos por usuario")
    public ResponseEntity<List<LoanResponseDTO>> getLoansByUser(@PathVariable String userId) {
        return ResponseEntity.ok(loanService.getLoansByUser(userId).stream()
                .map(loanMapper::toDTO).toList());
    }
}