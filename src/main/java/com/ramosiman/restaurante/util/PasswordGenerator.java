package com.ramosiman.restaurante.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String password = "123456";
        String encodedPassword = encoder.encode(password);
        System.out.println("Contraseña original: " + password);
        System.out.println("Contraseña encriptada: " + encodedPassword);
        
        // Verificar que funciona
        boolean matches = encoder.matches(password, encodedPassword);
        System.out.println("Verificación: " + matches);
    }
}
