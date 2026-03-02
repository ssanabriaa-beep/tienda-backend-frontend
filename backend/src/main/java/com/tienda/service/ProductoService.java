package com.tienda.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.tienda.repository.ProductoRepository;
import com.tienda.repository.ProveedorRepository;
import com.tienda.model.Producto;
import com.tienda.model.Proveedor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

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
        return productoRepository.findByCodigoProducto(codigo);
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
            
            // Limpiar productos existentes
            productoRepository.deleteAll();
            resultado.append("Productos anteriores eliminados.\n");
            
            while ((linea = br.readLine()) != null) {
                lineaNum++;
                linea = linea.trim();
                
                if (linea.isEmpty()) continue;
                
                String[] campos = linea.split(",");
                
                if (campos.length < 6) {
                    fallidos++;
                    resultado.append("Línea ").append(lineaNum).append(": formato incorrecto\n");
                    continue;
                }
                
                try {
                    Producto producto = new Producto();
                    
                    // código_producto
                    producto.setCodigoProducto(Long.parseLong(campos[0].trim()));
                    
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