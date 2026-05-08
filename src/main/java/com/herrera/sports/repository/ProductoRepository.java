package com.herrera.sports.repository;

import com.herrera.sports.model.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoRepository {
    Producto guardar(Producto producto);
    Optional<Producto> obtenerPorId(Long id);
    List<Producto> obtenerTodos();
    Producto actualizar(Producto producto);
    boolean eliminar(Long id);
}
