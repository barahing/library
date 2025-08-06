package com.hexagonal.library.domain.ports.out;

import java.util.List;
import java.util.Optional;

import com.hexagonal.library.domain.model.Loan;

public interface ILoanRepositoryPort {
    Loan save(Loan loan);
    void delete(Long loanId);
    void update(Loan loan);
    List<Loan> findAll();
    Optional<Loan> findById(Long loanId);
    List<Loan> findByUserId(Long userId);
    List<Loan> findByBookId(Long bookId);
    
}
