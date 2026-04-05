package com.example.Relaciones.service;

import com.example.Relaciones.dto.ProductoRequestDTO;
import com.example.Relaciones.dto.ProductoResponseDTO;
import com.example.Relaciones.model.Categoria;
import com.example.Relaciones.model.Etiqueta;
import com.example.Relaciones.model.Producto;
import com.example.Relaciones.repository.CategoriaRepository;
import com.example.Relaciones.repository.EtiquetaRepository;
import com.example.Relaciones.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;
    private final EtiquetaRepository etiquetaRepo;

    public ProductoService(ProductoRepository pr, CategoriaRepository cr, EtiquetaRepository er) {
        this.productoRepo = pr; this.categoriaRepo = cr; this.etiquetaRepo = er;
    }

    @Transactional
    public ProductoResponseDTO crear(ProductoRequestDTO dto) {
        Categoria cat = categoriaRepo.findById(dto.categoriaId())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
        Producto p = new Producto(dto.nombre(), dto.precio(), dto.stock());
        cat.addProducto(p);
        Producto guardado = productoRepo.save(p);
        return new ProductoResponseDTO(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getPrecio(),
                guardado.getStock(),
                guardado.getCategoria().getNombre(),
                List.of()
        );
    }

    @Transactional
    public ProductoResponseDTO asignarEtiqueta(Long productoId, Long etiquetaId) {
        Producto p = productoRepo.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        Etiqueta e = etiquetaRepo.findById(etiquetaId)
                .orElseThrow(() -> new RuntimeException("Etiqueta no encontrada"));
        p.getEtiquetas().add(e);
        Producto guardado = productoRepo.save(p);
        return new ProductoResponseDTO(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getPrecio(),
                guardado.getStock(),
                guardado.getCategoria().getNombre(),
                List.of()
        );
    }

    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> listar() {
        return productoRepo.findAll().stream().map(p -> new ProductoResponseDTO(
                p.getId(), p.getNombre(), p.getPrecio(), p.getStock(),
                p.getCategoria() != null ? p.getCategoria().getNombre() : null,
                p.getEtiquetas().stream().map(Etiqueta::getNombre).toList()
        )).toList();
    }
}
