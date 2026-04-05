package com.edu.mx.api.controller;

import com.edu.mx.api.entity.Persona;
import com.edu.mx.api.entity.User;
import com.edu.mx.api.repository.PersonaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
@RequiredArgsConstructor
public class PersonaController {

    private final PersonaRepository personaRepository;

    // Cualquier usuario autenticado puede ver su propio perfil
    @GetMapping("/me")
    public ResponseEntity<Persona> myProfile(
            @AuthenticationPrincipal User user) {
        return personaRepository
                .findByUserId(user.getId())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Solo ADMIN puede listar todos
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Persona> all() {
        return personaRepository.findAll();
    }
}
