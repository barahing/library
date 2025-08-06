package com.hexagonal.library.infraestructure.persistence.adapter;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.hexagonal.library.domain.model.Book;
import com.hexagonal.library.domain.model.Loan;
import com.hexagonal.library.domain.model.User;
import com.hexagonal.library.domain.ports.out.ILoanRepositoryPort;
import com.hexagonal.library.infraestructure.persistence.entity.BookEntity;
import com.hexagonal.library.infraestructure.persistence.entity.LoanEntity;
import com.hexagonal.library.infraestructure.persistence.entity.UserEntity;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaBookRepository;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaLoanRepository;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaUserRepository;

@Repository
public class LoanRepositoryAdapter implements ILoanRepositoryPort {
    private final IJpaLoanRepository jpaLoanRepository;
    private final IJpaUserRepository jpaUserRepository;
    private final IJpaBookRepository jpaBookRepository;

    public LoanRepositoryAdapter(IJpaLoanRepository jpaLoanRepository, IJpaUserRepository jpaUserRepository, IJpaBookRepository jpaBookRepository) {
        this.jpaLoanRepository = jpaLoanRepository;
        this.jpaUserRepository = jpaUserRepository;
        this.jpaBookRepository = jpaBookRepository;
    }

    @Override
    public Loan save(Loan loan) {
            UserEntity userEntity = jpaUserRepository.findById(loan.getUser().getId()).orElseThrow(() -> new IllegalArgumentException("User not found"));

            List<BookEntity> bookEntities = loan.getBooks().stream()
                .map(book -> new BookEntity(book.getId(), book.getTitle(), book.getAuthor(), book.getCategory(), book.getStock()))
                .toList();
            LoanEntity loanEntity = new LoanEntity(
                null,
                userEntity,
                bookEntities,
                Instant.now().toString(),
                "",
                false
                );
            LoanEntity savedEntity = jpaLoanRepository.save(loanEntity);
            return new Loan(
                savedEntity.getBooks().stream().map(bookEntity -> new Book(
                    bookEntity.getId(),
                    bookEntity.getTitle(),
                    bookEntity.getAuthor(),
                    bookEntity.getCategory(),
                    bookEntity.getStock()
                )).toList(),
                new User(
                    userEntity.getId(),
                    userEntity.getName(),
                    userEntity.getEmail(),
                    userEntity.getPhoneNumber()
                ),
                savedEntity.getLoanDate().toString(),
                savedEntity.getReturnDate().toString(),
                savedEntity.isReturned()
            );

    }

    @Override
    public void delete(Long loanId) {
        jpaLoanRepository.deleteById(loanId);
    }

    @Override
    public void update(Loan loan) {
        
    }

    @Override
    public List<Loan> findAll() {
        List<LoanEntity> loanEntities = jpaLoanRepository.findAll();
        if (loanEntities.isEmpty() || loanEntities == null) {
            return List.of();
        }

        return loanEntities.stream()
            .map(loanEntity -> new Loan(
                loanEntity.getBooks().stream()
                .map(bookEntity -> new Book
                    (
                        bookEntity.getId(), 
                        bookEntity.getTitle(), 
                        bookEntity.getAuthor(), 
                        bookEntity.getCategory(), 
                        bookEntity.getStock()
                    )).toList(),
                new User(
                    loanEntity.getUser().getId(),
                    loanEntity.getUser().getName(),
                    loanEntity.getUser().getEmail(),
                    loanEntity.getUser().getPhoneNumber()
                ),
                loanEntity.getLoanDate().toString(),
                loanEntity.getReturnDate().toString(),
                loanEntity.isReturned()

            )).toList();
    }

    @Override
    public Optional<Loan> findById(Long loanId) {
        return jpaLoanRepository.findById(loanId)
            .map(loanEntity -> new Loan(loanEntity.getBooks().stream().map(
                bookEntity -> new Book(
                    bookEntity.getId(), 
                        bookEntity.getTitle(), 
                        bookEntity.getAuthor(), 
                        bookEntity.getCategory(), 
                        bookEntity.getStock()
                )).toList(),
                new User(
                    loanEntity.getUser().getId(),
                    loanEntity.getUser().getName(),
                    loanEntity.getUser().getEmail(),
                    loanEntity.getUser().getPhoneNumber()
                ), 
                loanEntity.getLoanDate().toString(), 
                loanEntity.getReturnDate().toString(), 
                loanEntity.isReturned()
            )
        );
    }

    @Override
    public List<Loan> findByUserId(Long userId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByUserId'");
    }

    @Override
    public List<Loan> findByBookId(Long bookId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByBookId'");
    }

    }
