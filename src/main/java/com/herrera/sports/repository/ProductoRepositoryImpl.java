package com.herrera.sports.repository;

import com.herrera.sports.model.Producto;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class ProductoRepositoryImpl implements ProductoRepository {
    private final Map<Long, Producto> productos = new HashMap<>();
    private Long idCounter = 1L;

    @Override
    public Producto guardar(Producto producto) {
        producto.setId(idCounter);
        productos.put(idCounter, producto);
        idCounter++;
        return producto;
    }

    @Override
    public Optional<Producto> obtenerPorId(Long id) {
        return Optional.ofNullable(productos.get(id));
    }

    @Override
    public List<Producto> obtenerTodos() {
        return new ArrayList<>(productos.values());
    }

    @Override
    public Producto actualizar(Producto producto) {
        productos.put(producto.getId(), producto);
        return producto;
    }

    @Override
    public boolean eliminar(Long id) {
        return productos.remove(id) != null;
    }
}
