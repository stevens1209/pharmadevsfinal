package com.pharmadevs.inventario_spring.service.util;

import com.pharmadevs.inventario_spring.model.Carrito;
import com.pharmadevs.inventario_spring.model.CarritoItem;
import com.pharmadevs.inventario_spring.model.Detallefacturaventa;
import com.pharmadevs.inventario_spring.model.Facturaventa;

import java.math.BigDecimal;
import java.util.Date;

public class CheckOutMapper {
    public static Facturaventa construirFacturaDesdeCarrito(Carrito carrito, String numFactura, BigDecimal tasaIva) {
        Facturaventa f = new Facturaventa();

        f.setNumFactura(numFactura);
        f.setFecha(new Date());
        f.setCliente(carrito.getCliente());

        // Calcular subtotal
        BigDecimal subtotal = carrito.getItems().stream()
                .map(CarritoItem::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal iva = subtotal.multiply(tasaIva);
        BigDecimal total = subtotal.add(iva);

        // Asignar valores a la factura
        f.setTotalNeto(subtotal);
        f.setIva(iva);
        f.setTotal(total);

        // Verificar los valores antes de devolver la factura
        System.out.println("Factura creada: ");
        System.out.println("Número de factura: " + f.getNumFactura());
        System.out.println("Subtotal: " + f.getTotalNeto());
        System.out.println("IVA: " + f.getIva());
        System.out.println("Total: " + f.getTotal());

        return f;
    }


    public static Detallefacturaventa construirDetalle(Facturaventa facturaventa, CarritoItem item) {
        Detallefacturaventa d = new Detallefacturaventa();
        d.setFacturaventa(facturaventa);
        d.setProducto(item.getProducto());
        d.setCantidad(item.getCantidad());
        d.setSubtotal(item.getTotal()); // Ya es BigDecimal, no necesita conversión
        return d;
    }
}
