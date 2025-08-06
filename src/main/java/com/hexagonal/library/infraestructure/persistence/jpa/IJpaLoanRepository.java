package com.hexagonal.library.infraestructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexagonal.library.infraestructure.persistence.entity.LoanEntity;

public interface IJpaLoanRepository extends JpaRepository<LoanEntity, Long> {
    

}
