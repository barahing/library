package com.hexagonal.library.domain.ports.in;

import java.util.List;
import java.util.Optional;

import com.hexagonal.library.domain.model.Book;

public interface IBookUseCase {
    Book addBook(Book book);
    void removeBook(Long bookId);
    Book updateBook(Long id, Book book);
    List<Book> listBooks();
    Optional<Book> getBookDetails(Long bookId);

}
