package com.example.electronica_api.dto;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para actualizar un pedido existente
 * Utilizado en PUT requests
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoUpdateDTO {
    
    private String estado;
    
    @Size(max = 300, message = "Las notas no pueden exceder 300 caracteres")
    private String notas;
}
