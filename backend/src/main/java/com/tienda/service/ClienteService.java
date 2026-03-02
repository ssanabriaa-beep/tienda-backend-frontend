package com.tienda.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.tienda.repository.ClienteRepository;
import com.tienda.model.Cliente;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    @Transactional
    public Cliente crearCliente(Cliente cliente) {
        if (clienteRepository.existsByCedula(cliente.getCedula())) {
            throw new RuntimeException("La cédula ya está registrada");
        }
        return clienteRepository.save(cliente);
    }
    
    public Optional<Cliente> buscarPorCedula(String cedula) {
        return clienteRepository.findByCedula(cedula);
    }
    
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }
    
    @Transactional
    public Cliente actualizarCliente(String cedula, Cliente clienteActualizado) {
        Cliente cliente = clienteRepository.findByCedula(cedula)
            .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        
        cliente.setNombreCompleto(clienteActualizado.getNombreCompleto());
        cliente.setDireccion(clienteActualizado.getDireccion());
        cliente.setTelefono(clienteActualizado.getTelefono());
        cliente.setEmail(clienteActualizado.getEmail());
        
        return clienteRepository.save(cliente);
    }
    
    @Transactional
    public void eliminarCliente(String cedula) {
        Cliente cliente = clienteRepository.findByCedula(cedula)
            .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        clienteRepository.delete(cliente);
    }
}