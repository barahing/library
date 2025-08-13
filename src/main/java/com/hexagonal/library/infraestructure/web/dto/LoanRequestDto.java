package com.hexagonal.library.infraestructure.web.dto;

import java.util.List;

import com.hexagonal.library.domain.model.User;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanRequestDto {
    
    @NotNull (message = "Books are mandatory")
    private List<Long> books;
    @NotNull (message = "User is mandatory")
    private Long userId;
    @Size(min = 10, max = 10, message = "Loan date must be in the format DD-MM-YYYY")
    private String loanDate;
    private String returnDate;
    @NotNull(message = "Return status is mandatory")
    private boolean isReturned;
}
