package com.tienda.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.tienda.repository.ProveedorRepository;
import com.tienda.model.Proveedor;
import java.util.List;
import java.util.Optional;

@Service
public class ProveedorService {
    
    @Autowired
    private ProveedorRepository proveedorRepository;
    
    @Transactional
    public Proveedor crearProveedor(Proveedor proveedor) {
        if (proveedorRepository.existsByNit(proveedor.getNit())) {
            throw new RuntimeException("El NIT ya está registrado");
        }
        return proveedorRepository.save(proveedor);
    }
    
    public Optional<Proveedor> buscarPorNit(String nit) {
        return proveedorRepository.findByNit(nit);
    }
    
    public List<Proveedor> listarTodos() {
        return proveedorRepository.findAll();
    }
    
    @Transactional
    public Proveedor actualizarProveedor(String nit, Proveedor proveedorActualizado) {
        Proveedor proveedor = proveedorRepository.findByNit(nit)
            .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
        
        proveedor.setNombreProveedor(proveedorActualizado.getNombreProveedor());
        proveedor.setDireccion(proveedorActualizado.getDireccion());
        proveedor.setTelefono(proveedorActualizado.getTelefono());
        proveedor.setCiudad(proveedorActualizado.getCiudad());
        
        return proveedorRepository.save(proveedor);
    }
    
    @Transactional
    public void eliminarProveedor(String nit) {
        Proveedor proveedor = proveedorRepository.findByNit(nit)
            .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
        proveedorRepository.delete(proveedor);
    }
}