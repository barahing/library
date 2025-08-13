package com.hexagonal.library.application.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hexagonal.library.domain.model.Loan;
import com.hexagonal.library.domain.model.User;
import com.hexagonal.library.domain.ports.in.IUserUseCase;
import com.hexagonal.library.domain.ports.out.IUserRepositoryPort;

@Service
public class UserService implements IUserUseCase {
    private final IUserRepositoryPort userRepository;

    public UserService(IUserRepositoryPort userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User addUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public void removeUser(Long userId) {
        userRepository.delete(userId);
    }

    @Override
    public User updateUser(Long userId, User user) {
        Optional<User> userToModify = userRepository.findById(userId);
        if (userToModify.isPresent()) {
            User toUpdateUser = userToModify.get();
            toUpdateUser.setName(user.getName());
            toUpdateUser.setEmail(user.getEmail());
            toUpdateUser.setPhoneNumber(user.getPhoneNumber());
            return userRepository.save(toUpdateUser);
        }
        else {
            throw new IllegalArgumentException("User not found");
        }
    }

    @Override
    public List<User> listUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserDetails(Long userId) {
        return userRepository.findById(userId);
    }

    /*@Override
    public void addLoanToUser(Long userId, Loan loan, String loanDate, String returnDate) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
        
        // Add loan to user's loans
        user.setLoans(loan, loanDate, returnDate);
        
        // Save the updated user
        userRepository.update(user);
    }*/

    
}
