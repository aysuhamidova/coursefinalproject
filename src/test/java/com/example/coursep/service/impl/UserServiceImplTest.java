package com.example.coursep.service.impl;

import com.example.coursep.dto.request.LoginRequestDto;
import com.example.coursep.dto.request.RegisterRequestDto;
import com.example.coursep.dto.response.LoginResponseDto;
import com.example.coursep.dto.response.RegisterResponseDto;
import com.example.coursep.entity.User;
import com.example.coursep.enums.Roles;
import com.example.coursep.mapper.UserMapper;
import com.example.coursep.repository.UserRepository;
import com.example.coursep.security.jwt.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @Mock
    private UserMapper userMapper;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private UserServiceImpl userServiceImpl;

    private RegisterRequestDto registerRequestDto;
    private RegisterResponseDto registerResponseDto;
    private LoginRequestDto loginRequestDto;
    private LoginResponseDto loginResponseDto;
    private User user;

    @BeforeEach
    void setUp() {
        registerRequestDto = new RegisterRequestDto();
        registerRequestDto.setUsername("aysu");
        registerRequestDto.setPassword("12345");

        user = new User();
        user.setId(1);
        user.setUsername("aysu");
        user.setPassword("encodedPassword");
        user.setRoles(Set.of(Roles.USER));

        registerResponseDto = new RegisterResponseDto();
        registerResponseDto.setUsername("aysu");

        loginRequestDto = new LoginRequestDto();
        loginRequestDto.setUsername("aysu");
        loginRequestDto.setPassword("12345");

        loginResponseDto = new LoginResponseDto("jwtToken", "Bearer", List.of("USER"), "aysu");
    }

    @Test
    void registerUserSuccessTest() {
        when(userRepository.existsByUsername("aysu")).thenReturn(false);
        when(userMapper.mapToUser(registerRequestDto)).thenReturn(user);
        when(passwordEncoder.encode("12345")).thenReturn("encodedPassword");
        when(userMapper.mapToRegisterResponseDto(user)).thenReturn(registerResponseDto);

        RegisterResponseDto result = userServiceImpl.registerUser(registerRequestDto);

        assertNotNull(result);
        assertEquals("aysu", result.getUsername());

        verify(userRepository).existsByUsername("aysu");
        verify(userRepository).save(user);
    }

    @Test
    void registerUserUsernameExistsTest() {
        when(userRepository.existsByUsername("aysu")).thenReturn(true);

        Exception exception = assertThrows(RuntimeException.class, () ->
                userServiceImpl.registerUser(registerRequestDto));

        assertEquals("Username exist", exception.getMessage());
        verify(userRepository, never()).save(any());
    }

    @Test
    void loginUserSuccessTest() {
        Authentication authentication = mock(Authentication.class);
        when(authentication.isAuthenticated()).thenReturn(true);
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);
        when(userRepository.findByUsername("aysu")).thenReturn(Optional.of(user));
        when(jwtService.generateToken("aysu")).thenReturn("jwtToken");

        LoginResponseDto result = userServiceImpl.loginUser(loginRequestDto);

        assertNotNull(result);
        assertEquals("jwtToken", result.getAccessToken());

        verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(jwtService).generateToken("aysu");
    }

    @Test
    void loginUserAuthenticationFailedTest() {
        Authentication authentication = mock(Authentication.class);
        when(authentication.isAuthenticated()).thenReturn(false);
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);

        Exception exception = assertThrows(RuntimeException.class, () ->
                userServiceImpl.loginUser(loginRequestDto));

        assertEquals("Authentication failed", exception.getMessage());
    }
}
