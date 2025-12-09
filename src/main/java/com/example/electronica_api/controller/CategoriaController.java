package com.example.electronica_api.controller;

import com.example.electronica_api.dto.*;
import com.example.electronica_api.service.CategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Controlador REST para gestionar categorías
 * Proporciona operaciones CRUD para el catálogo
 * 
 * Endpoint base: /api/v1/categorias
 */
@RestController
@RequestMapping("/api/v1/categorias")
@RequiredArgsConstructor
@Validated
public class CategoriaController {
    
    private final CategoriaService categoriaService;
    
    /**
     * GET - Obtener todas las categorías
     * @return Lista de todas las categorías
     */
    @GetMapping
    public ResponseEntity<ApiResponse<?>> obtenerTodas() {
        List<CategoriaDTO> categorias = categoriaService.obtenerTodas();
        ApiResponse<?> response = ApiResponse.success(categorias, "Categorías obtenidas exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Obtener solo categorías activas
     * @return Lista de categorías activas
     */
    @GetMapping("/activas")
    public ResponseEntity<ApiResponse<?>> obtenerActivas() {
        List<CategoriaDTO> categorias = categoriaService.obtenerActivas();
        ApiResponse<?> response = ApiResponse.success(categorias, "Categorías activas obtenidas exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Obtener categoría por ID
     * @param id ID de la categoría
     * @return Categoría encontrada
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> obtenerPorId(@PathVariable Long id) {
        CategoriaDTO categoria = categoriaService.obtenerPorId(id);
        ApiResponse<?> response = ApiResponse.success(categoria, "Categoría obtenida exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Obtener categoría por nombre
     * @param nombre Nombre de la categoría
     * @return Categoría encontrada
     */
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<ApiResponse<?>> obtenerPorNombre(@PathVariable String nombre) {
        CategoriaDTO categoria = categoriaService.obtenerPorNombre(nombre);
        ApiResponse<?> response = ApiResponse.success(categoria, "Categoría obtenida exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * POST - Crear nueva categoría
     * @param createDto Datos de la nueva categoría
     * @return Categoría creada
     */
    @PostMapping
    public ResponseEntity<ApiResponse<?>> crear(@Valid @RequestBody CategoriaCreateDTO createDto) {
        CategoriaDTO dto = CategoriaDTO.builder()
                .nombre(createDto.getNombre())
                .descripcion(createDto.getDescripcion())
                .activo(true)
                .build();
        
        CategoriaDTO categoriaCreada = categoriaService.crear(dto);
        ApiResponse<?> response = ApiResponse.success(categoriaCreada, "Categoría creada exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * PUT - Actualizar categoría completa
     * @param id ID de la categoría
     * @param updateDto Datos actualizados
     * @return Categoría actualizada
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(
            @PathVariable Long id, 
            @Valid @RequestBody CategoriaUpdateDTO updateDto) {
        CategoriaDTO actual = categoriaService.obtenerPorId(id);
        CategoriaDTO dto = CategoriaDTO.builder()
                .id(actual.getId())
                .nombre(updateDto.getNombre() != null ? updateDto.getNombre() : actual.getNombre())
                .descripcion(updateDto.getDescripcion() != null ? updateDto.getDescripcion() : actual.getDescripcion())
                .activo(updateDto.getActivo() != null ? updateDto.getActivo() : actual.getActivo())
                .build();
        
        CategoriaDTO categoriaActualizada = categoriaService.actualizar(id, dto);
        ApiResponse<?> response = ApiResponse.success(categoriaActualizada, "Categoría actualizada exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * PATCH - Actualizar categoría parcialmente
     * @param id ID de la categoría
     * @param updateDto Datos parciales a actualizar
     * @return Categoría actualizada
     */
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizarParcial(
            @PathVariable Long id, 
            @RequestBody CategoriaUpdateDTO updateDto) {
        CategoriaDTO actual = categoriaService.obtenerPorId(id);
        CategoriaDTO dto = CategoriaDTO.builder()
                .id(actual.getId())
                .nombre(updateDto.getNombre() != null ? updateDto.getNombre() : actual.getNombre())
                .descripcion(updateDto.getDescripcion() != null ? updateDto.getDescripcion() : actual.getDescripcion())
                .activo(updateDto.getActivo() != null ? updateDto.getActivo() : actual.getActivo())
                .build();
        
        CategoriaDTO categoriaActualizada = categoriaService.actualizarParcial(id, dto);
        ApiResponse<?> response = ApiResponse.success(categoriaActualizada, "Categoría actualizada parcialmente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * DELETE - Eliminar categoría completamente
     * @param id ID de la categoría
     * @return Respuesta sin contenido
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * PUT - Desactivar categoría (soft delete)
     * @param id ID de la categoría
     * @return Categoría desactivada
     */
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<ApiResponse<?>> desactivar(@PathVariable Long id) {
        CategoriaDTO categoriaDesactivada = categoriaService.desactivar(id);
        ApiResponse<?> response = ApiResponse.success(categoriaDesactivada, "Categoría desactivada exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * PUT - Activar categoría desactivada
     * @param id ID de la categoría
     * @return Categoría activada
     */
    @PutMapping("/{id}/activar")
    public ResponseEntity<ApiResponse<?>> activar(@PathVariable Long id) {
        CategoriaDTO actual = categoriaService.obtenerPorId(id);
        CategoriaDTO dto = CategoriaDTO.builder()
                .id(actual.getId())
                .nombre(actual.getNombre())
                .descripcion(actual.getDescripcion())
                .activo(true)
                .build();
        
        CategoriaDTO categoriaActivada = categoriaService.actualizar(id, dto);
        ApiResponse<?> response = ApiResponse.success(categoriaActivada, "Categoría activada exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
}
