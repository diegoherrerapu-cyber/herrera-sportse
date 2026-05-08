package com.herrera.sports.service;

import com.herrera.sports.dto.UsuarioRequest;
import com.herrera.sports.dto.UsuarioResponse;
import java.util.List;

public interface UsuarioService {
    UsuarioResponse crearUsuario(UsuarioRequest request);
    UsuarioResponse obtenerUsuario(Long id);
    List<UsuarioResponse> obtenerTodos();
    UsuarioResponse actualizarUsuario(Long id, UsuarioRequest request);
    void eliminarUsuario(Long id);
}
