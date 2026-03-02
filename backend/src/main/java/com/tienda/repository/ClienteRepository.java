package com.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tienda.model.Cliente;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByCedula(String cedula);
    boolean existsByCedula(String cedula);
}