package com.example.Relaciones.config;

import com.example.Relaciones.model.Categoria;
import com.example.Relaciones.model.DetalleTecnico;
import com.example.Relaciones.model.Etiqueta;
import com.example.Relaciones.model.Producto;
import com.example.Relaciones.repository.CategoriaRepository;
import com.example.Relaciones.repository.EtiquetaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    private final CategoriaRepository categoriaRepo;
    private final EtiquetaRepository etiquetaRepo;

    public DataLoader(CategoriaRepository cr, EtiquetaRepository er) {
        this.categoriaRepo = cr; this.etiquetaRepo = er;
    }

    @Override
    public void run(String... args) {
        Categoria electronica = new Categoria("Electronica", "Gadgets y dispositivos");

        Producto laptop = new Producto("Laptop Pro", 15999.0, 10);
        laptop.setDetalle(new DetalleTecnico("Intel i7, 16GB RAM", "24 meses", "Dell"));
        electronica.addProducto(laptop);

        Producto audifonos = new Producto("Audifonos BT", 899.0, 25);
        audifonos.setDetalle(new DetalleTecnico("Bluetooth 5.0, 30h", "12 meses", "Sony"));
        electronica.addProducto(audifonos);

        categoriaRepo.save(electronica);
        categoriaRepo.save(new Categoria("Ropa", "Prendas de vestir"));

        etiquetaRepo.save(new Etiqueta("nuevo"));
        etiquetaRepo.save(new Etiqueta("oferta"));
        etiquetaRepo.save(new Etiqueta("destacado"));

        System.out.println("Datos de prueba cargados");
    }
}
