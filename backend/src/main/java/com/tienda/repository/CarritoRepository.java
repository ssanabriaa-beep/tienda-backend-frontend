package com.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.tienda.model.Carrito;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {

    List<Carrito> findByUsuarioId(Long usuarioId);
}