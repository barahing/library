package com.hexagonal.library.infraestructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexagonal.library.infraestructure.persistence.entity.UserEntity;

public interface IJpaUserRepository extends JpaRepository<UserEntity, Long> {
    
    
}
