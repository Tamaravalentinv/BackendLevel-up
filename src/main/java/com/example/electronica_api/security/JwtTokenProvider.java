package com.example.electronica_api.security;

import com.example.electronica_api.entity.Usuario;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Slf4j
@Service
public class JwtTokenProvider {
    
    @Value("${app.jwt.secret:my-secret-key-for-jwt-token-generation-must-be-at-least-256-bits-long-to-work-properly}")
    private String jwtSecret;
    
    @Value("${app.jwt.expiration:86400000}") // 24 horas en milisegundos
    private long jwtExpirationMs;
    
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }
    
    /**
     * Generar token JWT para un usuario
     */
    public String generateToken(Usuario usuario) {
        SecretKey key = getSigningKey();
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationMs);
        
        return Jwts.builder()
                .setSubject(usuario.getUsername())
                .claim("id", usuario.getId())
                .claim("email", usuario.getEmail())
                .claim("rol", usuario.getRol().name())
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }
    
    /**
     * Obtener Claims desde el token
     */
    private Claims getClaims(String token) {
        try {
            SecretKey key = getSigningKey();
            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (JwtException | IllegalArgumentException e) {
            log.error("Error al obtener claims: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * Obtener username del token
     */
    public String getUsernameFromToken(String token) {
        Claims claims = getClaims(token);
        return claims != null ? claims.getSubject() : null;
    }
    
    /**
     * Obtener ID del usuario del token
     */
    public Long getUserIdFromToken(String token) {
        Claims claims = getClaims(token);
        return claims != null ? claims.get("id", Long.class) : null;
    }
    
    /**
     * Obtener rol del usuario del token
     */
    public String getRolFromToken(String token) {
        Claims claims = getClaims(token);
        return claims != null ? claims.get("rol", String.class) : null;
    }
    
    /**
     * Obtener fecha de expiración del token
     */
    public Long getExpirationTimeFromToken(String token) {
        Claims claims = getClaims(token);
        if (claims != null) {
            Date expiration = claims.getExpiration();
            return expiration.getTime() - System.currentTimeMillis();
        }
        return null;
    }
    
    /**
     * Validar token JWT
     */
    public boolean validateToken(String token) {
        try {
            SecretKey key = getSigningKey();
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (MalformedJwtException ex) {
            log.error("Token JWT inválido: {}", ex.getMessage());
        } catch (ExpiredJwtException ex) {
            log.error("Token JWT expirado: {}", ex.getMessage());
        } catch (UnsupportedJwtException ex) {
            log.error("Token JWT no soportado: {}", ex.getMessage());
        } catch (IllegalArgumentException ex) {
            log.error("Claims string vacío: {}", ex.getMessage());
        }
        return false;
    }
    
    /**
     * Obtener tiempo de expiración en segundos
     */
    public long getExpirationSeconds() {
        return jwtExpirationMs / 1000;
    }
}



