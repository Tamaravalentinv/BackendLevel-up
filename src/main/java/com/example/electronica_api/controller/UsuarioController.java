package com.example.electronica_api.controller;

import com.example.electronica_api.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * Controlador REST para gestionar usuarios
 * Las operaciones de autenticación se manejan vía AuthController
 * 
 * Endpoint base: /api/v1/usuarios
 */
@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
@Validated
public class UsuarioController {
    
    /**
     * GET - Estado del servidor (health check)
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<?>> health() {
        ApiResponse<?> response = ApiResponse.success(
                "Sistema de gestión de usuarios operativo",
                "Health check exitoso"
        );
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Información de usuario autenticado
     * Solo disponible después de autenticarse
     */
    @GetMapping("/perfil")
    public ResponseEntity<ApiResponse<?>> obtenerPerfilActual() {
        ApiResponse<?> response = ApiResponse.success(
                "Perfil de usuario autenticado",
                "Acceso solo disponible con autenticación JWT"
        );
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
}
