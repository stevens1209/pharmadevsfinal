package com.pharmadevs.inventario_spring.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Table(
        name = "carrito_item",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_carrito", "ID_Producto"})
)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class CarritoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_carrito_item")
    private Long idCarritoItem;

    @JsonBackReference
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_carrito")
    private Carrito carrito;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_Producto")
    private Producto producto;

    @Column(name = "cantidad")
    private Integer cantidad;

    @Column(name = "precio_unitario")
    private BigDecimal precioUnitario;

    @Column(name = "total")
    private BigDecimal total;

    // === Métodos de cálculo ===

    @PrePersist
    @PreUpdate
    public void jpaCalcTotal(){
        calcTotal();
    }

    public void calcTotal(){
        if(precioUnitario == null) precioUnitario = BigDecimal.ZERO;
        if (cantidad == null) cantidad = 0;
        total = precioUnitario.multiply(BigDecimal.valueOf(cantidad))
                .setScale(2, RoundingMode.HALF_UP);
    }

    // === Getters y Setters ===

    public Long getIdCarritoItem() {
        return idCarritoItem;
    }

    public void setIdCarritoItem(Long idCarritoItem) {
        this.idCarritoItem = idCarritoItem;
    }

    public Carrito getCarrito() {
        return carrito;
    }

    public void setCarrito(Carrito carrito) {
        this.carrito = carrito;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
        this.calcTotal();  // Recalcular el total cuando cambie la cantidad
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
        this.calcTotal();  // Recalcular el total si cambia el precio unitario
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
