package com.example.Relaciones.controllers;


import com.example.Relaciones.dto.CategoriaResponseDTO;
import com.example.Relaciones.service.CategoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    private final CategoriaService service;
    public CategoriaController(CategoriaService s) { this.service = s; }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(service.crear(body.get("nombre"), body.get("descripcion")));
    }

    @GetMapping
    public List<CategoriaResponseDTO> listar() { return service.listar(); }
}
