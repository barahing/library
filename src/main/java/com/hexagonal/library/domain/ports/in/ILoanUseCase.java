package com.hexagonal.library.domain.ports.in;

import java.util.List;
import java.util.Optional;

import com.hexagonal.library.domain.model.Book;
import com.hexagonal.library.domain.model.Loan;
import com.hexagonal.library.domain.model.User;

public interface ILoanUseCase {

    void addLoan(List<Book> books, User user, String loanDate, String returnDate, boolean isReturned); 
    void removeLoan(Long loanId);
    void updateLoan(Long loanId, List<Book> books, User user, String loanDate, String returnDate);
    List<Loan> listLoans();
    Optional<Loan> getLoanDetails(Long loanId);
    void returnLoan(Long loanId);
    List<Loan> listUserLoans(Long userId);
    List<Loan> listBookLoans(Long bookId);
}
