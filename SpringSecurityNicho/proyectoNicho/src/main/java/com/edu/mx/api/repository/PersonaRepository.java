package com.edu.mx.api.repository;

import com.edu.mx.api.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {

    Optional<Persona> findByUserId(Long userId);

    Optional<Persona> findByCurp(String curp);
}