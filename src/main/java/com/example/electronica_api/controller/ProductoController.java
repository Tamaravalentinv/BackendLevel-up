package com.example.electronica_api.controller;

import com.example.electronica_api.dto.*;
import com.example.electronica_api.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Controlador REST para gestionar productos
 * Proporciona operaciones CRUD completas y búsqueda avanzada
 * 
 * Endpoint base: /api/v1/productos
 */
@RestController
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
@Validated
public class ProductoController {
    
    private final ProductoService productoService;
    
    /**
     * GET - Obtener todos los productos
     * @return Lista de todos los productos
     */
    @GetMapping
    public ResponseEntity<ApiResponse<?>> obtenerTodos() {
        List<ProductoDTO> productos = productoService.obtenerTodos();
        ApiResponse<?> response = ApiResponse.success(productos, "Productos obtenidos exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Obtener solo productos activos
     * @return Lista de productos activos
     */
    @GetMapping("/activos")
    public ResponseEntity<ApiResponse<?>> obtenerActivos() {
        List<ProductoDTO> productos = productoService.obtenerActivos();
        ApiResponse<?> response = ApiResponse.success(productos, "Productos activos obtenidos exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Obtener producto por ID
     * @param id ID del producto (path variable)
     * @return Producto encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> obtenerPorId(@PathVariable Long id) {
        ProductoDTO producto = productoService.obtenerPorId(id);
        ApiResponse<?> response = ApiResponse.success(producto, "Producto obtenido exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Obtener producto por SKU
     * @param sku SKU del producto (path variable)
     * @return Producto encontrado
     */
    @GetMapping("/sku/{sku}")
    public ResponseEntity<ApiResponse<?>> obtenerPorSku(@PathVariable String sku) {
        ProductoDTO producto = productoService.obtenerPorSku(sku);
        ApiResponse<?> response = ApiResponse.success(producto, "Producto obtenido por SKU");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Obtener productos por categoría
     * @param categoria Nombre de la categoría (path variable)
     * @return Lista de productos de esa categoría
     */
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<ApiResponse<?>> obtenerPorCategoria(@PathVariable String categoria) {
        List<ProductoDTO> productos = productoService.obtenerPorCategoria(categoria);
        ApiResponse<?> response = ApiResponse.success(productos, "Productos de la categoría obtenidos exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Buscar productos por nombre
     * @param nombre Nombre del producto (búsqueda parcial, case-insensitive)
     * @return Lista de productos encontrados
     */
    @GetMapping("/buscar")
    public ResponseEntity<ApiResponse<?>> buscarPorNombre(@RequestParam String nombre) {
        List<ProductoDTO> productos = productoService.buscarPorNombre(nombre);
        ApiResponse<?> response = ApiResponse.success(productos, "Búsqueda completada exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * POST - Crear nuevo producto
     * @param createDto Datos del nuevo producto
     * @return Producto creado con ID generado
     */
    @PostMapping
    public ResponseEntity<ApiResponse<?>> crear(@Valid @RequestBody ProductoCreateDTO createDto) {
        // Convertir CreateDTO a DTO para usar método existente
        ProductoDTO dto = ProductoDTO.builder()
                .nombre(createDto.getNombre())
                .descripcion(createDto.getDescripcion())
                .precio(createDto.getPrecio())
                .stock(createDto.getStock())
                .categoria(createDto.getCategoria())
                .sku(createDto.getSku())
                .activo(true)
                .rating(0.0)
                .build();
        
        ProductoDTO productoCreado = productoService.crear(dto);
        ApiResponse<?> response = ApiResponse.success(productoCreado, "Producto creado exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * PUT - Actualizar producto completo
     * @param id ID del producto (path variable)
     * @param updateDto Datos completos actualizados del producto
     * @return Producto actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(
            @PathVariable Long id, 
            @Valid @RequestBody ProductoUpdateDTO updateDto) {
        // Obtener producto actual y actualizarlo
        ProductoDTO actual = productoService.obtenerPorId(id);
        ProductoDTO dto = ProductoDTO.builder()
                .id(actual.getId())
                .nombre(updateDto.getNombre() != null ? updateDto.getNombre() : actual.getNombre())
                .descripcion(updateDto.getDescripcion() != null ? updateDto.getDescripcion() : actual.getDescripcion())
                .precio(updateDto.getPrecio() != null ? updateDto.getPrecio() : actual.getPrecio())
                .stock(updateDto.getStock() != null ? updateDto.getStock() : actual.getStock())
                .categoria(updateDto.getCategoria() != null ? updateDto.getCategoria() : actual.getCategoria())
                .sku(actual.getSku())
                .activo(updateDto.getActivo() != null ? updateDto.getActivo() : actual.getActivo())
                .rating(updateDto.getRating() != null ? updateDto.getRating() : actual.getRating())
                .build();
        
        ProductoDTO productoActualizado = productoService.actualizar(id, dto);
        ApiResponse<?> response = ApiResponse.success(productoActualizado, "Producto actualizado exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * PATCH - Actualizar parcialmente un producto
     * @param id ID del producto (path variable)
     * @param updateDto Datos parciales a actualizar
     * @return Producto actualizado
     */
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizarParcial(
            @PathVariable Long id, 
            @RequestBody ProductoUpdateDTO updateDto) {
        // Actualizar solo los campos que se proporcionen
        ProductoDTO actual = productoService.obtenerPorId(id);
        ProductoDTO dto = ProductoDTO.builder()
                .id(actual.getId())
                .nombre(updateDto.getNombre() != null ? updateDto.getNombre() : actual.getNombre())
                .descripcion(updateDto.getDescripcion() != null ? updateDto.getDescripcion() : actual.getDescripcion())
                .precio(updateDto.getPrecio() != null ? updateDto.getPrecio() : actual.getPrecio())
                .stock(updateDto.getStock() != null ? updateDto.getStock() : actual.getStock())
                .categoria(updateDto.getCategoria() != null ? updateDto.getCategoria() : actual.getCategoria())
                .sku(actual.getSku())
                .activo(updateDto.getActivo() != null ? updateDto.getActivo() : actual.getActivo())
                .rating(updateDto.getRating() != null ? updateDto.getRating() : actual.getRating())
                .build();
        
        ProductoDTO productoActualizado = productoService.actualizarParcial(id, dto);
        ApiResponse<?> response = ApiResponse.success(productoActualizado, "Producto actualizado parcialmente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * DELETE - Eliminar producto completamente (hard delete)
     * @param id ID del producto (path variable)
     * @return Respuesta sin contenido
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * PUT - Desactivar producto (soft delete)
     * @param id ID del producto (path variable)
     * @return Producto desactivado
     */
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<ApiResponse<?>> desactivar(@PathVariable Long id) {
        ProductoDTO productoDesactivado = productoService.desactivar(id);
        ApiResponse<?> response = ApiResponse.success(productoDesactivado, "Producto desactivado exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * PUT - Activar producto
     * @param id ID del producto (path variable)
     * @return Producto activado
     */
    @PutMapping("/{id}/activar")
    public ResponseEntity<ApiResponse<?>> activar(@PathVariable Long id) {
        // Desactivar obtiene el producto y lo marca como inactivo, invertimos para activarlo
        ProductoDTO actual = productoService.obtenerPorId(id);
        ProductoDTO dto = ProductoDTO.builder()
                .id(actual.getId())
                .nombre(actual.getNombre())
                .descripcion(actual.getDescripcion())
                .precio(actual.getPrecio())
                .stock(actual.getStock())
                .categoria(actual.getCategoria())
                .sku(actual.getSku())
                .activo(true)
                .rating(actual.getRating())
                .build();
        
        ProductoDTO productoActivado = productoService.actualizar(id, dto);
        ApiResponse<?> response = ApiResponse.success(productoActivado, "Producto activado exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
}
