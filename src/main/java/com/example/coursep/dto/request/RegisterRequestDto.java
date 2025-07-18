package com.example.coursep.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class RegisterRequestDto {
    @NotBlank(message = "username can not be empty null")
    private String username;

    @NotBlank(message = "password can not be empty null")
    private String password;

    private List<String> roles;
}
