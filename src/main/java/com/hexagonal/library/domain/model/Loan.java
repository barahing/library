package com.hexagonal.library.domain.model;

import java.util.List;

public class Loan {
    private Long id;
    private List<Book> books;
    private User user;
    private String loanDate;
    private String returnDate;
    private boolean isReturned;

    public Loan(List<Book> books, User user, String loanDate, String returnDate, boolean isReturned) {
        this.books = books;
        this.user = user;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
        this.isReturned = isReturned; 
    }

    public Loan() {
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(String loanDate) {
        this.loanDate = loanDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return isReturned;
    }
    
    public void setReturned(boolean returned) {
        isReturned = returned;
    }
}
