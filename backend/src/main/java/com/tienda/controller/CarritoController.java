package com.tienda.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.tienda.model.Producto;
import com.tienda.service.CarritoService;

import java.util.List;

@RestController
@RequestMapping("/api/carrito")
@CrossOrigin(origins = "*")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    @PostMapping("/agregar")
    public ResponseEntity<String> agregar(@RequestParam Long usuarioId, @RequestParam Long productoId) {
        carritoService.agregar(usuarioId, productoId);
        return ResponseEntity.ok("Producto agregado");
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<Producto>> listar(@PathVariable Long usuarioId) {
        List<Producto> productos = carritoService.listar(usuarioId);
        return ResponseEntity.ok(productos);
    }
}