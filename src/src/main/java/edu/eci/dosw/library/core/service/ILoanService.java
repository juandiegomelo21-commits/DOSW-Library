package edu.eci.dosw.library.core.service;

import edu.eci.dosw.library.core.model.Loan;

import java.util.List;

public interface ILoanService {
    Loan createLoan(String userId, String bookId);
    Loan returnLoan(String loanId);
    Loan getLoanById(String loanId);
    List<Loan> getAllLoans();
}
