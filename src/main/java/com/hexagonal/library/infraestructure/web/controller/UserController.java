package com.hexagonal.library.infraestructure.web.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexagonal.library.application.services.UserService;
import com.hexagonal.library.domain.model.User;
import com.hexagonal.library.infraestructure.persistence.mapper.IUserMapper;
import com.hexagonal.library.infraestructure.web.dto.UserRequestDto;
import com.hexagonal.library.infraestructure.web.dto.UserResponseDto;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;
    private final IUserMapper userMapper;

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        return ResponseEntity.ok(userMapper.toResponseDtoList(userService.listUsers()));
    }

    @PostMapping()
    public ResponseEntity<UserResponseDto> createUser(@RequestBody UserRequestDto userRequestDto) {
        User user = userMapper.toDomain(userRequestDto);
        return ResponseEntity.ok(userMapper.toResponseDto(userService.addUser(user)));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userMapper.toResponseDto(userService.getUserDetails(id)
            .orElseThrow(() -> new IllegalArgumentException("User not found"))));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id, @RequestBody UserRequestDto userRequestDto) {
        User user = userMapper.toDomain(userRequestDto);
        return ResponseEntity.ok(userMapper.toResponseDto(userService.updateUser(id, user)));
   }

   @DeleteMapping("/{id}")
   public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.removeUser(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
   }
}
