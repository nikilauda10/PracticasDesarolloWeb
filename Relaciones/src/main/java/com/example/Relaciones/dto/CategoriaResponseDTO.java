package com.example.Relaciones.dto;

import java.util.List;

public record CategoriaResponseDTO(
        Long id, String nombre, String descripcion,
        List<ProductoSimpleDTO> productos) {

}
