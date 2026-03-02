package com.tienda.model;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class Producto {
    @Id
    private Long codigoProducto;  // No autoincrement, viene del CSV
    
    private String nombreProducto;
    
    @ManyToOne
    @JoinColumn(name = "nitproveedor", referencedColumnName = "nit")
    private Proveedor proveedor;
    
    private Double precioCompra;
    private Double ivacompra;
    private Double precioVenta;
    
    // Campo para imagen (opcional)
    private String imagen;
    
    public Producto() {}
    
    // Getters y Setters
    public Long getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(Long codigoProducto) { this.codigoProducto = codigoProducto; }
    
    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }
    
    public Proveedor getProveedor() { return proveedor; }
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }
    
    public Double getPrecioCompra() { return precioCompra; }
    public void setPrecioCompra(Double precioCompra) { this.precioCompra = precioCompra; }
    
    public Double getIvacompra() { return ivacompra; }
    public void setIvacompra(Double ivacompra) { this.ivacompra = ivacompra; }
    
    public Double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(Double precioVenta) { this.precioVenta = precioVenta; }
    
    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
}