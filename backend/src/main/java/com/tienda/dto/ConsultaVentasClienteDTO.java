package com.tienda.dto;

public class ConsultaVentasClienteDTO {
    private String cedulaCliente;
    private String nombreCliente;
    private Double totalVentas;
    
    // Constructor vacío
    public ConsultaVentasClienteDTO() {}
    
    // Constructor con parámetros
    public ConsultaVentasClienteDTO(String cedulaCliente, String nombreCliente, Double totalVentas) {
        this.cedulaCliente = cedulaCliente;
        this.nombreCliente = nombreCliente;
        this.totalVentas = totalVentas;
    }
    
    // Getters y Setters
    public String getCedulaCliente() {
        return cedulaCliente;
    }
    
    public void setCedulaCliente(String cedulaCliente) {
        this.cedulaCliente = cedulaCliente;
    }
    
    public String getNombreCliente() {
        return nombreCliente;
    }
    
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    
    public Double getTotalVentas() {
        return totalVentas;
    }
    
    public void setTotalVentas(Double totalVentas) {
        this.totalVentas = totalVentas;
    }
}