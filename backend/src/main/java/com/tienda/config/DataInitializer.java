package com.tienda.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.tienda.service.UsuarioService;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioService usuarioService;
    
    @Override
    public void run(String... args) throws Exception {
        // Crear usuario admininicial si no existe
        usuarioService.crearUsuarioInicial();
        System.out.println("✅ Verificación de usuario inicial completada");
    }
}