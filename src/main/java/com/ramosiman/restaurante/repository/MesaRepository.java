package com.ramosiman.restaurante.repository;

import com.ramosiman.restaurante.entity.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MesaRepository extends JpaRepository<Mesa, Long> {

    // Listar mesas por estado
    List<Mesa> findByEstado(Mesa.EstadoMesa estado);

    // Buscar mesa por número (único)
    Mesa findByNumero(String numero);
}
