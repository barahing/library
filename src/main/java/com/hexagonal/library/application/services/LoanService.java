package com.hexagonal.library.application.services;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hexagonal.library.domain.model.Book;
import com.hexagonal.library.domain.model.Loan;
import com.hexagonal.library.domain.ports.in.ILoanUseCase;
import com.hexagonal.library.domain.ports.out.ILoanRepositoryPort;
import com.hexagonal.library.infraestructure.persistence.adapter.BookRepositoryAdapter;

@Service
public class LoanService implements ILoanUseCase {
    private final ILoanRepositoryPort loanRepository;
    private final BookRepositoryAdapter bookRepository;

    public LoanService(ILoanRepositoryPort loanRepository, BookRepositoryAdapter bookRepositoryAdapter) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepositoryAdapter;
    }

    @Override
    public Loan addLoan(Long userId, List<Long> bookIds) {
        
        boolean inventoryChecked = checkTheInventory(bookIds);
        if (!inventoryChecked) {
            throw new IllegalArgumentException("One or more books are not available in stock");
        }
        else {
            Loan loanToSave = new Loan();
            loanToSave.setUser( userId);
            loanToSave.setBooks(bookIds);
            loanToSave.setLoanDate(LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            updateInventory(bookIds, 1);
            return loanRepository.save(loanToSave);
        }
    }

    @Override
    public void removeLoan(Long loanId) {
        loanRepository.delete(loanId);
    }

    @Override
    public void updateLoan(Long loanId, List<Long> books, Long userId, String loanDate, String returnDate) {
        Optional<Loan> loanToModify = loanRepository.findById(loanId);
        if (loanToModify.isPresent()) {
            Loan toUpdateLoan = loanToModify.get();
            toUpdateLoan.setBooks(books);
            toUpdateLoan.setUser(userId);
            toUpdateLoan.setLoanDate(loanDate);
            toUpdateLoan.setReturnDate(returnDate);
            loanRepository.save(toUpdateLoan);
        }
        else {
            throw new IllegalArgumentException("Loan not found");
        }
        
    }

    @Override
    public List<Loan> listLoans() {
        return loanRepository.findAll();
    }

    @Override
    public Optional<Loan> getLoanDetails(Long loanId) {
        return loanRepository.findById(loanId);
    }

    @Override
    public void returnLoan(Long loanId) {
       
        Optional<Loan> loan = loanRepository.findById(loanId);
        if (loan.get().isReturned()==true) {
            throw new IllegalArgumentException("Loan with ID " + loanId + " has already been returned");
        }
        if (loan.isPresent()) {
            System.out.println("Returning loan with ID: " + loanId);
            Loan toUpdateLoan = loan.get();
            toUpdateLoan.setReturnDate(LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            updateInventory(toUpdateLoan.getBooks(), -1);
            toUpdateLoan.setReturned(true);
            loanRepository.save(toUpdateLoan);
        }
        else {
            throw new IllegalArgumentException("Loan not found");
        }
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

    public boolean checkTheInventory (List<Long> bookIds) {
        for (Long bookId : bookIds) {
            Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book with ID " + bookId + " does not exist"));
            if (book.getStock() <= 0) {
                return false;
            }
        }
        return true;
    }

    public void updateInventory(List<Long> bookIds, int factor) {
        for (Long bookId : bookIds) {
            Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book with ID " + bookId + " does not exist"));
            if (book.getStock() > 0) {
                book.setStock(book.getStock() + (1*factor));
                bookRepository.save(book);
            } else {
                throw new IllegalArgumentException("Book with ID " + bookId + " is out of stock");
            }
        }
    }
}
