package com.tienda.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import com.tienda.model.Producto;
import com.tienda.service.CarritoService;

@RestController
@RequestMapping("/carrito")
@CrossOrigin(origins = "*")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    @PostMapping("/agregar")
    public void agregar(@RequestParam Long usuarioId, @RequestParam Long productoId) {
        carritoService.agregar(usuarioId, productoId);
    }

    @GetMapping("/{usuarioId}")
    public List<Producto> listar(@PathVariable Long usuarioId) {
        return carritoService.listar(usuarioId);
    }
}