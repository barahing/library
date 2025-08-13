// File: src/main/java/com/hexagonal/library/infraestructure/persistence/mapper/ILoanMapper.java
package com.hexagonal.library.infraestructure.persistence.mapper;

import com.hexagonal.library.domain.model.Loan;
import com.hexagonal.library.infraestructure.persistence.entity.BookEntity;
import com.hexagonal.library.infraestructure.persistence.entity.LoanEntity;
import com.hexagonal.library.infraestructure.persistence.entity.UserEntity;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaBookRepository;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaUserRepository;
import com.hexagonal.library.infraestructure.web.dto.BookResponseDto;
import com.hexagonal.library.infraestructure.web.dto.LoanRequestDto;
import com.hexagonal.library.infraestructure.web.dto.LoanResponseDto;
import com.hexagonal.library.infraestructure.web.dto.UserResponseDto;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ILoanMapper {

    private final IJpaUserRepository userJpaRepository;
    private final IJpaBookRepository bookJpaRepository;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public ILoanMapper(IJpaUserRepository userJpaRepository, IJpaBookRepository bookJpaRepository) {
        this.userJpaRepository = userJpaRepository;
        this.bookJpaRepository = bookJpaRepository;
    }

    /**
     * Convierte dominio -> entidad
     * - Si loan.getId() != null, lo seteamos (útil para updates)
     * - Si loanDate es null, ponemos la fecha actual
     */
    public LoanEntity toEntity(Loan loan) {
        UserEntity user = userJpaRepository.findById(loan.getUser()).orElseThrow();
        List<BookEntity> books = loan.getBookIds().stream()
                .map(id -> bookJpaRepository.findById(id).orElseThrow())
                .collect(Collectors.toList());

        LoanEntity entity = new LoanEntity();
        if (loan.getId() != null) {
            entity.setId(loan.getId());
        }
        entity.setUser(user);
        entity.setBooks(books);

        String loanDate = (loan.getLoanDate() == null || loan.getLoanDate().isBlank())
                ? LocalDate.now().format(formatter)
                : loan.getLoanDate();
        entity.setLoanDate(loanDate);

        entity.setReturnDate(loan.getReturnDate());
        entity.setReturned(loan.isReturned());

        return entity;
    }

    /**
     * Convierte entidad -> dominio
     * (Aquí estaba el bug: devolvías id y fechas como null)
     */
    public Loan toDomain(LoanEntity entity) {
        List<Long> bookIds = Optional.ofNullable(entity.getBooks()).orElse(List.of()).stream()
                .map(BookEntity::getId)
                .collect(Collectors.toList());

        Long userId = entity.getUser() != null ? entity.getUser().getId() : null;

        return new Loan(
                entity.getId(),
                bookIds,
                userId,
                entity.getLoanDate(),
                entity.getReturnDate(),
                entity.isReturned()
        );
    }

    /**
     * Convierte DTO request -> dominio (sin cambios funcionales importantes)
     */
    public Loan toDomain(LoanRequestDto loanDto) {
        String loanDate = loanDto.getLoanDate() != null && !loanDto.getLoanDate().isBlank()
                ? loanDto.getLoanDate()
                : LocalDate.now().format(formatter);

        return new Loan(
                null,
                loanDto.getBooks(),
                loanDto.getUserId(),
                loanDate,
                loanDto.getReturnDate(),
                loanDto.isReturned()
        );
    }

    /**
     * Convierte dominio -> DTO response
     * - Seteamos id
     * - Intentamos poblar datos del usuario (si existe)
     */
    public LoanResponseDto toResponseDto(Loan loan) {
        LoanResponseDto loanDto = new LoanResponseDto();
        loanDto.setId(loan.getId());

        List<BookResponseDto> bookDtos = loan.getBookIds().stream()
                .map(bookId -> {
                    var bookEntity = bookJpaRepository.findById(bookId)
                            .orElseThrow(() -> new RuntimeException("Book not found with ID: " + bookId));
                    return new BookResponseDto(bookEntity.getId(), bookEntity.getTitle(), bookEntity.getAuthor(), bookEntity.getCategory(), bookEntity.getStock());
                })
                .collect(Collectors.toList());

        loanDto.setBooks(bookDtos);

        UserResponseDto userDto = userJpaRepository.findById(loan.getUser())
                .map(u -> new UserResponseDto(u.getId(), u.getName(), u.getEmail(), u.getPhoneNumber()))
                .orElse(new UserResponseDto(loan.getUser(), null, null, null));
        loanDto.setUser(userDto);

        loanDto.setLoanDate(loan.getLoanDate());
        loanDto.setReturnDate(loan.getReturnDate());
        loanDto.setReturned(loan.isReturned());

        return loanDto;
    }

    public List<LoanResponseDto> toResponseDtoList(List<Loan> loans) {
        return loans.stream().map(this::toResponseDto).collect(Collectors.toList());
    }
}
