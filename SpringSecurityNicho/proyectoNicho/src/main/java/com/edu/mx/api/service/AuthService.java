package com.edu.mx.api.service;


import com.edu.mx.api.dto.AuthResponse;
import com.edu.mx.api.dto.LoginRequest;
import com.edu.mx.api.dto.RegisterRequest;
import com.edu.mx.api.entity.Persona;
import com.edu.mx.api.entity.Role;
import com.edu.mx.api.entity.User;
import com.edu.mx.api.repository.PersonaRepository;
import com.edu.mx.api.repository.UserRepository;
import com.edu.mx.api.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

// service/AuthService.java
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PersonaRepository personaRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;

    public AuthResponse login(LoginRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword())
        );
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow();
        return new AuthResponse(jwtUtil.generateToken(user));
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El usuario ya existe");
        }

        // 1. Crear User
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ROLE_USER)
                .build();
        userRepository.save(user);

        // 2. Crear Persona vinculada
        Persona persona = Persona.builder()
                .nombre(request.getNombre())
                .apellidoPaterno(request.getApellidoPaterno())
                .apellidoMaterno(request.getApellidoMaterno())
                .curp(request.getCurp())
                .fechaNacimiento(request.getFechaNacimiento())
                .telefono(request.getTelefono())
                .user(user)
                .build();
        personaRepository.save(persona);

        return new AuthResponse(jwtUtil.generateToken(user));
    }
}
