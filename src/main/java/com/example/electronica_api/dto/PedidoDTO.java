package com.example.electronica_api.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoDTO {
    
    private Long id;
    
    @NotBlank(message = "El número de pedido es obligatorio")
    private String numeroPedido;
    
    @NotBlank(message = "El email del cliente es obligatorio")
    @Email(message = "El email debe ser válido")
    private String emailCliente;
    
    @NotNull(message = "El monto total es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a 0")
    private Double montoTotal;
    
    private String estado;
    
    @Size(max = 300, message = "Las notas no pueden exceder 300 caracteres")
    private String notas;
}
