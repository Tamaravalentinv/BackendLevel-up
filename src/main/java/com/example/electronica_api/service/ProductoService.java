package com.example.electronica_api.service;

import com.example.electronica_api.dto.ProductoDTO;
import com.example.electronica_api.entity.Producto;
import com.example.electronica_api.exception.BadRequestException;
import com.example.electronica_api.exception.ResourceNotFoundException;
import com.example.electronica_api.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductoService {
    
    private final ProductoRepository productoRepository;
    
    // GET - Obtener todos los productos
    public List<ProductoDTO> obtenerTodos() {
        return productoRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    // GET - Obtener solo productos activos
    public List<ProductoDTO> obtenerActivos() {
        return productoRepository.findByActivoTrue()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    // GET - Obtener por ID
    public ProductoDTO obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));
        return convertirADTO(producto);
    }
    
    // GET - Obtener por SKU
    public ProductoDTO obtenerPorSku(String sku) {
        Producto producto = productoRepository.findBySku(sku)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con SKU: " + sku));
        return convertirADTO(producto);
    }
    
    // GET - Obtener por categoría
    public List<ProductoDTO> obtenerPorCategoria(String categoria) {
        List<Producto> productos = productoRepository.findByCategoria(categoria);
        if (productos.isEmpty()) {
            throw new ResourceNotFoundException("No hay productos en la categoría: " + categoria);
        }
        return productos.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    // GET - Búsqueda por nombre
    public List<ProductoDTO> buscarPorNombre(String nombre) {
        List<Producto> productos = productoRepository.findByNombreContainingIgnoreCase(nombre);
        if (productos.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron productos con nombre: " + nombre);
        }
        return productos.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    // POST - Crear producto
    public ProductoDTO crear(ProductoDTO dto) {
        // Validar que el SKU no exista
        if (productoRepository.findBySku(dto.getSku()).isPresent()) {
            throw new BadRequestException("Ya existe un producto con el SKU: " + dto.getSku());
        }
        
        // Validar que el stock sea válido
        if (dto.getStock() < 0) {
            throw new BadRequestException("El stock no puede ser negativo");
        }
        
        Producto producto = Producto.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .categoria(dto.getCategoria())
                .sku(dto.getSku())
                .activo(dto.getActivo() != null ? dto.getActivo() : true)
                .rating(0.0)
                .build();
        
        Producto saved = productoRepository.save(producto);
        return convertirADTO(saved);
    }
    
    // PUT - Actualizar producto completo
    public ProductoDTO actualizar(Long id, ProductoDTO dto) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));
        
        // Validar SKU si cambió
        if (!producto.getSku().equals(dto.getSku()) && 
            productoRepository.findBySku(dto.getSku()).isPresent()) {
            throw new BadRequestException("Ya existe un producto con el SKU: " + dto.getSku());
        }
        
        // Validar stock
        if (dto.getStock() < 0) {
            throw new BadRequestException("El stock no puede ser negativo");
        }
        
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setCategoria(dto.getCategoria());
        producto.setSku(dto.getSku());
        if (dto.getActivo() != null) {
            producto.setActivo(dto.getActivo());
        }
        
        Producto updated = productoRepository.save(producto);
        return convertirADTO(updated);
    }
    
    // PATCH - Actualización parcial
    public ProductoDTO actualizarParcial(Long id, ProductoDTO dto) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));
        
        if (dto.getNombre() != null) {
            producto.setNombre(dto.getNombre());
        }
        if (dto.getDescripcion() != null) {
            producto.setDescripcion(dto.getDescripcion());
        }
        if (dto.getPrecio() != null) {
            producto.setPrecio(dto.getPrecio());
        }
        if (dto.getStock() != null) {
            if (dto.getStock() < 0) {
                throw new BadRequestException("El stock no puede ser negativo");
            }
            producto.setStock(dto.getStock());
        }
        if (dto.getCategoria() != null) {
            producto.setCategoria(dto.getCategoria());
        }
        if (dto.getSku() != null && !producto.getSku().equals(dto.getSku())) {
            if (productoRepository.findBySku(dto.getSku()).isPresent()) {
                throw new BadRequestException("Ya existe un producto con el SKU: " + dto.getSku());
            }
            producto.setSku(dto.getSku());
        }
        if (dto.getActivo() != null) {
            producto.setActivo(dto.getActivo());
        }
        if (dto.getRating() != null) {
            producto.setRating(dto.getRating());
        }
        
        Producto updated = productoRepository.save(producto);
        return convertirADTO(updated);
    }
    
    // DELETE - Eliminar producto
    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));
        productoRepository.delete(producto);
    }
    
    // DELETE - Soft delete (desactivar)
    public ProductoDTO desactivar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));
        producto.setActivo(false);
        Producto updated = productoRepository.save(producto);
        return convertirADTO(updated);
    }
    
    // Método auxiliar para convertir a DTO
    private ProductoDTO convertirADTO(Producto producto) {
        return ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .precio(producto.getPrecio())
                .stock(producto.getStock())
                .categoria(producto.getCategoria())
                .sku(producto.getSku())
                .activo(producto.getActivo())
                .rating(producto.getRating())
                .build();
    }
}
