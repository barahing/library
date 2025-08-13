package com.hexagonal.library.infraestructure.persistence.resolver;

import org.springframework.stereotype.Component;

import com.hexagonal.library.infraestructure.persistence.entity.UserEntity;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaUserRepository;

@Component
public class UserEntityResolver {

    private final IJpaUserRepository userRepository;

    public UserEntityResolver(IJpaUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity resolve(Long userId) {
        return userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User with ID " + userId + " not found"));
    }
}

