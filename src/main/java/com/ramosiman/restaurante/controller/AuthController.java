package com.ramosiman.restaurante.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/admin-dashboard")
    public String adminDashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "dashboards/admin";
    }

    @GetMapping("/mozo-dashboard")
    public String mozoDashboard(Model model) {
        // Redirigir directamente a la lista de clientes
        return "redirect:/clientes";
    }

    @GetMapping("/cocinero-dashboard")
    public String cocineroDashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "dashboards/cocinero";
    }

    @GetMapping("/cajero-dashboard")
    public String cajeroDashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "dashboards/cajero";
    }
}
