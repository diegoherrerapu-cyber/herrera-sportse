package com.herrera.sports.service;

import com.herrera.sports.dto.ProductoRequest;
import com.herrera.sports.dto.ProductoResponse;
import java.util.List;

public interface ProductoService {
    ProductoResponse crearProducto(ProductoRequest request);
    ProductoResponse obtenerProducto(Long id);
    List<ProductoResponse> obtenerTodos();
    ProductoResponse actualizarProducto(Long id, ProductoRequest request);
    void eliminarProducto(Long id);
}
