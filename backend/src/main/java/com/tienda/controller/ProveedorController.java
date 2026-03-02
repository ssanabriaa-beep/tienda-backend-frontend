package com.tienda.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.tienda.model.Proveedor;
import com.tienda.service.ProveedorService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/proveedores")
@CrossOrigin(origins = "*")
public class ProveedorController {

    @Autowired
    private ProveedorService proveedorService;
    
    @GetMapping
    public List<Proveedor> listarTodos() {
        return proveedorService.listarTodos();
    }
    
    @GetMapping("/{nit}")
    public ResponseEntity<?> buscarPorNit(@PathVariable String nit) {
        return proveedorService.buscarPorNit(nit)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<?> crearProveedor(@RequestBody Proveedor proveedor) {
        try {
            Proveedor nuevo = proveedorService.crearProveedor(proveedor);
            return ResponseEntity.ok(nuevo);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @PutMapping("/{nit}")
    public ResponseEntity<?> actualizarProveedor(@PathVariable String nit, @RequestBody Proveedor proveedor) {
        try {
            Proveedor actualizado = proveedorService.actualizarProveedor(nit, proveedor);
            return ResponseEntity.ok(actualizado);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @DeleteMapping("/{nit}")
    public ResponseEntity<?> eliminarProveedor(@PathVariable String nit) {
        try {
            proveedorService.eliminarProveedor(nit);
            Map<String, String> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Proveedor eliminado correctamente");
            return ResponseEntity.ok(respuesta);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}