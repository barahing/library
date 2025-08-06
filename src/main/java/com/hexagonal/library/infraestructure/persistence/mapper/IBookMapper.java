package com.hexagonal.library.infraestructure.persistence.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.hexagonal.library.domain.model.Book;
import com.hexagonal.library.infraestructure.persistence.entity.BookEntity;
import com.hexagonal.library.infraestructure.web.dto.BookRequestDto;
import com.hexagonal.library.infraestructure.web.dto.BookResponseDto;

@Mapper(componentModel = "spring")
public interface IBookMapper {

    // Domain <-> Entity
    Book toDomain(BookEntity bookEntity);
    BookEntity toEntity(Book book);

    // Domain <-> DTO
    Book toDomain(BookRequestDto bookRequestDto);
    BookResponseDto toResponseDto (Book book);
    List<BookResponseDto> toResponseDtoList(List<Book> books);
}
