package com.ramosiman.restaurante.service;

import com.ramosiman.restaurante.entity.Cliente;
import com.ramosiman.restaurante.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // Listar todos los clientes
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    // Buscar cliente por ID
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    // Guardar o actualizar cliente
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    // Eliminar cliente por ID
    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }

    // Buscar cliente por DNI
    public Optional<Cliente> buscarPorDni(String dni) {
        return clienteRepository.findByDni(dni);
    }

    // Listar clientes activos/inactivos
    public List<Cliente> listarPorEstado(boolean estado) {
        return (List<Cliente>) clienteRepository.findByEstado(estado);
    }
}
