package com.hexagonal.library.infraestructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.hexagonal.library.domain.model.User;
import com.hexagonal.library.domain.ports.out.IUserRepositoryPort;
import com.hexagonal.library.infraestructure.persistence.entity.UserEntity;
import com.hexagonal.library.infraestructure.persistence.jpa.IJpaUserRepository;

@Repository
public class UserRepositoryAdapter implements IUserRepositoryPort {
    private final IJpaUserRepository jpaUserRepository;

    public UserRepositoryAdapter(IJpaUserRepository jpaUserRepository) {
        this.jpaUserRepository = jpaUserRepository;
        
    }

    @Override
    public User save(User user) {

        UserEntity userEntity = new UserEntity(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhoneNumber()
        );

        UserEntity savedEntity = jpaUserRepository.save(userEntity);

        return new User(
                savedEntity.getId(),
                savedEntity.getName(),
                savedEntity.getEmail(),
                savedEntity.getPhoneNumber()
        );
    }


    @Override
    public void delete(Long userId) {
        jpaUserRepository.deleteById(userId);
    }

    @Override
    public void update(User user) {
        if (user.getId() == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }

        Optional<UserEntity> existing = jpaUserRepository.findById(user.getId());
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("User not found");
        }

        UserEntity userEntity = new UserEntity(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhoneNumber()
        );

        jpaUserRepository.save(userEntity);
    }

    @Override
    public List<User> findAll() {
        return jpaUserRepository.findAll().stream()
            .map(userEntity -> new User(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getEmail(),
                userEntity.getPhoneNumber()
            )).toList();
    }

    @Override
    public Optional<User> findById(Long userId) {
        return jpaUserRepository.findById(userId)
            .map(userEntity -> new User(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getEmail(),
                userEntity.getPhoneNumber()
            ));
    }


}
