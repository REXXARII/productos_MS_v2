package com.example.demo.model; // O tu paquete correspondiente

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(length = 255)
    private String descripcion;

    @Column(length = 255)
    private String imagen;

    // --- NUEVAS VARIABLES (Ponlas aquí arriba junto a las otras) ---
    @Column(length = 100)
    private String artista;

    @Column(length = 50)
    private String genero;

    // --- CONSTRUCTOR VACÍO (Obligatorio para JPA) ---
    public Producto() { }

    // --- CONSTRUCTOR COMPLETO (Actualizado manual) ---
    public Producto(Long id, String nombre, BigDecimal precio, String descripcion, String imagen, String artista, String genero) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion; // <--- Agregado
        this.imagen = imagen; // <--- Agregado
        this.artista = artista; // <--- Agregado
        this.genero = genero;   // <--- Agregado
    }

    // --- GETTERS Y SETTERS (Todos abajo) ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    // Los nuevos:
    public String getArtista() { return artista; }
    public void setArtista(String artista) { this.artista = artista; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}

