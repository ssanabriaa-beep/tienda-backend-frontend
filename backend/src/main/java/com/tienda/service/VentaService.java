package com.tienda.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tienda.dto.*;
import com.tienda.model.*;
import com.tienda.repository.*;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class VentaService {
    
    @Autowired
    private VentaRepository ventaRepository;
    
    @Autowired
    private DetalleVentaRepository detalleVentaRepository;
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private ProductoRepository productoRepository;
    
    @Transactional
    public VentaResponseDTO registrarVenta(VentaRequestDTO request) {
        // Validar cliente
        Cliente cliente = clienteRepository.findByCedula(request.getCedulaCliente())
            .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        
        // Validar usuario
        Usuario usuario = usuarioRepository.findByCedula(request.getCedulaUsuario())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        // Validar productos (máximo 3)
        if (request.getProductos() == null || request.getProductos().isEmpty()) {
            throw new RuntimeException("Debe agregar al menos un producto");
        }
        if (request.getProductos().size() > 3) {
            throw new RuntimeException("Máximo 3 productos por venta");
        }
        
        double subtotal = 0;
        double totalIva = 0;
        
        // Validar cada producto
        for (ProductoVentaDTO prodDTO : request.getProductos()) {
            Producto producto = productoRepository.findByCodigoProducto(prodDTO.getCodigoProducto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + prodDTO.getCodigoProducto()));
            
            if (prodDTO.getCantidad() == null || prodDTO.getCantidad() <= 0) {
                throw new RuntimeException("Cantidad inválida para producto: " + producto.getNombreProducto());
            }
            
            prodDTO.setNombreProducto(producto.getNombreProducto());
            prodDTO.setValorUnitario(producto.getPrecioVenta());
            prodDTO.setIva(producto.getIvacompra());
            
            double totalProducto = producto.getPrecioVenta() * prodDTO.getCantidad();
            prodDTO.setValorTotal(totalProducto);
            
            subtotal += totalProducto;
            totalIva += totalProducto * (producto.getIvacompra() / 100);
        }
        
        double totalConIva = subtotal + totalIva;
        
        // Crear y guardar venta
        Venta venta = new Venta();
        venta.setCedulaCliente(request.getCedulaCliente());
        venta.setCedulaUsuario(request.getCedulaUsuario());
        venta.setValorTotalVenta(subtotal);
        venta.setValorIva(totalIva);
        venta.setValorTotalConIva(totalConIva);
        venta.setFechaVenta(LocalDateTime.now());
        
        Venta savedVenta = ventaRepository.save(venta);
        
        // Guardar detalles de venta
        for (ProductoVentaDTO prodDTO : request.getProductos()) {
            DetalleVenta detalle = new DetalleVenta();
            detalle.setCodigoVenta(savedVenta.getCodigoVenta());
            detalle.setCodigoProducto(prodDTO.getCodigoProducto());
            detalle.setCantidad(prodDTO.getCantidad());
            detalle.setValorUnitario(prodDTO.getValorUnitario());
            detalle.setValorTotal(prodDTO.getValorTotal());
            detalleVentaRepository.save(detalle);
        }
        
        VentaResponseDTO response = new VentaResponseDTO();
        response.setCodigoVenta(savedVenta.getCodigoVenta());
        response.setSubtotal(subtotal);
        response.setTotalIva(totalIva);
        response.setTotalConIva(totalConIva);
        response.setMensaje("Venta registrada exitosamente");
        
        return response;
    }
    
    public List<Venta> listarVentas() {
        return ventaRepository.findAll();
    }
    
    public List<Venta> listarVentasPorCliente(String cedulaCliente) {
        return ventaRepository.findByCedulaCliente(cedulaCliente);
    }
    
    public List<DetalleVenta> listarDetallesVenta(Long codigoVenta) {
        return detalleVentaRepository.findByCodigoVenta(codigoVenta);
    }
    
    public Venta obtenerVenta(Long codigoVenta) {
        return ventaRepository.findById(codigoVenta)
            .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }
}