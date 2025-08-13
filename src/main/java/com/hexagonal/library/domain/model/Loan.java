package com.hexagonal.library.domain.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor  
@AllArgsConstructor
public class Loan {
    private Long id;
    private List<Long> books;
    private Long user;
    private String loanDate;
    private String returnDate;
    private boolean isReturned;

    public List<Long>getBookIds() {
        return books;
    }
    
}
