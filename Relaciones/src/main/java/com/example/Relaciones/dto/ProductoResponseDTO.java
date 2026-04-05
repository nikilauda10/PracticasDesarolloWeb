package com.example.Relaciones.dto;

import java.util.List;

public record ProductoResponseDTO(
        Long id, String nombre, Double precio, Integer stock,
        String categoriaNombre, List<String> etiquetas) {


}
