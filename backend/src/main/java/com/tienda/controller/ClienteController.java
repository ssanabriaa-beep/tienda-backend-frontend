package com.tienda.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.tienda.model.Cliente;
import com.tienda.service.ClienteService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;
    
    @GetMapping
    public List<Cliente> listarTodos() {
        return clienteService.listarTodos();
    }
    
    @GetMapping("/{cedula}")
    public ResponseEntity<?> buscarPorCedula(@PathVariable String cedula) {
        return clienteService.buscarPorCedula(cedula)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<?> crearCliente(@RequestBody Cliente cliente) {
        try {
            Cliente nuevo = clienteService.crearCliente(cliente);
            return ResponseEntity.ok(nuevo);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @PutMapping("/{cedula}")
    public ResponseEntity<?> actualizarCliente(@PathVariable String cedula, @RequestBody Cliente cliente) {
        try {
            Cliente actualizado = clienteService.actualizarCliente(cedula, cliente);
            return ResponseEntity.ok(actualizado);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @DeleteMapping("/{cedula}")
    public ResponseEntity<?> eliminarCliente(@PathVariable String cedula) {
        try {
            clienteService.eliminarCliente(cedula);
            Map<String, String> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Cliente eliminado correctamente");
            return ResponseEntity.ok(respuesta);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}