package com.pharmadevs.inventario_spring.service;

import com.pharmadevs.inventario_spring.dao.CarritoRepositorio;
import com.pharmadevs.inventario_spring.dao.DetalleVentaRepositorio;
import com.pharmadevs.inventario_spring.dao.FacturaVentaRepositorio;
import com.pharmadevs.inventario_spring.dao.ProductoRepositorio;
import com.pharmadevs.inventario_spring.model.Facturaventa;
import com.pharmadevs.inventario_spring.model.Producto;
import com.pharmadevs.inventario_spring.service.util.CheckOutMapper;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class GuestCheckOutServiceImpl implements GuestCheckOutService {
    private final CarritoRepositorio carritoRepositorio;
    private final FacturaVentaRepositorio facturaVentaRepositorio;
    private final DetalleVentaRepositorio detalleVentaRepositorio;
    private final ProductoRepositorio productoRepositorio;

    private static final BigDecimal IVA = new BigDecimal("0.15");

    public GuestCheckOutServiceImpl(CarritoRepositorio carritoRepositorio,
                                    FacturaVentaRepositorio facturaVentaRepositorio,
                                    DetalleVentaRepositorio detalleVentaRepositorio,
                                    ProductoRepositorio productoRepositorio) {
        this.carritoRepositorio = carritoRepositorio;
        this.facturaVentaRepositorio = facturaVentaRepositorio;
        this.detalleVentaRepositorio = detalleVentaRepositorio;
        this.productoRepositorio = productoRepositorio;
    }

    @Override
    @Transactional
    public Facturaventa checkoutByToken(String token) {
        // Buscar el carrito
        var carrito = carritoRepositorio.findByToken(token)
                .orElseThrow(() -> new IllegalStateException("No existe carrito para el token"));

        // Verificar si el carrito tiene items
        if (carrito.getItems() == null || carrito.getItems().isEmpty()) {
            throw new IllegalStateException("El carrito está vacío");
        }

        // Verificar si hay stock suficiente para cada item
        for (var item : carrito.getItems()) {
            var producto = item.getProducto();
            if (producto.getStock() < item.getCantidad()) {
                throw new IllegalStateException("Stock insuficiente para: " + producto.getNombre());
            }
        }

        // Actualizar el stock de los productos
        for (var item : carrito.getItems()) {
            var producto = item.getProducto();
            int nuevoStock = producto.getStock() - item.getCantidad();
            if (nuevoStock < 0) {
                throw new IllegalStateException("Stock insuficiente para el producto: " + producto.getNombre());
            }
            producto.setStock(nuevoStock);
            productoRepositorio.save(producto);
        }

        // Generar número de factura
        String numFactura = "F-" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss")
                .format(LocalDateTime.now());

        // Crear la factura desde el carrito
        var facturaVenta = CheckOutMapper.construirFacturaDesdeCarrito(carrito, numFactura, IVA);

        // Guardar la factura
        facturaVenta = facturaVentaRepositorio.save(facturaVenta);

        // Crear los detalles de la venta y guardar
        for (var item : carrito.getItems()) {
            var det = CheckOutMapper.construirDetalle(facturaVenta, item);
            detalleVentaRepositorio.save(det);
        }

        // Limpiar el carrito después de la compra
        carrito.getItems().clear();
        carritoRepositorio.save(carrito);

        return facturaVenta;
    }
}
