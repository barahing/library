package com.hexagonal.library.domain.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private List<Loan> loans;

    public User(Long id, String name, String email, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.loans = new ArrayList<>(); // Initialize loans list
    }

    public User() {
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public List<Loan> getLoans() {
        return this.loans;
    }
    public void setLoans(Loan loan, String loanDate, String returnDate) {
        if (this.loans == null) {
            this.loans = new ArrayList<>();
        }
        this.loans.add(loan);
    }
}
