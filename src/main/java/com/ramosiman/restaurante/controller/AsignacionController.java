package com.ramosiman.restaurante.controller;

import com.ramosiman.restaurante.entity.Asignacion;
import com.ramosiman.restaurante.entity.Cliente;
import com.ramosiman.restaurante.entity.Mesa;
import com.ramosiman.restaurante.service.AsignacionService;
import com.ramosiman.restaurante.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/asignaciones")
public class AsignacionController {

    @Autowired
    private AsignacionService asignacionService;

    @Autowired
    private ClienteService clienteService;

    /**
     * Listar todas las asignaciones activas
     */
    @GetMapping
    public String listarAsignaciones(Model model) {
        List<Asignacion> asignaciones = asignacionService.listarAsignacionesActivas();
        model.addAttribute("asignaciones", asignaciones);
        return "asignaciones/listar";
    }

    /**
     * Mostrar formulario para asignar mesa a un cliente
     */
    @GetMapping("/nueva")
    public String nuevaAsignacion(Model model) {
        List<Cliente> clientes = clienteService.listarTodos();
        List<Mesa> mesasDisponibles = asignacionService.buscarMesasDisponibles();
        
        model.addAttribute("clientes", clientes);
        model.addAttribute("mesas", mesasDisponibles);
        
        return "asignaciones/crear";
    }

    /**
     * Asignar mesa a un cliente
     */
    @PostMapping("/asignar")
    public String asignarMesa(@RequestParam Long idCliente, @RequestParam Long idMesa, Model model) {
        try {
            Cliente cliente = clienteService.buscarPorId(idCliente)
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
            
            asignacionService.asignarMesa(cliente, idMesa);
            
            return "redirect:/asignaciones?success=true";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return nuevaAsignacion(model);
        }
    }

    /**
     * Finalizar servicio de una asignación
     */
    @GetMapping("/finalizar/{id}")
    public String finalizarServicio(@PathVariable("id") Long id) {
        try {
            asignacionService.finalizarServicio(id);
            return "redirect:/asignaciones?finalized=true";
        } catch (Exception e) {
            return "redirect:/asignaciones?error=" + e.getMessage();
        }
    }

    /**
     * Ver historial completo de asignaciones
     */
    @GetMapping("/historial")
    public String verHistorial(Model model) {
        List<Asignacion> asignaciones = asignacionService.listarTodas();
        model.addAttribute("asignaciones", asignaciones);
        return "asignaciones/historial";
    }
}
