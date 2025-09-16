package com.pharmadevs.inventario_spring.model;


import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "detalle_factura_venta")
public class Detallefacturaventa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="ID_Detalle_Venta")
    private int idDetalleventa;

    @Column(name ="Cantidad")
    private int Cantidad;

    @Column(name ="Precio_Unitario")
    private BigDecimal Preciounitario;

    @Column(name ="IVA")
    private BigDecimal Iva;

    @Column(name ="Subtotal")
    private BigDecimal Subtotal;

    @ManyToOne
    @JoinColumn(name = "ID_Producto")
    private Producto producto;
    @ManyToOne
    @JoinColumn(name = "ID_Factura_Venta")
    private Facturaventa facturaventa;


    public Detallefacturaventa() {
    }

    public Detallefacturaventa(int idDetalleventa, int cantidad, BigDecimal preciounitario, BigDecimal iva, BigDecimal subtotal, Producto producto, Facturaventa facturaventa) {
        this.idDetalleventa = idDetalleventa;
        Cantidad = cantidad;
        Preciounitario = preciounitario;
        Iva = iva;
        Subtotal = subtotal;
        this.producto = producto;
        this.facturaventa = facturaventa;
    }

    public int getIdDetalleventa() {
        return idDetalleventa;
    }

    public void setIdDetalleventa(int idDetalleventa) {
        this.idDetalleventa = idDetalleventa;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }

    public BigDecimal getPreciounitario() {
        return Preciounitario;
    }

    public void setPreciounitario(BigDecimal preciounitario) {
        Preciounitario = preciounitario;
    }

    public BigDecimal getIva() {
        return Iva;
    }

    public void setIva(BigDecimal iva) {
        Iva = iva;
    }

    public BigDecimal getSubtotal() {
        return Subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        Subtotal = subtotal;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Facturaventa getFacturaventa() {
        return facturaventa;
    }

    public void setFacturaventa(Facturaventa facturaventa) {
        this.facturaventa = facturaventa;
    }

    @Override
    public String toString() {
        return "Detallefacturaventa{" +'\'' +
                "idDetalleventa=" + idDetalleventa +'\'' +
                ", Cantidad=" + Cantidad +'\'' +
                ", Preciounitario=" + Preciounitario +'\'' +
                ", Iva='" + Iva + '\'' +
                ", Subtotal=" + Subtotal +'\'' +
                ", Producto=" + producto +'\'' +
                ", Facturaventa=" + facturaventa +'\'' +
                '}';
    }
}
