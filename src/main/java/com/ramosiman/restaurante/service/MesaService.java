package com.ramosiman.restaurante.service;

import com.ramosiman.restaurante.entity.Mesa;
import com.ramosiman.restaurante.repository.MesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MesaService {

    @Autowired
    private MesaRepository mesaRepository;

    // Listar todas las mesas
    public List<Mesa> listarTodas() {
        return mesaRepository.findAll();
    }

    // Buscar mesa por ID
    public Optional<Mesa> buscarPorId(Long id) {
        return mesaRepository.findById(id);
    }

    // Guardar o actualizar mesa
    public Mesa guardar(Mesa mesa) {
        return mesaRepository.save(mesa);
    }

    // Eliminar mesa
    public void eliminar(Long id) {
        mesaRepository.deleteById(id);
    }

    // Buscar mesas por estado (DISPONIBLE, OCUPADA, etc.)
    public List<Mesa> listarPorEstado(Mesa.EstadoMesa estado) {
        return mesaRepository.findByEstado(estado);
    }

    // Buscar mesa por número
    public Mesa buscarPorNumero(String numero) {
        return mesaRepository.findByNumero(numero);
    }
}