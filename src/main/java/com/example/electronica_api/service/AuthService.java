package com.example.electronica_api.service;

import com.example.electronica_api.dto.LoginDTO;
import com.example.electronica_api.dto.RegisterDTO;
import com.example.electronica_api.dto.AuthResponseDTO;
import com.example.electronica_api.entity.Usuario;
import com.example.electronica_api.exception.BadRequestException;
import com.example.electronica_api.repository.UsuarioRepository;
import com.example.electronica_api.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthService {
    
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    
    /**
     * Registrar nuevo usuario
     */
    public AuthResponseDTO registrar(RegisterDTO dto) {
        // Validar que el usuario no exista
        if (usuarioRepository.existsByUsername(dto.getUsername())) {
            throw new BadRequestException("El usuario '" + dto.getUsername() + "' ya existe");
        }
        
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new BadRequestException("El email '" + dto.getEmail() + "' ya está registrado");
        }
        
        // Crear nuevo usuario
        Usuario usuario = Usuario.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .rol(Usuario.Rol.VENDEDOR) // Rol por defecto: VENDEDOR
                .activo(true)
                .build();
        
        Usuario savedUsuario = usuarioRepository.save(usuario);
        
        // Generar token
        String token = tokenProvider.generateToken(savedUsuario);
        
        return AuthResponseDTO.of(
                token,
                savedUsuario.getUsername(),
                savedUsuario.getEmail(),
                savedUsuario.getRol().name(),
                tokenProvider.getExpirationSeconds()
        );
    }
    
    /**
     * Login de usuario
     */
    public AuthResponseDTO login(LoginDTO dto) {
        try {
            // Autenticar usuario
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            dto.getUsername(),
                            dto.getPassword()
                    )
            );
            
            // Obtener usuario autenticado
            Usuario usuario = usuarioRepository.findByUsername(dto.getUsername())
                    .orElseThrow(() -> new BadRequestException("Usuario no encontrado"));
            
            // Generar token
            String token = tokenProvider.generateToken(usuario);
            
            return AuthResponseDTO.of(
                    token,
                    usuario.getUsername(),
                    usuario.getEmail(),
                    usuario.getRol().name(),
                    tokenProvider.getExpirationSeconds()
            );
        } catch (Exception e) {
            throw new BadRequestException("Credenciales inválidas");
        }
    }
    
    /**
     * Obtener usuario por username
     */
    public Usuario obtenerPorUsername(String username) {
        return usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("Usuario no encontrado: " + username));
    }
    
    /**
     * Obtener usuario por email
     */
    public Usuario obtenerPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("Email no registrado: " + email));
    }
    
    /**
     * Validar si usuario existe
     */
    public boolean existeUsuario(String username) {
        return usuarioRepository.existsByUsername(username);
    }
}
