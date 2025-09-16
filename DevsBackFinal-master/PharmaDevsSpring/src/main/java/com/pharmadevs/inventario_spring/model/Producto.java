package com.pharmadevs.inventario_spring.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "producto")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="ID_Producto")
    private Integer idProducto;

    @Column(name ="Nombre")
    private String Nombre;

    @Column(name ="Descripción")
    private String Descripcion;

    @Column(name ="Unidad_Medida")
    private String UnidadMedida;

    @Column(name ="Categoría")
    private String Categoria;

    @Column(name ="Precio_Base")
    private Double Preciobase;

    @Column(name ="Imagen")
    private String Imagen;

    @Column(name ="Stock")
    private Integer Stock;

    public Producto() {
    }

    public Producto(Integer idProducto, String nombre, String descripcion, String unidadMedida, String categoria, Double preciobase, String imagen, Integer stock) {
        this.idProducto = idProducto;
        Nombre = nombre;
        Descripcion = descripcion;
        UnidadMedida = unidadMedida;
        Categoria = categoria;
        Preciobase = preciobase;
        Imagen = imagen;
        Stock = stock;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public String getUnidadMedida() {
        return UnidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        UnidadMedida = unidadMedida;
    }

    public String getCategoria() {
        return Categoria;
    }

    public void setCategoria(String categoria) {
        Categoria = categoria;
    }

    public Double getPreciobase() {
        return Preciobase;
    }

    public void setPreciobase(Double preciobase) {
        Preciobase = preciobase;
    }

    public String getImagen() {
        return Imagen;
    }

    public void setImagen(String imagen) {
        Imagen = imagen;
    }

    public Integer getStock() {
        return Stock;
    }

    public void setStock(Integer stock) {
        Stock = stock;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "idProducto=" + idProducto +
                ", Nombre='" + Nombre + '\'' +
                ", Descripcion='" + Descripcion + '\'' +
                ", UnidadMedida=" + UnidadMedida +
                ", Categoria='" + Categoria + '\'' +
                ", Preciobase=" + Preciobase +
                ", Imagen='" + Imagen + '\'' +
                ", Stock='" + Stock + '\'' +
                '}';
    }
}
