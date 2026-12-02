
package com.e_com.e_com.app.controller;

import com.e_com.e_com.app.dto.UserRequestDto;
import com.e_com.e_com.app.dto.UserResponseDto;
import com.e_com.e_com.app.service.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE USER
    @PostMapping("users")
    public ResponseEntity<UserResponseDto> createUser(
            @RequestBody UserRequestDto userDto) {

        UserResponseDto createdUser = userService.createUser(userDto);

        return new ResponseEntity<>(
                createdUser, HttpStatus.CREATED);
    }

    // GET ALL USERS
    @GetMapping("users")
    public ResponseEntity<List<UserResponseDto>> getUsers() {

        return ResponseEntity.ok(userService.getAllUsers());
    }

    // GET USER BY ID
    @GetMapping("users/{id}")
    public ResponseEntity<UserResponseDto> getUserById(
            @PathVariable Long id) {

        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // UPDATE USER
    @PutMapping("users/{id}")
    public ResponseEntity<UserResponseDto> updateUser(
            @PathVariable Long id,
            @RequestBody UserRequestDto userDto) {

        return userService.updateUser(id, userDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE USER
    @DeleteMapping("users/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id) {

        boolean deleted = userService.deleteUser(id);

        if (deleted) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
