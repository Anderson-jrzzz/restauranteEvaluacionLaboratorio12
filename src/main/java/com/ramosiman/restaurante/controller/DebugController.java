package com.ramosiman.restaurante.controller;

import com.ramosiman.restaurante.entity.Usuario;
import com.ramosiman.restaurante.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/debug")
public class DebugController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/usuarios")
    public Map<String, Object> listarUsuarios() {
        Map<String, Object> response = new HashMap<>();
        
        List<Usuario> usuarios = usuarioRepository.findAll();
        response.put("total", usuarios.size());
        response.put("usuarios", usuarios);
        
        return response;
    }

    @GetMapping("/test-password")
    public Map<String, Object> testPassword() {
        Map<String, Object> response = new HashMap<>();
        
        String passwordPlain = "123456";
        String hashInDB = "$2a$10$ebyC4Z5WKJ/7gOJGnbCFG.TErLkLVWvv7kV7bbLxjLKJ8H2L1LKIm";
        
        boolean matches = passwordEncoder.matches(passwordPlain, hashInDB);
        
        response.put("passwordPlain", passwordPlain);
        response.put("hashInDB", hashInDB);
        response.put("matches", matches);
        
        // Generar un nuevo hash para comparar
        String newHash = passwordEncoder.encode(passwordPlain);
        response.put("newHashGenerated", newHash);
        response.put("newHashMatches", passwordEncoder.matches(passwordPlain, newHash));
        
        return response;
    }
}
