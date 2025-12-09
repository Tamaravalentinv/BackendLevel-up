package com.example.electronica_api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para respuesta de autenticación
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDTO {
    private String token;
    private String username;
    private String email;
    private String rol;
    private long expiresIn;

    /**
     * Factory method para crear AuthResponseDTO
     */
    public static AuthResponseDTO of(String token, String username, String email, String rol, long expiresIn) {
        return AuthResponseDTO.builder()
                .token(token)
                .username(username)
                .email(email)
                .rol(rol)
                .expiresIn(expiresIn)
                .build();
    }
}
