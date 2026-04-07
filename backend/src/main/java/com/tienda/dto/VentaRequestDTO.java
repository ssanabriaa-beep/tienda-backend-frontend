package com.tienda.dto;

import java.util.List; 

public class VentaRequestDTO {
    private String cedulaCliente;
    private String cedulaUsuario;
    private List<ProductoVentaDTO> productos;

    // Getters y Setters
    public String getCedulaCliente() { return cedulaCliente; }
    public void setCedulaCliente(String cedulaCliente) { this.cedulaCliente = cedulaCliente; }
    
    public String getCedulaUsuario() { return cedulaUsuario; }
    public void setCedulaUsuario(String cedulaUsuario) { this.cedulaUsuario = cedulaUsuario; }
    
    public List<ProductoVentaDTO> getProductos() { return productos; }
    public void setProductos(List<ProductoVentaDTO> productos) { this.productos = productos; }
}