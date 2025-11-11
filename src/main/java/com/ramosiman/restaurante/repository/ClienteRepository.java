package com.ramosiman.restaurante.repository;

import com.ramosiman.restaurante.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    // Buscar cliente por DNI (útil para verificar duplicados)
    Optional<Cliente> findByDni(String dni);

    // Buscar cliente por estado (activo/inactivo)
    Iterable<Cliente> findByEstado(boolean estado);
}