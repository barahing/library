package com.hexagonal.library.infraestructure.persistence.adapter;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.hexagonal.library.domain.model.User;
import com.hexagonal.library.domain.ports.out.IUserRepositoryPort;
import com.hexagonal.library.infraestructure.persistence.entity.BookEntity;
import com.hexagonal.library.infraestructure.persistence.entity.LoanEntity;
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
        // Convertir lista de loans dominio a entidades con sus libros
        List<LoanEntity> loanEntities = user.getLoans() == null ? List.of() :
                user.getLoans().stream()
                        .map(loan -> new LoanEntity(
                                loan.getId(),
                                null, // Evita referencia circular para usuario en LoanEntity
                                loan.getBooks().stream()
                                        .map(book -> new BookEntity(
                                                book.getId(),
                                                book.getTitle(),
                                                book.getAuthor(),
                                                book.getCategory(),
                                                book.getStock()
                                        )).collect(Collectors.toList()),
                                loan.getLoanDate(),
                                loan.getReturnDate(),
                                loan.isReturned()
                        )).collect(Collectors.toList());

        // Construir entidad de usuario con loans convertidos
        UserEntity userEntity = new UserEntity(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhoneNumber(),
                loanEntities
        );

        // Guardar usuario y lista de loans en cascada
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

        List<LoanEntity> loanEntities = user.getLoans() == null ? List.of() :
                user.getLoans().stream()
                        .map(loan -> new LoanEntity(
                                loan.getId(),
                                null,
                                loan.getBooks().stream()
                                        .map(book -> new BookEntity(
                                                book.getId(),
                                                book.getTitle(),
                                                book.getAuthor(),
                                                book.getCategory(),
                                                book.getStock()
                                        )).collect(Collectors.toList()),
                                loan.getLoanDate(),
                                loan.getReturnDate(),
                                false
                        )).collect(Collectors.toList());

        UserEntity userEntity = new UserEntity(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhoneNumber(),
                loanEntities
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
