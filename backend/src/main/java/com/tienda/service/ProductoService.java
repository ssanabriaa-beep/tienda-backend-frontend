package com.tienda.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.tienda.model.Producto;
import com.tienda.model.Proveedor;
import com.tienda.repository.ProductoRepository;
import com.tienda.repository.ProveedorRepository;

@Service
public class ProductoService {
    
    @Autowired
    private ProductoRepository productoRepository;
    
    @Autowired
    private ProveedorRepository proveedorRepository;
    
    public List<Producto> listarTodos() {
    return productoRepository.findAll();
}
    
    public Optional<Producto> buscarPorCodigo(Long codigo) {
        try {
            return productoRepository.findByCodigoProducto(codigo);
        } catch (Exception e) {
            System.out.println("Error en buscarPorCodigo: " + e.getMessage());
            return Optional.empty();
        }
    }
    
    @Transactional
    public String cargarProductosDesdeCSV(MultipartFile archivo) {
        if (archivo.isEmpty()) {
            return "Error: No se seleccionó archivo";
        }
        
        String nombreArchivo = archivo.getOriginalFilename();
        if (nombreArchivo == null || !nombreArchivo.toLowerCase().endsWith(".csv")) {
            return "Error: El archivo debe ser CSV";
        }
        
        StringBuilder resultado = new StringBuilder();
        int exitosos = 0;
        int fallidos = 0;
        
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(archivo.getInputStream(), StandardCharsets.UTF_8))) {
            
            String linea;
            int lineaNum = 0;
            
            while ((linea = br.readLine()) != null) {
                lineaNum++;
                linea = linea.trim();
                
                if (linea.isEmpty()) continue;
                
                // Limpiar BOM si existe
                if (lineaNum == 1 && linea.startsWith("\uFEFF")) {
                    linea = linea.substring(1);
                }
                
                String[] campos = linea.split(",");
                
                if (campos.length < 6) {
                    fallidos++;
                    resultado.append("Línea ").append(lineaNum).append(": formato incorrecto (se esperaban 6 columnas)\n");
                    continue;
                }
                
                try {
                    Producto producto = new Producto();
                    
                    // código_producto
                    Long codigo = Long.parseLong(campos[0].trim());
                    producto.setCodigoProducto(codigo);
                    
                    // nombre_producto
                    producto.setNombreProducto(campos[1].trim());
                    
                    // nitproveedor - validar que exista
                    String nit = campos[2].trim();
                    Optional<Proveedor> proveedorOpt = proveedorRepository.findByNit(nit);
                    if (proveedorOpt.isEmpty()) {
                        fallidos++;
                        resultado.append("Línea ").append(lineaNum)
                                .append(": NIT de proveedor no existe: ").append(nit).append("\n");
                        continue;
                    }
                    producto.setProveedor(proveedorOpt.get());
                    
                    // precio_compra
                    producto.setPrecioCompra(Double.parseDouble(campos[3].trim()));
                    
                    // ivacompra
                    producto.setIvacompra(Double.parseDouble(campos[4].trim()));
                    
                    // precio_venta
                    producto.setPrecioVenta(Double.parseDouble(campos[5].trim()));
                    
                    // Imagen por defecto
                    producto.setImagen("https://via.placeholder.com/200");
                    
                    productoRepository.save(producto);
                    exitosos++;
                    
                } catch (Exception e) {
                    fallidos++;
                    resultado.append("Línea ").append(lineaNum)
                            .append(": error en datos - ").append(e.getMessage()).append("\n");
                }
            }
            
            resultado.append("\n--- RESULTADO ---\n");
            resultado.append("Productos cargados exitosamente: ").append(exitosos).append("\n");
            resultado.append("Productos fallidos: ").append(fallidos).append("\n");
            resultado.append("Total líneas procesadas: ").append(lineaNum).append("\n");
            
            return resultado.toString();
            
        } catch (Exception e) {
            return "Error al leer el archivo: " + e.getMessage();
        }
    }
}