package com.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tienda.model.Producto;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Optional<Producto> findByCodigoProducto(Long codigoProducto);
    void deleteAll(); // Para limpiar antes de cargar CSV
}