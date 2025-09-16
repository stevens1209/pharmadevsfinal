package com.pharmadevs.inventario_spring.service;

import com.pharmadevs.inventario_spring.dao.CarritoItemRepositorio;
import com.pharmadevs.inventario_spring.dao.CarritoRepositorio;
import com.pharmadevs.inventario_spring.dao.ClienteRepositorio;
import com.pharmadevs.inventario_spring.dao.ProductoRepositorio;
import com.pharmadevs.inventario_spring.model.Carrito;
import com.pharmadevs.inventario_spring.model.CarritoItem;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Objects;

@Service
public class CarritoServiceImpl implements CarritoService{

    private final CarritoRepositorio carritoRepositorio;
    private final CarritoItemRepositorio carritoItemRepositorio;
    private final ClienteRepositorio clienteRepositorio;
    private final ProductoRepositorio productoRepositorio;

    private static final BigDecimal IVA = new BigDecimal("0.15");

    public CarritoServiceImpl(CarritoRepositorio carritoRepositorio,
                              CarritoItemRepositorio carritoItemRepositorio,
                              ClienteRepositorio clienteRepositorio,
                              ProductoRepositorio productoRepositorio) {
        this.carritoRepositorio = carritoRepositorio;
        this.carritoItemRepositorio = carritoItemRepositorio;
        this.clienteRepositorio = clienteRepositorio;
        this.productoRepositorio = productoRepositorio;
    }

    @Transactional
    @Override
    public Carrito getOrCreateByClienteId(int clienteId, String token) {
        var cliente = clienteRepositorio.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado" + clienteId));

        var carritoOpt = carritoRepositorio.findByCliente(cliente);
        if (carritoOpt.isPresent()) return carritoOpt.get();

        var carrito = new Carrito();
        carrito.setCliente(cliente);
        carrito.setToken(token);
        carrito.recomprobacionTotalesCompat();  // Llamada aquí para inicializar los totales
        return carritoRepositorio.save(carrito);
    }




    @Transactional
    @Override
    public Carrito addItem(int clienteId, int productoId, int cantidad) {
        if(cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser mayor a 0");

        var carrito = getOrCreateByClienteId(clienteId, null);

        var producto = productoRepositorio.findById(productoId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + productoId));

        var itemOpt = carritoItemRepositorio.findByCarritoAndProducto(carrito, producto);
        if(itemOpt.isPresent()) {
            var item = itemOpt.get();
            item.setCantidad(item.getCantidad() + cantidad);
            item.setPrecioUnitario(BigDecimal.valueOf(producto.getPreciobase()));
            item.calcTotal();  // Recalcular el total del item
            carritoItemRepositorio.save(item);  // Guardar el item actualizado
        } else {
            var item = new CarritoItem();
            item.setCarrito(carrito);
            item.setProducto(producto);
            item.setCantidad(cantidad);
            item.setPrecioUnitario(BigDecimal.valueOf(producto.getPreciobase()));
            item.calcTotal();  // Calcular el total del nuevo item
            carrito.getItems().add(item);   // Agregar el item al carrito
        }

        carrito.recomputarTotales(IVA);  // Recalcular los totales del carrito después de agregar el item
        return carritoRepositorio.save(carrito);  // Guardar el carrito actualizado
    }

    @Transactional
    @Override
    public Carrito updateItemCantidad(int clienteId, long carritoItemId, int nuevaCantidad) {
        if(nuevaCantidad < 0) throw new IllegalArgumentException("Cantidad no puede ser negativa");

        var carrito = getByClienteId(clienteId);
        var item = carritoItemRepositorio.findById(carritoItemId)
                .orElseThrow(() -> new IllegalArgumentException("Item no encontrado: " + carritoItemId));

        if (!Objects.equals(item.getCarrito().getIdCarrito(), carrito.getIdCarrito())) {
            throw new IllegalArgumentException("El item no pertenece al carrito del cliente");
        }

        // Si la cantidad es 0, se elimina el item
        if (nuevaCantidad == 0) {
            carrito.getItems().remove(item);
            carritoItemRepositorio.delete(item);
        } else {
            item.setCantidad(nuevaCantidad);  // Actualizar la cantidad
            item.calcTotal();  // Recalcular el total del item
            carritoItemRepositorio.save(item);  // Guardar el item actualizado
        }

        carrito.recomputarTotales(IVA);  // Recalcular los totales del carrito después de actualizar el item
        return carritoRepositorio.save(carrito);  // Guardar el carrito actualizado
    }

