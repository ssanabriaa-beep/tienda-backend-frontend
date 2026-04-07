package com.tienda.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

import com.tienda.repository.CarritoRepository;
import com.tienda.repository.ProductoRepository;
import com.tienda.model.Carrito;
import com.tienda.model.Producto;

@Service
public class CarritoService {

    @Autowired
    private CarritoRepository carritoRepo;

    @Autowired
    private ProductoRepository productoRepo;

    public void agregar(Long usuarioId, Long productoId) {
        Producto producto = productoRepo.findById(productoId).orElse(null);

        if (producto != null) {
            Carrito c = new Carrito();
            c.setUsuarioId(usuarioId);
            c.setProducto(producto);
            carritoRepo.save(c);
        }
    }

    // ⬇️⬇️⬇️ ESTE ES EL MÉTODO QUE FALTA ⬇️⬇️⬇️
    public List<Producto> listar(Long usuarioId) {
        List<Carrito> items = carritoRepo.findByUsuarioId(usuarioId);
        return items.stream()
                .map(Carrito::getProducto)
                .collect(Collectors.toList());
    }
}