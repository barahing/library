package com.hexagonal.library.infraestructure.web.controller;

import org.springframework.web.bind.annotation.RestController;

import com.hexagonal.library.application.services.BookService;
import com.hexagonal.library.domain.model.Book;
import com.hexagonal.library.infraestructure.persistence.entity.BookEntity;
import com.hexagonal.library.infraestructure.persistence.mapper.IBookMapper;
import com.hexagonal.library.infraestructure.web.dto.BookResponseDto;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final IBookMapper bookMapper;

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> listBooks() {
        return ResponseEntity.ok(bookMapper.toResponseDtoList(bookService.listBooks()));
    }
    
    @PostMapping
    public ResponseEntity<BookResponseDto> createBook(@RequestBody BookEntity book) {
        Book newBook = bookMapper.toDomain(book);
        return ResponseEntity.ok(bookMapper.toResponseDto(bookService.addBook(newBook)));
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long bookId) {
        return ResponseEntity.ok(bookMapper.toResponseDto(bookService.getBookDetails(bookId)
            .orElseThrow(() -> new IllegalArgumentException("Book not found"))));
    }

    @PutMapping("/{bookId}")
    public ResponseEntity<BookResponseDto> updateBook(@PathVariable Long bookId, @RequestBody BookEntity book) {
        Book toUpdateBook = bookMapper.toDomain(book);
        return ResponseEntity.ok(bookMapper.toResponseDto(bookService.updateBook(bookId, toUpdateBook)));
    }   

    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long bookId) {
        bookService.removeBook(bookId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
