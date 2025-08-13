package com.hexagonal.library.infraestructure.persistence.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.hexagonal.library.domain.model.User;
import com.hexagonal.library.infraestructure.persistence.entity.BookEntity;
import com.hexagonal.library.infraestructure.persistence.entity.UserEntity;
import com.hexagonal.library.infraestructure.web.dto.UserRequestDto;
import com.hexagonal.library.infraestructure.web.dto.UserResponseDto;

@Mapper(componentModel = "spring")
public interface IUserMapper {

    // Domain <-> Entity
    User toDomain(UserEntity userEntity);
    UserEntity toEntity(User user);

    // Domain <-> DTO
    User toDomain(UserRequestDto userRequestDto);
    UserResponseDto toResponseDto(User user);
    List<UserResponseDto> toResponseDtoList(List<User> users);

    // 👇 Métodos auxiliares para mapear Loans
    default Long map(UserEntity userEntity) {
        return userEntity.getId();
    }

    default List<Long> map(List<BookEntity> books) {
        return books.stream().map(BookEntity::getId).toList();
    }
}
