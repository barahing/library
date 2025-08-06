package com.hexagonal.library.application.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hexagonal.library.domain.model.Book;
import com.hexagonal.library.domain.model.Loan;
import com.hexagonal.library.domain.model.User;
import com.hexagonal.library.domain.ports.in.ILoanUseCase;
import com.hexagonal.library.domain.ports.out.ILoanRepositoryPort;

@Service
public class LoanService implements ILoanUseCase {
    private final ILoanRepositoryPort loanRepository;

    public LoanService(ILoanRepositoryPort loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    public void addLoan(List<Book> books, User user, String loanDate, String returnDate, boolean isReturned) {
        Loan loan = new Loan(books, user, loanDate, returnDate, isReturned);
        loanRepository.save(loan);
        user.setLoans(loan, loanDate, returnDate); // Update user's loans
    }

    @Override
    public void removeLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
            .orElseThrow(() -> new IllegalArgumentException("Loan not found"));
        loanRepository.delete(loanId);
        User user = loan.getUser();
        user.getLoans().removeIf(l -> l.getId().equals(loanId)); 
    }

    @Override
    public void updateLoan(Long loanId, List<Book> books, User user, String loanDate, String returnDate) {
        Loan loan = loanRepository.findById(loanId)
            .orElseThrow(() -> new IllegalArgumentException("Loan not found"));
        
        // Update loan details
        loan.setBooks(books); // Assuming Book has a constructor that accepts an ID
        loan.setUser(user); // Assuming User has a constructor that accepts an ID
        loan.setLoanDate(loanDate);
        loan.setReturnDate(returnDate);
        
        loanRepository.update(loan);
    }

    @Override
    public List<Loan> listLoans() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listLoans'");
    }

    @Override
    public Optional<Loan> getLoanDetails(Long loanId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getLoanDetails'");
    }

    @Override
    public void returnLoan(Long loanId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'returnLoan'");
    }

    @Override
    public List<Loan> listUserLoans(Long userId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listUserLoans'");
    }

    @Override
    public List<Loan> listBookLoans(Long bookId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listBookLoans'");
    }
}