    @Override
    @Transactional
    public void removeItem(int clienteId, long carritoItemId) {
        updateItemCantidad(clienteId, carritoItemId, 0);  // Eliminar el item
    }

    @Override
    @Transactional
    public void clear(int clienteId) {
        var carrito = getByClienteId(clienteId);
        carrito.getItems().clear();  // Eliminar todos los items del carrito
        carrito.recomputarTotales(IVA);  // Recalcular los totales después de eliminar los items
        carritoRepositorio.save(carrito);  // Guardar el carrito vacío
    }

    @Override
    @Transactional
    public Carrito getByClienteId(int clienteId) {
        var cliente = clienteRepositorio.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado: " + clienteId));

        return carritoRepositorio.findByCliente(cliente)
                .orElseGet(() -> {
                    var c = new Carrito();
                    c.setCliente(cliente);
                    return c;
                });
    }

    @Override
    @Transactional
    public Carrito getOrCreateByToken(String token) {
        if(token == null || token.isBlank()) {
            throw new IllegalArgumentException("Token de carrito requerido");
        }

        return carritoRepositorio.findByToken(token).orElseGet(() -> {
            var c = new Carrito();
            c.setToken(token);
            c.setSubtotal(BigDecimal.ZERO);
            c.setDescuento(BigDecimal.ZERO);
            c.setImpuestos(BigDecimal.ZERO);
            c.setTotal(BigDecimal.ZERO);
            return carritoRepositorio.save(c);
        });
    }

    @Override
    @Transactional
    public Carrito addItem(String token, int productoId, int cantidad) {
        if(cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser mayor que 0");

        var carrito = getOrCreateByToken(token);
        var producto = productoRepositorio.findById(productoId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + productoId));

        var itemOpt = carritoItemRepositorio.findByCarritoAndProducto(carrito, producto);
        if(itemOpt.isPresent()) {
            var item = itemOpt.get();
            item.setCantidad(item.getCantidad() + cantidad);
            item.setPrecioUnitario(BigDecimal.valueOf(producto.getPreciobase()));
            item.calcTotal();
            carritoItemRepositorio.save(item);
        } else {
            var item = new CarritoItem();
            item.setCarrito(carrito);
            item.setProducto(producto);
            item.setCantidad(cantidad);
            item.setPrecioUnitario(BigDecimal.valueOf(producto.getPreciobase()));
            item.calcTotal();
            carrito.getItems().add(item);  // Añadir el nuevo item al carrito
        }

        carrito.recomputarTotales(IVA);  // Recalcular los totales del carrito
        return carritoRepositorio.save(carrito);  // Guardar el carrito actualizado
    }

    @Override
    @Transactional
    public Carrito updateItemCantidad(String token, long carritoItemId, int nuevaCantidad) {
        var carrito = getOrCreateByToken(token);
        var item = carritoItemRepositorio.findById(carritoItemId)
                .orElseThrow(() -> new IllegalArgumentException("Item no encontrado: " + carritoItemId));

        if (item.getCarrito() == null || item.getCarrito().getIdCarrito() != carrito.getIdCarrito()) {
            throw new IllegalArgumentException("El item no pertenece al carrito del token");
        }

        if (nuevaCantidad <= 0) {
            carrito.getItems().remove(item);
            carritoItemRepositorio.delete(item);
        } else {
            item.setCantidad(nuevaCantidad);
            item.calcTotal();
            carritoItemRepositorio.save(item);
        }

        carrito.recomputarTotales(IVA);
        return carritoRepositorio.save(carrito);
    }

    @Override
    @Transactional
    public void removeItem(String token, long carritoItemId) {
        updateItemCantidad(token, carritoItemId, 0);  // Eliminar el item
    }

    @Override
    @Transactional
    public void clear(String token) {
        var carrito = getOrCreateByToken(token);
        carrito.getItems().clear();
        carrito.setSubtotal(BigDecimal.ZERO);
        carrito.setDescuento(BigDecimal.ZERO);
        carrito.setImpuestos(BigDecimal.ZERO);
        carrito.setTotal(BigDecimal.ZERO);
        carritoRepositorio.save(carrito);
    }

    @Override
    @Transactional
    public Carrito getByToken(String token) {
        return carritoRepositorio.findByToken(token)
                .orElseGet(() -> {
                    var c = new Carrito();
                    c.setToken(token);
                    c.setSubtotal(BigDecimal.ZERO);
                    c.setDescuento(BigDecimal.ZERO);
                    c.setImpuestos(BigDecimal.ZERO);
                    c.setTotal(BigDecimal.ZERO);
                    return c;
                });
    }
}
