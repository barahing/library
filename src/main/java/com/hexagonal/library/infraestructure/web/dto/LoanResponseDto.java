package com.hexagonal.library.infraestructure.web.dto;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanResponseDto {
    private Long id;
    @NotNull (message = "Books are mandatory")
    private List<BookResponseDto> books;
    @NotNull (message = "User is mandatory")
    private UserResponseDto user;
    private String loanDate;
    private String returnDate;
    private boolean isReturned;

}
