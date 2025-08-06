package com.hexagonal.library.infraestructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexagonal.library.infraestructure.persistence.entity.BookEntity;

public interface IJpaBookRepository extends JpaRepository<BookEntity, Long> {
    
}
