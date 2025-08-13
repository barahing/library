package com.hexagonal.library.infraestructure.persistence.resolver;

import java.util.List;

import org.springframework.stereotype.Component;

import com.hexagonal.library.infraestructure.persistence.entity.BookEntity;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaBookRepository;

@Component
public class BookEntityResolver {
    private final IJpaBookRepository bookRepository;

    public BookEntityResolver(IJpaBookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookEntity> map(List<Long> bookIds) {
        return bookIds.stream()
            .map(id -> bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with ID: " + id)))
            .toList();
    }
}

