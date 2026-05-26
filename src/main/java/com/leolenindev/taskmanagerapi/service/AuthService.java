package com.leolenindev.taskmanagerapi.service;

import com.leolenindev.taskmanagerapi.dto.AuthResponse;
import com.leolenindev.taskmanagerapi.dto.UserRegisterRequest;
import com.leolenindev.taskmanagerapi.model.User;
import com.leolenindev.taskmanagerapi.repository.UserRepository;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, JwtService jwtService, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(UserRegisterRequest userRegisterRequest) {
        if(userRepository.findByEmail(userRegisterRequest.getEmail()).isPresent())
            throw new IllegalArgumentException("Email already registered");

        String encodedPassword = passwordEncoder.encode(userRegisterRequest.getPassword());

        var userRegister = new User();
        userRegister.setName(userRegisterRequest.getName());
        userRegister.setEmail(userRegisterRequest.getEmail());
        userRegister.setPassword(encodedPassword);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(jwtService.generateToken(userRepository.save(userRegister)));

        return authResponse;
    }

    public AuthResponse login(String email, String password) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(email, password);
        authenticationManager.authenticate(authenticationToken);

        User user = userRepository.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("User not found"));

        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(jwtService.generateToken(user));

        return authResponse;
    }

}