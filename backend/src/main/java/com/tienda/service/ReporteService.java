package com.tienda.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tienda.dto.ConsultaVentasClienteDTO;
import com.tienda.model.*;
import com.tienda.repository.*;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReporteService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    @Autowired
    private VentaRepository ventaRepository;
    
    @Autowired
    private DetalleVentaRepository detalleVentaRepository;
    
    // 1. Listado de usuarios
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
    
    // 2. Listado de clientes
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }
    
    // 3. Total de ventas por cliente
    public List<ConsultaVentasClienteDTO> totalVentasPorCliente() {
        List<Object[]> resultados = ventaRepository.findTotalVentasPorCliente();
        List<ConsultaVentasClienteDTO> lista = new ArrayList<>();
        
        for (Object[] row : resultados) {
            String cedula = (String) row[0];
            Double total = (Double) row[1];
            
            ConsultaVentasClienteDTO dto = new ConsultaVentasClienteDTO();
            dto.setCedulaCliente(cedula);
            
            // Obtener nombre del cliente
            clienteRepository.findByCedula(cedula).ifPresent(cliente -> {
                dto.setNombreCliente(cliente.getNombreCompleto());
            });
            
            dto.setTotalVentas(total != null ? total : 0.0);
            lista.add(dto);
        }
        
        return lista;
    }
    
    // Total general de ventas
    public double getTotalGeneralVentas() {
        return ventaRepository.findAll().stream()
                .mapToDouble(Venta::getValorTotalConIva)
                .sum();
    }
    
    // Ventas por cliente específico
    public List<Venta> getVentasPorCliente(String cedulaCliente) {
        return ventaRepository.findByCedulaCliente(cedulaCliente);
    }
    
    // Detalle de una venta específica
    public List<DetalleVenta> getDetalleVenta(Long codigoVenta) {
        return detalleVentaRepository.findByCodigoVenta(codigoVenta);
    }
}