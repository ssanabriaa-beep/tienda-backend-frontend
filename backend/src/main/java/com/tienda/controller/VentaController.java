package com.tienda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tienda.dto.*;
import com.tienda.model.*;
import com.tienda.service.*;

import java.util.*;

@RestController
@RequestMapping("/api/ventas")
@CrossOrigin(origins = "*")
public class VentaController {
    
    @Autowired
    private VentaService ventaService;
    
    @Autowired
    private ReporteService reporteService;
    
    @Autowired
    private ClienteService clienteService;
    
    @Autowired
    private ProductoService productoService;
    
    @Autowired
    private UsuarioService usuarioService;
    
    // Registrar una nueva venta
    @PostMapping("/registrar")
    public ResponseEntity<?> registrarVenta(@RequestBody VentaRequestDTO request) {
        try {
            VentaResponseDTO response = ventaService.registrarVenta(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    // Listar todas las ventas
    @GetMapping
    public List<Venta> listarVentas() {
        return ventaService.listarVentas();
    }
    
    // Obtener una venta por código
    @GetMapping("/{codigoVenta}")
    public ResponseEntity<?> obtenerVenta(@PathVariable Long codigoVenta) {
        try {
            Venta venta = ventaService.obtenerVenta(codigoVenta);
            return ResponseEntity.ok(venta);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // Obtener detalles de una venta
    @GetMapping("/{codigoVenta}/detalles")
    public List<DetalleVenta> obtenerDetallesVenta(@PathVariable Long codigoVenta) {
        return ventaService.listarDetallesVenta(codigoVenta);
    }
    
    // Consultar cliente por cédula
    @GetMapping("/clientes/{cedula}")
    public ResponseEntity<?> buscarCliente(@PathVariable String cedula) {
        return clienteService.buscarPorCedula(cedula)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Consultar producto por código
    @GetMapping("/productos/{codigo}")
    public ResponseEntity<?> buscarProducto(@PathVariable Long codigo) {
        return productoService.buscarPorCodigo(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}