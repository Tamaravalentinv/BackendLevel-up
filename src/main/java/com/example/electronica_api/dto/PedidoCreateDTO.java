package com.example.electronica_api.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para crear un nuevo pedido
 * Utilizado en POST requests
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoCreateDTO {
    
    @NotBlank(message = "El email del cliente es obligatorio")
    @Email(message = "El email debe ser válido")
    private String emailCliente;
    
    @NotNull(message = "El monto total es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a 0")
    @Digits(integer = 10, fraction = 2, message = "El monto debe tener máximo 10 dígitos enteros y 2 decimales")
    private Float montoTotal;
    
    @Size(max = 300, message = "Las notas no pueden exceder 300 caracteres")
    private String notas;
}
