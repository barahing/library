package com.hexagonal.library.infraestructure.web.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexagonal.library.application.services.LoanService;
import com.hexagonal.library.domain.model.Loan;
import com.hexagonal.library.infraestructure.persistence.mapper.ILoanMapper;
import com.hexagonal.library.infraestructure.web.dto.LoanRequestDto;
import com.hexagonal.library.infraestructure.web.dto.LoanResponseDto;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {
    private final LoanService loanService;
    private final ILoanMapper loanMapper;

    @GetMapping
    public ResponseEntity<List<LoanResponseDto>> getAllLoans() {
        return ResponseEntity.ok(loanMapper.toResponseDtoList(loanService.listLoans()));
    }

    @PostMapping()
    public ResponseEntity<LoanResponseDto> createLoan(@RequestBody LoanRequestDto newLoanRequestDto) {
    Loan loanCreated = loanService.addLoan(
        newLoanRequestDto.getUserId(),
        newLoanRequestDto.getBooks()
    );
    return ResponseEntity.ok(loanMapper.toResponseDto(loanCreated));
    }

    @PostMapping("/return/{loanId}")
    public ResponseEntity<String> returnLoan(@PathVariable Long loanId) {
        loanService.returnLoan(loanId);
        return ResponseEntity.ok("El préstamo con Id: "  + loanId + " ha sido devuelto correctamente");
    }
}
