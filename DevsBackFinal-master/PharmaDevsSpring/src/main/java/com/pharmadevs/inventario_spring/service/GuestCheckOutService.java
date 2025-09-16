package com.pharmadevs.inventario_spring.service;

import com.pharmadevs.inventario_spring.model.Facturaventa;

public interface GuestCheckOutService {
    Facturaventa checkoutByToken(String token);

}
