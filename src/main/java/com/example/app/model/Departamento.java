package com.example.app.model;

import jakarta.persistence.*;

@Entity
public class Departamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numero;
    private String ubicacion;
    private Double precio;
    private String estado; // DISPONIBLE, SEPARADO, VENDIDO
    private String dormitorio; // Ej: "1 dormitorio", "2 dormitorios", "Dúplex", etc.
    private String tipo; // Flat, Dúplex, Penthouse, Estudio, Loft, etc.

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getDormitorio() { return dormitorio; }
    public void setDormitorio(String dormitorio) { this.dormitorio = dormitorio; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
