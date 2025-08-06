package com.hexagonal.library.infraestructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.hexagonal.library.domain.model.Book;
import com.hexagonal.library.domain.ports.out.IBookRepositoryPort;
import com.hexagonal.library.infraestructure.persistence.entity.BookEntity;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaBookRepository;
import com.hexagonal.library.infraestructure.persistence.mapper.IBookMapper;

@Repository
public class BookRepositoryAdapter implements IBookRepositoryPort{
    private final IJpaBookRepository jpaBookRepository;
    private final IBookMapper bookMapper;

    public BookRepositoryAdapter(IJpaBookRepository jpaBookRepository, IBookMapper bookMapper) {
        this.jpaBookRepository = jpaBookRepository;
        this.bookMapper = bookMapper;
    }

    @Override
    public Book save(Book book) {
        BookEntity bookEntity = bookMapper.toEntity(book);
        BookEntity savedEntity = jpaBookRepository.save(bookEntity);
        return bookMapper.toDomain(savedEntity);
    }

    @Override
    public void delete(Long bookId) {
        jpaBookRepository.deleteById(bookId);
    }

    @Override
    public List<Book> findAll() {
        List<BookEntity> bookEntities = jpaBookRepository.findAll();
        return bookEntities.stream()
            .map(entity -> new Book(
                entity.getId(),
                entity.getTitle(),
                entity.getAuthor(),
                entity.getCategory(),
                entity.getStock()))
            .toList();
    }

    @Override
    public Optional<Book> findById(Long bookId) {
        return jpaBookRepository.findById(bookId)
            .map(entity -> new Book(
                entity.getId(),
                entity.getTitle(),
                entity.getAuthor(),
                entity.getCategory(),
                entity.getStock()));
    }


}
