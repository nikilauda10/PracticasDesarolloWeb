package com.example.Relaciones.dto;

public record ProductoRequestDTO(
        String nombre, Double precio, Integer stock, Long categoriaId) {

}
