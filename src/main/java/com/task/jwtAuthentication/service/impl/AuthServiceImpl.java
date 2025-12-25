package com.task.jwtAuthentication.service.impl;

import com.task.jwtAuthentication.dtos.request.LoginRequest;
import com.task.jwtAuthentication.dtos.request.RegisterRequest;
import com.task.jwtAuthentication.dtos.response.AuthResponse;
import com.task.jwtAuthentication.entity.User;
import com.task.jwtAuthentication.repository.UserRepository;
import com.task.jwtAuthentication.security.JwtService;
import com.task.jwtAuthentication.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthResponse register(RegisterRequest request){
        if(userRepository.existsByUsername(request.getUsername())){
            throw new RuntimeException("User already exists");
        }

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("User email already exists");
        }

        User user=User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .email(request.getEmail())
                .roles(Set.of("ROLE_USER"))
                .build();

        userRepository.save(user);

        String token=jwtService.generateToken(
                user.getUsername(),
                Map.of("roles",user.getRoles())
        );

        return new AuthResponse(token);
    }
    public AuthResponse login(LoginRequest request){
        User user=userRepository.findByUsername(request.getUsername())
                .orElseThrow(()-> new RuntimeException("Invalid username or password"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Invalid username or password");
        }
        String token = jwtService.generateToken(
                user.getUsername(),
                Map.of("roles", user.getRoles())
        );

        return new AuthResponse(token);
    }
}
