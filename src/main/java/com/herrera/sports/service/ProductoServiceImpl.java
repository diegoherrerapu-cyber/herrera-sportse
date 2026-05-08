package com.herrera.sports.service;

import com.herrera.sports.dto.ProductoRequest;
import com.herrera.sports.dto.ProductoResponse;
import com.herrera.sports.exception.InvalidInputException;
import com.herrera.sports.exception.ResourceNotFoundException;
import com.herrera.sports.model.Producto;
import com.herrera.sports.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoServiceImpl implements ProductoService {
    
    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public ProductoResponse crearProducto(ProductoRequest request) {
        validarProductoRequest(request);
        
        Producto producto = new Producto();
        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        
        Producto productoGuardado = productoRepository.guardar(producto);
        
        return convertirAResponse(productoGuardado);
    }

    @Override
    public ProductoResponse obtenerProducto(Long id) {
        Producto producto = productoRepository.obtenerPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con ID " + id + " no encontrado"));
        
        return convertirAResponse(producto);
    }

    @Override
    public List<ProductoResponse> obtenerTodos() {
        return productoRepository.obtenerTodos()
                .stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductoResponse actualizarProducto(Long id, ProductoRequest request) {
        validarProductoRequest(request);
        
        Producto producto = productoRepository.obtenerPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con ID " + id + " no encontrado"));
        
        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        
        Producto productoActualizado = productoRepository.actualizar(producto);
        
        return convertirAResponse(productoActualizado);
    }

    @Override
    public void eliminarProducto(Long id) {
        boolean eliminado = productoRepository.eliminar(id);
        if (!eliminado) {
            throw new ResourceNotFoundException("Producto con ID " + id + " no encontrado");
        }
    }

    private void validarProductoRequest(ProductoRequest request) {
        if (request.getNombre() == null || request.getNombre().trim().isEmpty()) {
            throw new InvalidInputException("El nombre del producto no puede estar vacío");
        }
        
        if (request.getPrecio() <= 0) {
            throw new InvalidInputException("El precio debe ser mayor a 0");
        }
        
        if (request.getStock() < 0) {
            throw new InvalidInputException("El stock no puede ser negativo");
        }
    }

    private ProductoResponse convertirAResponse(Producto producto) {
        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock()
        );
    }
}
