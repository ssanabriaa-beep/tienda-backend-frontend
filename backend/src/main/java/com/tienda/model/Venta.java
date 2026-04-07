package com.tienda.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas")
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigoVenta;
    
    @Column(name = "cedula_cliente")
    private String cedulaCliente;
    
    @Column(name = "cedula_usuario")
    private String cedulaUsuario;
    
    @Column(name = "valor_total_venta")
    private Double valorTotalVenta;
    
    @Column(name = "valor_iva")
    private Double valorIva;
    
    @Column(name = "valor_total_con_iva")
    private Double valorTotalConIva;
    
    @Column(name = "fecha_venta")
    private LocalDateTime fechaVenta;
    
    // Getters y Setters
    public Long getCodigoVenta() { return codigoVenta; }
    public void setCodigoVenta(Long codigoVenta) { this.codigoVenta = codigoVenta; }
    
    public String getCedulaCliente() { return cedulaCliente; }
    public void setCedulaCliente(String cedulaCliente) { this.cedulaCliente = cedulaCliente; }
    
    public String getCedulaUsuario() { return cedulaUsuario; }
    public void setCedulaUsuario(String cedulaUsuario) { this.cedulaUsuario = cedulaUsuario; }
    
    public Double getValorTotalVenta() { return valorTotalVenta; }
    public void setValorTotalVenta(Double valorTotalVenta) { this.valorTotalVenta = valorTotalVenta; }
    
    public Double getValorIva() { return valorIva; }
    public void setValorIva(Double valorIva) { this.valorIva = valorIva; }
    
    public Double getValorTotalConIva() { return valorTotalConIva; }
    public void setValorTotalConIva(Double valorTotalConIva) { this.valorTotalConIva = valorTotalConIva; }
    
    public LocalDateTime getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(LocalDateTime fechaVenta) { this.fechaVenta = fechaVenta; }
}