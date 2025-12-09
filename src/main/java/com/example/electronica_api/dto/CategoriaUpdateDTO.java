package com.example.electronica_api.dto;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para actualizar una categoría existente
 * Utilizado en PUT requests
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoriaUpdateDTO {
    
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    private String nombre;
    
    @Size(max = 300, message = "La descripción no puede exceder 300 caracteres")
    private String descripcion;
    
    private Boolean activo;
}
