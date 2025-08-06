package com.hexagonal.library.domain.ports.out;

import java.util.List;
import java.util.Optional;

import com.hexagonal.library.domain.model.User;

public interface IUserRepositoryPort {
    User save(User user);
    void delete(Long userId);
    void update(User user);
    List<User> findAll();
    Optional<User> findById(Long userId);
}
