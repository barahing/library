package com.hexagonal.library.domain.ports.in;

import java.util.List;
import java.util.Optional;

import com.hexagonal.library.domain.model.Loan;
import com.hexagonal.library.domain.model.User;

public interface IUserUseCase {

    User addUser(User user);
    void removeUser(Long userId);
    User updateUser(Long userId, User user);    
    List<User> listUsers();
    Optional<User> getUserDetails(Long userId);
    //void addLoanToUser(Long userId, Loan loan, String loanDate, String returnDate);
}
