package com.ramosiman.restaurante.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditoriaAspect {

    @AfterReturning("execution(* com.ramosiman.restaurante.controller.*.*(..)) && !execution(* com.ramosiman.restaurante.controller.AuthController.login(..))")
    public void registrarAccion(JoinPoint joinPoint) {
        String metodo = joinPoint.getSignature().getName();
        String clase = joinPoint.getTarget().getClass().getSimpleName();
        System.out.println("[AUDITORÍA] " + LocalDateTime.now() + " - Método ejecutado: " + clase + "." + metodo);
    }
}