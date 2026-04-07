package com.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.tienda.model.Venta;
import java.util.List;

public interface VentaRepository extends JpaRepository<Venta, Long> {
    
    List<Venta> findByCedulaCliente(String cedulaCliente);
    
    @Query("SELECT v.cedulaCliente, SUM(v.valorTotalConIva) FROM Venta v GROUP BY v.cedulaCliente")
    List<Object[]> findTotalVentasPorCliente();
}