package com.hexagonal.library.application.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hexagonal.library.domain.model.Book;
import com.hexagonal.library.domain.ports.in.IBookUseCase;
import com.hexagonal.library.domain.ports.out.IBookRepositoryPort;

@Service
public class BookService implements IBookUseCase {
    private final IBookRepositoryPort bookRepository; 

    public BookService(IBookRepositoryPort bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public void removeBook(Long bookId) {
        bookRepository.delete(bookId);
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Optional<Book> bookToModify = bookRepository.findById(id);
        if (bookToModify.isPresent()) {
            Book toUpdateBook = bookToModify.get();
            toUpdateBook.setTitle(book.getTitle());
            toUpdateBook.setAuthor(book.getAuthor());
            toUpdateBook.setCategory(book.getCategory());
            toUpdateBook.setStock(book.getStock());
            return bookRepository.save(toUpdateBook);
        } else {
            throw new IllegalArgumentException("Book not found");
        }       
    }

    @Override
    public List<Book> listBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> getBookDetails(Long bookId) {
        return bookRepository.findById(bookId);
    }

}
