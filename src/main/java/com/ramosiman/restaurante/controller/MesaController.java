package com.ramosiman.restaurante.controller;

import com.ramosiman.restaurante.entity.Mesa;
import com.ramosiman.restaurante.service.MesaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/mesas")
public class MesaController {

    @Autowired
    private MesaService mesaService;

    // Listar todas las mesas
    @GetMapping
    public String listarMesas(Model model) {
        List<Mesa> lista = mesaService.listarTodas();
        model.addAttribute("mesas", lista);
        return "mesas/listar";
    }

    // Mostrar formulario para nueva mesa
    @GetMapping("/nuevo")
    public String nuevaMesa(Model model) {
        model.addAttribute("mesa", new Mesa());
        model.addAttribute("estados", Mesa.EstadoMesa.values());
        return "mesas/crear";
    }

    // Guardar mesa (crear o editar)
    @PostMapping("/guardar")
    public String guardarMesa(@Valid @ModelAttribute Mesa mesa, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("estados", Mesa.EstadoMesa.values());
            return mesa.getIdMesa() == null ? "mesas/crear" : "mesas/editar";
        }

        // Validar que el número de mesa sea único
        Mesa mesaExistente = mesaService.buscarPorNumero(mesa.getNumero());
        if (mesaExistente != null && !mesaExistente.getIdMesa().equals(mesa.getIdMesa())) {
            model.addAttribute("error", "Ya existe una mesa con el número " + mesa.getNumero());
            model.addAttribute("estados", Mesa.EstadoMesa.values());
            return mesa.getIdMesa() == null ? "mesas/crear" : "mesas/editar";
        }

        mesaService.guardar(mesa);
        return "redirect:/mesas";
    }

    // Editar mesa existente
    @GetMapping("/editar/{id}")
    public String editarMesa(@PathVariable("id") Long id, Model model) {
        Optional<Mesa> mesaOpt = mesaService.buscarPorId(id);
        if (mesaOpt.isPresent()) {
            model.addAttribute("mesa", mesaOpt.get());
            model.addAttribute("estados", Mesa.EstadoMesa.values());
            return "mesas/editar";
        } else {
            return "redirect:/mesas";
        }
    }

    // Eliminar mesa
    @GetMapping("/eliminar/{id}")
    public String eliminarMesa(@PathVariable("id") Long id) {
        mesaService.eliminar(id);
        return "redirect:/mesas";
    }
}
