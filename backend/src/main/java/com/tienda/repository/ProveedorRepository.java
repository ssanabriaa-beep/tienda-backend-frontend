package com.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tienda.model.Proveedor;
import java.util.Optional;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    Optional<Proveedor> findByNit(String nit);
    boolean existsByNit(String nit);
}