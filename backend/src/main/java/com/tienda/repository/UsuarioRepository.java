package com.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tienda.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsuario(String usuario);
    Optional<Usuario> findByCedula(String cedula);
    boolean existsByUsuario(String usuario);
    boolean existsByCedula(String cedula);
}