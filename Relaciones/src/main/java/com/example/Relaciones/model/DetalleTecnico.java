package com.example.Relaciones.model;

import jakarta.persistence.*;

@Entity
@Table(name = "detalles_tecnicos")
public class DetalleTecnico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String especificaciones;
    private String garantia;
    private String fabricante;

    @OneToOne(mappedBy = "detalle")
    private Producto producto;

    public DetalleTecnico(String garantia, String fabricante, String especificaciones) {
        this.garantia = garantia;
        this.fabricante = fabricante;
        this.especificaciones = especificaciones;
    }

    public DetalleTecnico() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEspecificaciones() {
        return especificaciones;
    }

    public void setEspecificaciones(String especificaciones) {
        this.especificaciones = especificaciones;
    }

    public String getGarantia() {
        return garantia;
    }

    public void setGarantia(String garantia) {
        this.garantia = garantia;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
}