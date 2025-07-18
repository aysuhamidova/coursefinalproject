package com.example.coursep.controller;

import com.example.coursep.dto.request.LoginRequestDto;
import com.example.coursep.dto.request.RegisterRequestDto;
import com.example.coursep.dto.response.LoginResponseDto;
import com.example.coursep.dto.response.RegisterResponseDto;
import com.example.coursep.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDto> registerUser (
            @Valid @RequestBody RegisterRequestDto registerRequestDto
    ) {
        RegisterResponseDto registerResponseDto = userService.registerUser(registerRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(registerResponseDto);
    }

    @PostMapping("/login")
        public ResponseEntity<LoginResponseDto> loginUser(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        LoginResponseDto loginResponseDto = userService.loginUser(loginRequestDto);
        return ResponseEntity.ok(loginResponseDto);
    }
}
