package com.example.Relaciones.service;


import com.example.Relaciones.dto.CategoriaResponseDTO;
import com.example.Relaciones.dto.ProductoSimpleDTO;
import com.example.Relaciones.model.Categoria;
import com.example.Relaciones.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository repo;
    public CategoriaService(CategoriaRepository repo) { this.repo = repo; }

    @Transactional
    public Categoria crear(String nombre, String descripcion) {
        return repo.save(new Categoria(nombre, descripcion));
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponseDTO> listar() {
        return repo.findAll().stream().map(c -> new CategoriaResponseDTO(
                c.getId(), c.getNombre(), c.getDescripcion(),
                c.getProductos().stream()
                        .map(p -> new ProductoSimpleDTO(p.getId(), p.getNombre(), p.getPrecio(), p.getStock()))
                        .toList()
        )).toList();
    }
}