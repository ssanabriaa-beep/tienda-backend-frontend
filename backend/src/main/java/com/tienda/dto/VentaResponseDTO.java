package com.tienda.dto;

public class VentaResponseDTO {
    private Long codigoVenta;
    private Double subtotal;
    private Double totalIva;
    private Double totalConIva;
    private String mensaje;
    
    // Getters y Setters
    public Long getCodigoVenta() { return codigoVenta; }
    public void setCodigoVenta(Long codigoVenta) { this.codigoVenta = codigoVenta; }
    
    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }
    
    public Double getTotalIva() { return totalIva; }
    public void setTotalIva(Double totalIva) { this.totalIva = totalIva; }
    
    public Double getTotalConIva() { return totalConIva; }
    public void setTotalConIva(Double totalConIva) { this.totalConIva = totalConIva; }
    
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}