package com.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tienda.model.DetalleVenta;
import java.util.List;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {
    List<DetalleVenta> findByCodigoVenta(Long codigoVenta);
}