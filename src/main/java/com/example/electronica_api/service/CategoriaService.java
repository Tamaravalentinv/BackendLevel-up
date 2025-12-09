package com.example.electronica_api.service;

import com.example.electronica_api.dto.CategoriaDTO;
import com.example.electronica_api.entity.Categoria;
import com.example.electronica_api.exception.BadRequestException;
import com.example.electronica_api.exception.ResourceNotFoundException;
import com.example.electronica_api.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoriaService {
    
    private final CategoriaRepository categoriaRepository;
    
    // GET - Obtener todas las categorías
    public List<CategoriaDTO> obtenerTodas() {
        return categoriaRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    // GET - Obtener solo categorías activas
    public List<CategoriaDTO> obtenerActivas() {
        return categoriaRepository.findByActivoTrue()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    // GET - Obtener por ID
    public CategoriaDTO obtenerPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con ID: " + id));
        return convertirADTO(categoria);
    }
    
    // GET - Obtener por nombre
    public CategoriaDTO obtenerPorNombre(String nombre) {
        Categoria categoria = categoriaRepository.findByNombre(nombre)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada: " + nombre));
        return convertirADTO(categoria);
    }
    
    // POST - Crear categoría
    public CategoriaDTO crear(CategoriaDTO dto) {
        // Validar que el nombre no exista
        if (categoriaRepository.findByNombre(dto.getNombre()).isPresent()) {
            throw new BadRequestException("Ya existe una categoría con el nombre: " + dto.getNombre());
        }
        
        Categoria categoria = Categoria.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .activo(dto.getActivo() != null ? dto.getActivo() : true)
                .build();
        
        Categoria saved = categoriaRepository.save(categoria);
        return convertirADTO(saved);
    }
    
    // PUT - Actualizar categoría
    public CategoriaDTO actualizar(Long id, CategoriaDTO dto) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con ID: " + id));
        
        // Validar nombre si cambió
        if (!categoria.getNombre().equals(dto.getNombre()) && 
            categoriaRepository.findByNombre(dto.getNombre()).isPresent()) {
            throw new BadRequestException("Ya existe una categoría con el nombre: " + dto.getNombre());
        }
        
        categoria.setNombre(dto.getNombre());
        categoria.setDescripcion(dto.getDescripcion());
        if (dto.getActivo() != null) {
            categoria.setActivo(dto.getActivo());
        }
        
        Categoria updated = categoriaRepository.save(categoria);
        return convertirADTO(updated);
    }
    
    // PATCH - Actualización parcial
    public CategoriaDTO actualizarParcial(Long id, CategoriaDTO dto) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con ID: " + id));
        
        if (dto.getNombre() != null && !categoria.getNombre().equals(dto.getNombre())) {
            if (categoriaRepository.findByNombre(dto.getNombre()).isPresent()) {
                throw new BadRequestException("Ya existe una categoría con el nombre: " + dto.getNombre());
            }
            categoria.setNombre(dto.getNombre());
        }
        
        if (dto.getDescripcion() != null) {
            categoria.setDescripcion(dto.getDescripcion());
        }
        
        if (dto.getActivo() != null) {
            categoria.setActivo(dto.getActivo());
        }
        
        Categoria updated = categoriaRepository.save(categoria);
        return convertirADTO(updated);
    }
    
    // DELETE - Eliminar categoría
    public void eliminar(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con ID: " + id));
        categoriaRepository.delete(categoria);
    }
    
    // DELETE - Soft delete (desactivar)
    public CategoriaDTO desactivar(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con ID: " + id));
        categoria.setActivo(false);
        Categoria updated = categoriaRepository.save(categoria);
        return convertirADTO(updated);
    }
    
    // Método auxiliar para convertir a DTO
    private CategoriaDTO convertirADTO(Categoria categoria) {
        return CategoriaDTO.builder()
                .id(categoria.getId())
                .nombre(categoria.getNombre())
                .descripcion(categoria.getDescripcion())
                .activo(categoria.getActivo())
                .build();
    }
}
