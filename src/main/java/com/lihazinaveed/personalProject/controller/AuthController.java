package com.lihazinaveed.personalProject.controller;

import com.lihazinaveed.personalProject.DTO.RegisterRequestDTO;
import com.lihazinaveed.personalProject.DTO.UserDTO;
import com.lihazinaveed.personalProject.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> createNewUser(@RequestBody RegisterRequestDTO registerRequestDTO){
        UserDTO createdUser = userService.createUser(
                registerRequestDTO
        );
        return ResponseEntity.status(
                HttpStatus.CREATED
        ).body("User registered");
    }
}
