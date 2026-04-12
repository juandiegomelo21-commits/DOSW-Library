package edu.eci.dosw.library.controller;

import edu.eci.dosw.library.controller.dto.LoanDTO;
import edu.eci.dosw.library.core.model.Loan;
import edu.eci.dosw.library.core.service.ILoanService;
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
@RequestMapping("/api/loans")
@Tag(name = "Préstamos", description = "API para gestión de préstamos de la biblioteca")
public class LoanController {

    private final ILoanService loanService;

    public LoanController(ILoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    @Operation(summary = "Crear nuevo préstamo")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Préstamo creado"),
            @ApiResponse(responseCode = "400", description = "Límite excedido o datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Usuario o libro no encontrado"),
            @ApiResponse(responseCode = "409", description = "Libro no disponible")
    })
    public ResponseEntity<LoanDTO> createLoan(
            @Parameter(description = "ID del usuario", example = "USR_abc123") @RequestParam String userId,
            @Parameter(description = "ID del libro",  example = "BK_xyz789")  @RequestParam String bookId) {
        Loan loan = loanService.createLoan(userId, bookId);
        return ResponseEntity.status(HttpStatus.CREATED).body(LoanDTO.modelToDTO(loan));
    }

    @PutMapping("/{loanId}/return")
    @Operation(summary = "Devolver libro")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Devolución registrada"),
            @ApiResponse(responseCode = "400", description = "Préstamo ya devuelto"),
            @ApiResponse(responseCode = "404", description = "Préstamo no encontrado")
    })
    public ResponseEntity<LoanDTO> returnLoan(
            @Parameter(description = "ID del préstamo", example = "LN_loan123")
            @PathVariable String loanId) {
        return ResponseEntity.ok(LoanDTO.modelToDTO(loanService.returnLoan(loanId)));
    }

    @GetMapping("/{loanId}")
    @Operation(summary = "Obtener préstamo por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Préstamo encontrado"),
            @ApiResponse(responseCode = "404", description = "Préstamo no encontrado")
    })
    public ResponseEntity<LoanDTO> getLoanById(
            @Parameter(description = "ID del préstamo", example = "LN_loan123")
            @PathVariable String loanId) {
        return ResponseEntity.ok(LoanDTO.modelToDTO(loanService.getLoanById(loanId)));
    }

    @GetMapping
    @Operation(summary = "Obtener todos los préstamos")
    @ApiResponse(responseCode = "200", description = "Lista de préstamos obtenida")
    public ResponseEntity<List<LoanDTO>> getAllLoans() {
        List<LoanDTO> loans = loanService.getAllLoans().stream()
                .map(LoanDTO::modelToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(loans);
    }
}
