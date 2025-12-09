package com.example.electronica_api.controller;

import com.example.electronica_api.dto.ApiResponse;
import com.example.electronica_api.dto.AuthResponseDTO;
import com.example.electronica_api.dto.LoginDTO;
import com.example.electronica_api.dto.RegisterDTO;
import com.example.electronica_api.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthService authService;
    
    /**
     * POST - Registrar nuevo usuario
     * @param dto Datos de registro (username, email, password)
     * @return Token JWT y datos del usuario
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterDTO dto) {
        AuthResponseDTO response = authService.registrar(dto);
        
        ApiResponse<?> apiResponse = ApiResponse.success(
                response,
                "Usuario registrado exitosamente. Token generado."
        );
        apiResponse.setTimestamp(LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }
    
    /**
     * POST - Login de usuario
     * @param dto Credenciales (username, password)
     * @return Token JWT y datos del usuario
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDTO dto) {
        AuthResponseDTO response = authService.login(dto);
        
        ApiResponse<?> apiResponse = ApiResponse.success(
                response,
                "Login exitoso. Token generado."
        );
        apiResponse.setTimestamp(LocalDateTime.now());
        
        return ResponseEntity.ok(apiResponse);
    }
    
    /**
     * POST - Logout (opcional - el token simplemente se descarta en el cliente)
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        ApiResponse<?> apiResponse = ApiResponse.success(
                null,
                "Logout exitoso. Descarta el token en el cliente."
        );
        apiResponse.setTimestamp(LocalDateTime.now());
        
        return ResponseEntity.ok(apiResponse);
    }
    
    /**
     * GET - Validar que el token es válido
     * @return Usuario autenticado actual
     */
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser() {
        // Este endpoint solo es accesible con un token válido
        // El usuario actual se obtiene de SecurityContextHolder
        ApiResponse<?> apiResponse = ApiResponse.success(
                null,
                "Token válido. Usuario autenticado."
        );
        apiResponse.setTimestamp(LocalDateTime.now());
        
        return ResponseEntity.ok(apiResponse);
    }
}
