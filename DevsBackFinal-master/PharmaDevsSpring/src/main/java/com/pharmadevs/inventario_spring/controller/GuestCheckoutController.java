package com.pharmadevs.inventario_spring.controller;

import com.pharmadevs.inventario_spring.model.Facturaventa;
import com.pharmadevs.inventario_spring.service.GuestCheckOutService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/guest/checkout")
public class GuestCheckoutController {

    private final GuestCheckOutService service;

    public GuestCheckoutController (GuestCheckOutService service){
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<Facturaventa> checkout(@RequestParam String token){
        Facturaventa factura = service.checkoutByToken(token);
        return ResponseEntity.ok(factura);  // Asegúrate de que la factura se retorna correctamente
    }


}
