package com.example.electronica_api.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para actualizar un producto existente
 * Utilizado en PUT requests
 * Todos los campos son opcionales (permite actualizaciones parciales)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoUpdateDTO {
    
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;
    
    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String descripcion;
    
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @Digits(integer = 10, fraction = 2, message = "El precio debe tener máximo 10 dígitos enteros y 2 decimales")
    private Double precio;
    
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;
    
    @Size(min = 2, max = 100, message = "La categoría debe tener entre 2 y 100 caracteres")
    private String categoria;
    
    @DecimalMin(value = "0.0", message = "El rating no puede ser negativo")
    @DecimalMax(value = "5.0", message = "El rating no puede ser mayor a 5")
    private Double rating;
    
    private Boolean activo;
}
