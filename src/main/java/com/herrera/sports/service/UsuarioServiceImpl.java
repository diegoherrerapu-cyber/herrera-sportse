package com.herrera.sports.service;

import com.herrera.sports.dto.UsuarioRequest;
import com.herrera.sports.dto.UsuarioResponse;
import com.herrera.sports.exception.InvalidInputException;
import com.herrera.sports.exception.ResourceNotFoundException;
import com.herrera.sports.model.Usuario;
import com.herrera.sports.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UsuarioResponse crearUsuario(UsuarioRequest request) {
        validarUsuarioRequest(request);
        
        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setCorreo(request.getCorreo());
        usuario.setEdad(request.getEdad());
        
        Usuario usuarioGuardado = usuarioRepository.guardar(usuario);
        
        return convertirAResponse(usuarioGuardado);
    }

    @Override
    public UsuarioResponse obtenerUsuario(Long id) {
        Usuario usuario = usuarioRepository.obtenerPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario con ID " + id + " no encontrado"));
        
        return convertirAResponse(usuario);
    }

    @Override
    public List<UsuarioResponse> obtenerTodos() {
        return usuarioRepository.obtenerTodos()
                .stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioResponse actualizarUsuario(Long id, UsuarioRequest request) {
        validarUsuarioRequest(request);
        
        Usuario usuario = usuarioRepository.obtenerPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario con ID " + id + " no encontrado"));
        
        usuario.setNombre(request.getNombre());
        usuario.setCorreo(request.getCorreo());
        usuario.setEdad(request.getEdad());
        
        Usuario usuarioActualizado = usuarioRepository.actualizar(usuario);
        
        return convertirAResponse(usuarioActualizado);
    }

    @Override
    public void eliminarUsuario(Long id) {
        boolean eliminado = usuarioRepository.eliminar(id);
        if (!eliminado) {
            throw new ResourceNotFoundException("Usuario con ID " + id + " no encontrado");
        }
    }

    private void validarUsuarioRequest(UsuarioRequest request) {
        if (request.getNombre() == null || request.getNombre().trim().isEmpty()) {
            throw new InvalidInputException("El nombre del usuario no puede estar vacío");
        }
        
        if (request.getCorreo() == null || request.getCorreo().trim().isEmpty()) {
            throw new InvalidInputException("El correo del usuario no puede estar vacío");
        }
        
        if (!request.getCorreo().contains("@")) {
            throw new InvalidInputException("El correo debe contener el símbolo @");
        }
        
        if (request.getEdad() <= 0) {
            throw new InvalidInputException("La edad debe ser mayor a 0");
        }
    }

    private UsuarioResponse convertirAResponse(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getEdad()
        );
    }
}
