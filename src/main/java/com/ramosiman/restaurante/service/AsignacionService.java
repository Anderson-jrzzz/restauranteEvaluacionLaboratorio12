package com.ramosiman.restaurante.service;

import com.ramosiman.restaurante.entity.Asignacion;
import com.ramosiman.restaurante.entity.Cliente;
import com.ramosiman.restaurante.entity.Mesa;
import com.ramosiman.restaurante.repository.AsignacionRepository;
import com.ramosiman.restaurante.repository.MesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AsignacionService {

    @Autowired
    private AsignacionRepository asignacionRepository;

    @Autowired
    private MesaRepository mesaRepository;

    /**
     * Asigna una mesa disponible a un cliente
     */
    @Transactional
    public Asignacion asignarMesa(Cliente cliente, Long idMesa) {
        // Buscar la mesa
        Mesa mesa = mesaRepository.findById(idMesa)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada"));

        // Verificar que la mesa esté disponible
        if (mesa.getEstado() != Mesa.EstadoMesa.DISPONIBLE) {
            throw new RuntimeException("La mesa no está disponible");
        }

        // Crear la asignación
        Asignacion asignacion = new Asignacion();
        asignacion.setCliente(cliente);
        asignacion.setMesa(mesa);
        asignacion.setFechaHoraInicio(LocalDateTime.now());
        asignacion.setEstado(Asignacion.EstadoAsignacion.ACTIVA);

        // Cambiar el estado de la mesa a OCUPADA
        mesa.setEstado(Mesa.EstadoMesa.OCUPADA);
        mesaRepository.save(mesa);

        // Guardar la asignación
        return asignacionRepository.save(asignacion);
    }

    /**
     * Finaliza el servicio de una asignación
     */
    @Transactional
    public void finalizarServicio(Long idAsignacion) {
        Asignacion asignacion = asignacionRepository.findById(idAsignacion)
                .orElseThrow(() -> new RuntimeException("Asignación no encontrada"));

        // Marcar la asignación como finalizada
        asignacion.setEstado(Asignacion.EstadoAsignacion.FINALIZADA);
        asignacion.setFechaHoraFin(LocalDateTime.now());
        asignacionRepository.save(asignacion);

        // Liberar la mesa (cambiar estado a DISPONIBLE)
        Mesa mesa = asignacion.getMesa();
        mesa.setEstado(Mesa.EstadoMesa.DISPONIBLE);
        mesaRepository.save(mesa);
    }

    /**
     * Lista todas las asignaciones activas
     */
    public List<Asignacion> listarAsignacionesActivas() {
        return asignacionRepository.findAllAsignacionesActivas();
    }

    /**
     * Lista todas las asignaciones
     */
    public List<Asignacion> listarTodas() {
        return asignacionRepository.findAll();
    }

    /**
     * Busca una asignación por ID
     */
    public Optional<Asignacion> buscarPorId(Long id) {
        return asignacionRepository.findById(id);
    }

    /**
     * Busca asignaciones de un cliente
     */
    public List<Asignacion> buscarPorCliente(Long idCliente) {
        return asignacionRepository.findByClienteIdCliente(idCliente);
    }

    /**
     * Busca mesas disponibles
     */
    public List<Mesa> buscarMesasDisponibles() {
        return mesaRepository.findByEstado(Mesa.EstadoMesa.DISPONIBLE);
    }
}
