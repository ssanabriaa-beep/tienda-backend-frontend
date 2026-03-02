package com.tienda.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.tienda.repository.UsuarioRepository;
import com.tienda.model.Usuario;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Transactional
    public Usuario crearUsuario(Usuario usuario) {
        if (usuarioRepository.existsByUsuario(usuario.getUsuario())) {
            throw new RuntimeException("El nombre de usuario ya existe");
        }
        if (usuarioRepository.existsByCedula(usuario.getCedula())) {
            throw new RuntimeException("La cédula ya está registrada");
        }
        return usuarioRepository.save(usuario);
    }
    
    public Optional<Usuario> buscarPorCedula(String cedula) {
        return usuarioRepository.findByCedula(cedula);
    }
    
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
    
    @Transactional
    public Usuario actualizarUsuario(String cedula, Usuario usuarioActualizado) {
        Usuario usuario = usuarioRepository.findByCedula(cedula)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        usuario.setNombreCompleto(usuarioActualizado.getNombreCompleto());
        usuario.setEmail(usuarioActualizado.getEmail());
        usuario.setUsuario(usuarioActualizado.getUsuario());
        if (usuarioActualizado.getPassword() != null && !usuarioActualizado.getPassword().isEmpty()) {
            usuario.setPassword(usuarioActualizado.getPassword());
        }
        
        return usuarioRepository.save(usuario);
    }
    
    @Transactional
    public void eliminarUsuario(String cedula) {
        Usuario usuario = usuarioRepository.findByCedula(cedula)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuarioRepository.delete(usuario);
    }
    
    // Para el login
    public Usuario login(String usuario, String password) {
        return usuarioRepository.findByUsuario(usuario)
            .filter(u -> u.getPassword().equals(password))
            .orElseThrow(() -> new RuntimeException("Usuario o contraseña incorrectos"));
    }
    
    @Transactional
    public void crearUsuarioInicial() {
        if (!usuarioRepository.existsByUsuario("admininicial")) {
            Usuario admin = new Usuario();
            admin.setCedula("0000000000");
            admin.setNombreCompleto("Administrador Inicial");
            admin.setEmail("admin@tienda.com");
            admin.setUsuario("admininicial");
            admin.setPassword("admin123456");
            usuarioRepository.save(admin);
            System.out.println("Usuario admininicial creado");
        }
    }
}