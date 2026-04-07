package com.tienda.dto;

public class ProductoVentaDTO {
    private Long codigoProducto;
    private String nombreProducto;
    private Integer cantidad;
    private Double valorUnitario;
    private Double valorTotal;
    private Double iva;
    
    // Constructor vacío
    public ProductoVentaDTO() {}
    
    // Getters y Setters
    public Long getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(Long codigoProducto) { this.codigoProducto = codigoProducto; }
    
    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }
    
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    
    public Double getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(Double valorUnitario) { this.valorUnitario = valorUnitario; }
    
    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }
    
    public Double getIva() { return iva; }
    public void setIva(Double iva) { this.iva = iva; }
}