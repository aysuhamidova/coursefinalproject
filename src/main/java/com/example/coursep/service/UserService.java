package com.example.coursep.service;

import com.example.coursep.dto.request.LoginRequestDto;
import com.example.coursep.dto.request.RegisterRequestDto;
import com.example.coursep.dto.response.LoginResponseDto;
import com.example.coursep.dto.response.RegisterResponseDto;

public interface UserService {
    RegisterResponseDto registerUser(RegisterRequestDto registerRequestDto);
    LoginResponseDto loginUser(LoginRequestDto loginRequestDto);
}
