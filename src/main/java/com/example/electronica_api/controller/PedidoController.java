package com.example.electronica_api.controller;

import com.example.electronica_api.dto.*;
import com.example.electronica_api.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Controlador REST para gestionar pedidos
 * Proporciona operaciones CRUD y gestión de estados
 * 
 * Endpoint base: /api/v1/pedidos
 */
@RestController
@RequestMapping("/api/v1/pedidos")
@RequiredArgsConstructor
@Validated
public class PedidoController {
    
    private final PedidoService pedidoService;
    
    /**
     * GET - Obtener todos los pedidos
     */
    @GetMapping
    public ResponseEntity<ApiResponse<?>> obtenerTodos() {
        List<PedidoDTO> pedidos = pedidoService.obtenerTodos();
        ApiResponse<?> response = ApiResponse.success(pedidos, "Pedidos obtenidos exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Obtener pedido por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> obtenerPorId(@PathVariable Long id) {
        PedidoDTO pedido = pedidoService.obtenerPorId(id);
        ApiResponse<?> response = ApiResponse.success(pedido, "Pedido obtenido exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Obtener pedido por número de pedido
     */
    @GetMapping("/numero/{numeroPedido}")
    public ResponseEntity<ApiResponse<?>> obtenerPorNumeroPedido(@PathVariable String numeroPedido) {
        PedidoDTO pedido = pedidoService.obtenerPorNumeroPedido(numeroPedido);
        ApiResponse<?> response = ApiResponse.success(pedido, "Pedido obtenido por número");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET - Obtener pedidos de un cliente
     */
    @GetMapping("/cliente/{email}")
    public ResponseEntity<ApiResponse<?>> obtenerPorEmailCliente(@PathVariable String email) {
        List<PedidoDTO> pedidos = pedidoService.obtenerPorEmailCliente(email);
        ApiResponse<?> response = ApiResponse.success(pedidos, "Pedidos del cliente obtenidos");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * POST - Crear nuevo pedido
     */
    @PostMapping
    public ResponseEntity<ApiResponse<?>> crear(@Valid @RequestBody PedidoCreateDTO createDto) {
        String numeroPedido = "PED-" + System.currentTimeMillis();
        
        PedidoDTO dto = PedidoDTO.builder()
                .numeroPedido(numeroPedido)
                .emailCliente(createDto.getEmailCliente())
                .montoTotal(createDto.getMontoTotal().doubleValue())
                .notas(createDto.getNotas())
                .build();
        
        PedidoDTO pedidoCreado = pedidoService.crear(dto);
        ApiResponse<?> response = ApiResponse.success(pedidoCreado, "Pedido creado exitosamente");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * PUT - Actualizar pedido
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(
            @PathVariable Long id, 
            @Valid @RequestBody PedidoUpdateDTO updateDto) {
        PedidoDTO actual = pedidoService.obtenerPorId(id);
        PedidoDTO dto = PedidoDTO.builder()
                .id(actual.getId())
                .numeroPedido(actual.getNumeroPedido())
                .emailCliente(actual.getEmailCliente())
                .montoTotal(actual.getMontoTotal())
                .estado(updateDto.getEstado() != null ? updateDto.getEstado() : actual.getEstado())
                .notas(updateDto.getNotas() != null ? updateDto.getNotas() : actual.getNotas())
                .build();
        
        PedidoDTO pedidoActualizado = pedidoService.actualizar(id, dto);
        ApiResponse<?> response = ApiResponse.success(pedidoActualizado, "Pedido actualizado");
        response.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
    
    /**
     * DELETE - Eliminar pedido
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pedidoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
