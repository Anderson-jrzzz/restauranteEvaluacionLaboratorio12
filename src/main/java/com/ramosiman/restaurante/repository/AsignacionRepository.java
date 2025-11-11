package com.ramosiman.restaurante.repository;

import com.ramosiman.restaurante.entity.Asignacion;
import com.ramosiman.restaurante.entity.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AsignacionRepository extends JpaRepository<Asignacion, Long> {

    // Buscar asignaciones activas
    List<Asignacion> findByEstado(Asignacion.EstadoAsignacion estado);

    // Buscar asignación activa de una mesa específica
    @Query("SELECT a FROM Asignacion a WHERE a.mesa = :mesa AND a.estado = 'ACTIVA'")
    Optional<Asignacion> findAsignacionActivaPorMesa(Mesa mesa);

    // Buscar asignaciones por cliente
    List<Asignacion> findByClienteIdCliente(Long idCliente);

    // Buscar asignaciones activas ordenadas por fecha
    @Query("SELECT a FROM Asignacion a WHERE a.estado = 'ACTIVA' ORDER BY a.fechaHoraInicio DESC")
    List<Asignacion> findAllAsignacionesActivas();
}
