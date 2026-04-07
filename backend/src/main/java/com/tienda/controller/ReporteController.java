package com.tienda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tienda.dto.ConsultaVentasClienteDTO;
import com.tienda.model.*;
import com.tienda.service.ReporteService;

import java.util.*;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin(origins = "*")
public class ReporteController {
    
    @Autowired
    private ReporteService reporteService;
    
    // 1. Listado de usuarios
    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        List<Usuario> usuarios = reporteService.listarUsuarios();
        return ResponseEntity.ok(usuarios);
    }
    
    // 2. Listado de clientes
    @GetMapping("/clientes")
    public ResponseEntity<List<Cliente>> listarClientes() {
        List<Cliente> clientes = reporteService.listarClientes();
        return ResponseEntity.ok(clientes);
    }
    
    // 3. Total de ventas por cliente
    @GetMapping("/ventas-por-cliente")
    public ResponseEntity<List<ConsultaVentasClienteDTO>> totalVentasPorCliente() {
        List<ConsultaVentasClienteDTO> reporte = reporteService.totalVentasPorCliente();
        return ResponseEntity.ok(reporte);
    }
    
    // Total general de ventas
    @GetMapping("/total-general")
    public ResponseEntity<Map<String, Double>> totalGeneralVentas() {
        Map<String, Double> response = new HashMap<>();
        response.put("totalGeneral", reporteService.getTotalGeneralVentas());
        return ResponseEntity.ok(response);
    }
    
    // Ventas por cliente específico
    @GetMapping("/ventas/cliente/{cedula}")
    public ResponseEntity<List<Venta>> getVentasPorCliente(@PathVariable String cedula) {
        List<Venta> ventas = reporteService.getVentasPorCliente(cedula);
        return ResponseEntity.ok(ventas);
    }
    
    // Detalle de una venta específica
    @GetMapping("/detalle/{codigoVenta}")
    public ResponseEntity<List<DetalleVenta>> getDetalleVenta(@PathVariable Long codigoVenta) {
        List<DetalleVenta> detalle = reporteService.getDetalleVenta(codigoVenta);
        return ResponseEntity.ok(detalle);
    }
}