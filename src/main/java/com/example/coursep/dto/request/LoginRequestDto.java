package com.example.coursep.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequestDto {
    @NotBlank(message = "username can not be empty null")
    private String username;

    @NotBlank(message = "password can not be empty null")
    private String password;
}
