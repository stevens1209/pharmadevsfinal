package com.pharmadevs.inventario_spring.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "factura_venta")
public class Facturaventa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Factura_Venta")
    private int idFacturaventa;

    @Column(name = "fecha")
    private Date Fecha;

    @Column (name = "num_factura")
    private String NumFactura;

    @Column (name = "total_neto")
    private BigDecimal TotalNeto;

    @Column (name = "iva")
    private BigDecimal Iva;

    @Column (name = "total")
    private BigDecimal Total;

    @Column(name = "facventa")
    private String Facventa;

    @ManyToOne
    @JoinColumn(name = "ID_Cliente")
    private Cliente cliente;

    public Facturaventa() {
    }

    public Facturaventa(int idFacturaventa, Date fecha, String numFactura, BigDecimal totalNeto, BigDecimal iva, BigDecimal total, String facventa, Cliente cliente) {
        this.idFacturaventa = idFacturaventa;
        Fecha = fecha;
        NumFactura = numFactura;
        TotalNeto = totalNeto;
        Iva = iva;
        Total = total;
        Facventa = facventa;
        this.cliente = cliente;
    }

    public int getIdFacturaventa() {
        return idFacturaventa;
    }

    public void setIdFacturaventa(int idFacturaventa) {
        this.idFacturaventa = idFacturaventa;
    }

    public Date getFecha() {
        return Fecha;
    }

    public void setFecha(Date fecha) {
        Fecha = fecha;
    }

    public String getNumFactura() {
        return NumFactura;
    }

    public void setNumFactura(String numFactura) {
        NumFactura = numFactura;
    }

    public BigDecimal getTotalNeto() {
        return TotalNeto;
    }

    public void setTotalNeto(BigDecimal totalNeto) {
        TotalNeto = totalNeto;
    }

    public BigDecimal getIva() {
        return Iva;
    }

    public void setIva(BigDecimal iva) {
        Iva = iva;
    }

    public BigDecimal getTotal() {
        return Total;
    }

    public void setTotal(BigDecimal total) {
        Total = total;
    }

    public String getFacventa() {
        return Facventa;
    }

    public void setFacventa(String facventa) {
        Facventa = facventa;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Facturaventa{" +
                "idFacturaventa=" + idFacturaventa +
                ", Fecha=" + Fecha +
                ", NumFactura='" + NumFactura + '\'' +
                ", TotalNeto=" + TotalNeto +
                ", Iva=" + Iva +
                ", Total=" + Total +
                ", Facventa='" + Facventa + '\'' +
                ", cliente=" + cliente +
                '}';
    }
}
