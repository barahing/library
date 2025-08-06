package com.hexagonal.library.domain.ports.out;

import java.util.List;
import java.util.Optional;

import com.hexagonal.library.domain.model.Book;

public interface IBookRepositoryPort {
    Book save(Book book);
    void delete(Long bookId);
    List<Book> findAll();
    Optional<Book> findById(Long bookId);
}
