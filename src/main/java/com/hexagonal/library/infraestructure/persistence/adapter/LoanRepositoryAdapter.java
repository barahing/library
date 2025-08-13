package com.hexagonal.library.infraestructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.hexagonal.library.domain.model.Loan;
import com.hexagonal.library.domain.ports.out.ILoanRepositoryPort;
import com.hexagonal.library.infraestructure.persistence.entity.LoanEntity;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaBookRepository;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaLoanRepository;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaUserRepository;
import com.hexagonal.library.infraestructure.persistence.mapper.ILoanMapper;


@Repository
public class LoanRepositoryAdapter implements ILoanRepositoryPort {
    private final IJpaLoanRepository jpaLoanRepository;
    private final IJpaUserRepository jpaUserRepository;
    private final IJpaBookRepository jpaBookRepository;
    private final ILoanMapper loanMapper;

    public LoanRepositoryAdapter(IJpaLoanRepository jpaLoanRepository, IJpaUserRepository jpaUserRepository, IJpaBookRepository jpaBookRepository, ILoanMapper loanMapper) {
        this.jpaLoanRepository = jpaLoanRepository;
        this.jpaUserRepository = jpaUserRepository;
        this.jpaBookRepository = jpaBookRepository;
        this.loanMapper = loanMapper;
    }

    @Override
    public Loan save(Loan loan) {
        LoanEntity loanEntity = loanMapper.toEntity(loan);
        LoanEntity savedLoan = jpaLoanRepository.save(loanEntity);
        return loanMapper.toDomain(savedLoan);
    }

    @Override
    public void delete(Long loanId) {
        jpaLoanRepository.deleteById(loanId);
    }

    @Override
    public List<Loan> findAll() {
       return jpaLoanRepository.findAll().stream()
            .map(loanMapper::toDomain)
            .toList(); 
    }

    @Override
    public Optional<Loan> findById(Long loanId) {
        LoanEntity loanEntity = jpaLoanRepository.findById(loanId).orElse(null);
        if (loanEntity == null) {
            return Optional.empty();
        }
        return Optional.of(loanMapper.toDomain(loanEntity));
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
