package com.example.electronica_api.service;

import com.example.electronica_api.dto.PedidoDTO;
import com.example.electronica_api.entity.Pedido;
import com.example.electronica_api.exception.BadRequestException;
import com.example.electronica_api.exception.ResourceNotFoundException;
import com.example.electronica_api.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PedidoService {
    
    private final PedidoRepository pedidoRepository;
    
    // GET - Obtener todos los pedidos
    public List<PedidoDTO> obtenerTodos() {
        return pedidoRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    // GET - Obtener por ID
    public PedidoDTO obtenerPorId(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
        return convertirADTO(pedido);
    }
    
    // GET - Obtener por número de pedido
    public PedidoDTO obtenerPorNumeroPedido(String numeroPedido) {
        Pedido pedido = pedidoRepository.findByNumeroPedido(numeroPedido)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado: " + numeroPedido));
        return convertirADTO(pedido);
    }
    
    // GET - Obtener pedidos por email del cliente
    public List<PedidoDTO> obtenerPorEmailCliente(String email) {
        List<Pedido> pedidos = pedidoRepository.findByEmailCliente(email);
        if (pedidos.isEmpty()) {
            throw new ResourceNotFoundException("No hay pedidos para el email: " + email);
        }
        return pedidos.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    // GET - Obtener pedidos por estado
    public List<PedidoDTO> obtenerPorEstado(String estado) {
        validarEstado(estado);
        List<Pedido> pedidos = pedidoRepository.findByEstado(estado);
        if (pedidos.isEmpty()) {
            throw new ResourceNotFoundException("No hay pedidos con estado: " + estado);
        }
        return pedidos.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    // POST - Crear pedido
    public PedidoDTO crear(PedidoDTO dto) {
        if (dto.getMontoTotal() <= 0) {
            throw new BadRequestException("El monto total debe ser mayor a 0");
        }
        
        String numeroPedido = "PED-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        
        Pedido pedido = Pedido.builder()
                .numeroPedido(numeroPedido)
                .emailCliente(dto.getEmailCliente())
                .montoTotal(dto.getMontoTotal())
                .estado(Pedido.EstadoPedido.PENDIENTE)
                .fechaCreacion(LocalDateTime.now())
                .notas(dto.getNotas())
                .build();
        
        Pedido saved = pedidoRepository.save(pedido);
        return convertirADTO(saved);
    }
    
    // PUT - Actualizar pedido completo
    public PedidoDTO actualizar(Long id, PedidoDTO dto) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
        
        if (dto.getMontoTotal() <= 0) {
            throw new BadRequestException("El monto total debe ser mayor a 0");
        }
        
        if (dto.getEstado() != null) {
            validarEstado(dto.getEstado());
            pedido.setEstado(Pedido.EstadoPedido.valueOf(dto.getEstado().toUpperCase()));
        }
        
        pedido.setEmailCliente(dto.getEmailCliente());
        pedido.setMontoTotal(dto.getMontoTotal());
        pedido.setFechaActualizacion(LocalDateTime.now());
        pedido.setNotas(dto.getNotas());
        
        Pedido updated = pedidoRepository.save(pedido);
        return convertirADTO(updated);
    }
    
    // PATCH - Actualización parcial
    public PedidoDTO actualizarParcial(Long id, PedidoDTO dto) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
        
        if (dto.getMontoTotal() != null && dto.getMontoTotal() <= 0) {
            throw new BadRequestException("El monto total debe ser mayor a 0");
        }
        
        if (dto.getEmailCliente() != null) {
            pedido.setEmailCliente(dto.getEmailCliente());
        }
        
        if (dto.getMontoTotal() != null) {
            pedido.setMontoTotal(dto.getMontoTotal());
        }
        
        if (dto.getEstado() != null) {
            validarEstado(dto.getEstado());
            pedido.setEstado(Pedido.EstadoPedido.valueOf(dto.getEstado().toUpperCase()));
        }
        
        if (dto.getNotas() != null) {
            pedido.setNotas(dto.getNotas());
        }
        
        pedido.setFechaActualizacion(LocalDateTime.now());
        
        Pedido updated = pedidoRepository.save(pedido);
        return convertirADTO(updated);
    }
    
    // DELETE - Eliminar pedido
    public void eliminar(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
        pedidoRepository.delete(pedido);
    }
    
    // DELETE - Cancelar pedido (cambiar estado a CANCELADO)
    public PedidoDTO cancelar(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
        
        if (pedido.getEstado() == Pedido.EstadoPedido.ENTREGADO) {
            throw new BadRequestException("No se puede cancelar un pedido ya entregado");
        }
        
        pedido.setEstado(Pedido.EstadoPedido.CANCELADO);
        pedido.setFechaActualizacion(LocalDateTime.now());
        
        Pedido updated = pedidoRepository.save(pedido);
        return convertirADTO(updated);
    }
    
    // Método auxiliar para validar estado
    private void validarEstado(String estado) {
        try {
            Pedido.EstadoPedido.valueOf(estado.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Estado inválido: " + estado + 
                    ". Estados válidos: PENDIENTE, PROCESANDO, ENVIADO, ENTREGADO, CANCELADO");
        }
    }
    
    // Método auxiliar para convertir a DTO
    private PedidoDTO convertirADTO(Pedido pedido) {
        return PedidoDTO.builder()
                .id(pedido.getId())
                .numeroPedido(pedido.getNumeroPedido())
                .emailCliente(pedido.getEmailCliente())
                .montoTotal(pedido.getMontoTotal())
                .estado(pedido.getEstado().toString())
                .notas(pedido.getNotas())
                .build();
    }
}
