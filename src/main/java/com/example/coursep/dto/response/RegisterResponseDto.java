package com.example.coursep.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class RegisterResponseDto {
    private String username;
    private String password;
    private List<String> roles;
}
