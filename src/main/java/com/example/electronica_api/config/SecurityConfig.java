package com.example.electronica_api.config;

import com.example.electronica_api.security.JwtAuthenticationFilter;
import com.example.electronica_api.security.JwtAuthenticationEntryPoint;
import com.example.electronica_api.security.JwtAccessDeniedHandler;
import com.example.electronica_api.security.JwtTokenProvider;
import com.example.electronica_api.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class SecurityConfig {
    
    private final CustomUserDetailsService customUserDetailsService;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;
    private final JwtTokenProvider jwtTokenProvider;
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
    
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(customUserDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    
    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(JwtTokenProvider tokenProvider) {
        return new JwtAuthenticationFilter(tokenProvider, customUserDetailsService);
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .exceptionHandling(exception -> exception
                    .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                    .accessDeniedHandler(jwtAccessDeniedHandler)
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(authz -> authz
                    // Public endpoints
                    .requestMatchers("/api/v1/auth/**").permitAll()
                    .requestMatchers("/h2-console/**").permitAll()
                    
                    // === PRODUCTOS ===
                    // GET - TODOS pueden leer (ADMIN y VENDEDOR)
                    .requestMatchers(HttpMethod.GET, "/api/v1/productos/**").authenticated()
                    // POST, PUT, PATCH, DELETE - Solo ADMIN
                    .requestMatchers(HttpMethod.POST, "/api/v1/productos").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PUT, "/api/v1/productos/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PATCH, "/api/v1/productos/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, "/api/v1/productos/**").hasRole("ADMIN")
                    
                    // === CATEGORIAS ===
                    // GET - TODOS pueden leer
                    .requestMatchers(HttpMethod.GET, "/api/v1/categorias/**").authenticated()
                    // POST, PUT, PATCH, DELETE - Solo ADMIN
                    .requestMatchers(HttpMethod.POST, "/api/v1/categorias").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PUT, "/api/v1/categorias/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PATCH, "/api/v1/categorias/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, "/api/v1/categorias/**").hasRole("ADMIN")
                    
                    // === PEDIDOS ===
                    // GET - TODOS pueden leer sus propios pedidos
                    .requestMatchers(HttpMethod.GET, "/api/v1/pedidos/**").authenticated()
                    // POST - VENDEDOR puede crear pedidos (vender)
                    .requestMatchers(HttpMethod.POST, "/api/v1/pedidos").hasRole("VENDEDOR")
                    // PUT, PATCH - Solo ADMIN
                    .requestMatchers(HttpMethod.PUT, "/api/v1/pedidos/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PATCH, "/api/v1/pedidos/**").hasRole("ADMIN")
                    // DELETE - Solo ADMIN
                    .requestMatchers(HttpMethod.DELETE, "/api/v1/pedidos/**").hasRole("ADMIN")
                    
                    // === USUARIOS ===
                    // GET - Acceso autenticado
                    .requestMatchers(HttpMethod.GET, "/api/v1/usuarios/**").authenticated()
                    // Otros - Solo ADMIN
                    .requestMatchers("/api/v1/usuarios/**").hasRole("ADMIN")
                    
                    // Otros endpoints requieren autenticación
                    .anyRequest().authenticated()
            )
            .headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable()))
            .authenticationProvider(authenticationProvider())
            .addFilterBefore(jwtAuthenticationFilter(jwtTokenProvider), 
                    UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
}
