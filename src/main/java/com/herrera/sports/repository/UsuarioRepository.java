package com.herrera.sports.repository;

import com.herrera.sports.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    Usuario guardar(Usuario usuario);
    Optional<Usuario> obtenerPorId(Long id);
    List<Usuario> obtenerTodos();
    Usuario actualizar(Usuario usuario);
    boolean eliminar(Long id);
    Optional<Usuario> obtenerPorCorreo(String correo);
}
