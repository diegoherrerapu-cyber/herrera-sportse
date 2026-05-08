package com.herrera.sports.repository;

import com.herrera.sports.model.Usuario;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {
    private final Map<Long, Usuario> usuarios = new HashMap<>();
    private Long idCounter = 1L;

    @Override
    public Usuario guardar(Usuario usuario) {
        usuario.setId(idCounter);
        usuarios.put(idCounter, usuario);
        idCounter++;
        return usuario;
    }

    @Override
    public Optional<Usuario> obtenerPorId(Long id) {
        return Optional.ofNullable(usuarios.get(id));
    }

    @Override
    public List<Usuario> obtenerTodos() {
        return new ArrayList<>(usuarios.values());
    }

    @Override
    public Usuario actualizar(Usuario usuario) {
        usuarios.put(usuario.getId(), usuario);
        return usuario;
    }

    @Override
    public boolean eliminar(Long id) {
        return usuarios.remove(id) != null;
    }

    @Override
    public Optional<Usuario> obtenerPorCorreo(String correo) {
        return usuarios.values().stream()
                .filter(u -> u.getCorreo().equals(correo))
                .findFirst();
    }
}
