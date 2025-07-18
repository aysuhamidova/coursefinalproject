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
import com.example.coursep.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserMapper userMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public RegisterResponseDto registerUser(RegisterRequestDto registerRequestDto) {
        log.info("RegisterRequestDto: " + registerRequestDto.getUsername());
        if(userRepository.existsByUsername(registerRequestDto.getUsername())){
            throw new RuntimeException("Username exist");
        }

        User user =userMapper.mapToUser(registerRequestDto);
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));

        if(user.getRoles()==null || user.getRoles().isEmpty()){
            user.setRoles(Set.of(Roles.USER));
        }

        userRepository.save(user);

        return userMapper.mapToRegisterResponseDto(user);
    }

    @Override
    public LoginResponseDto loginUser(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getUsername(),
                        loginRequestDto.getPassword()
                )
        );

        if(authentication.isAuthenticated()) {
            User user = userRepository.findByUsername(loginRequestDto.getUsername())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            String token = jwtService.generateToken(loginRequestDto.getUsername());
            List<String> roles = user.getRoles().stream()
                    .map(Roles::name)
                    .toList();

            return new LoginResponseDto(token,"Bearer",roles,user.getUsername());
        }
        throw new RuntimeException("Authentication failed");
    }
}
