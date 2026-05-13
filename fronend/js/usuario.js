const API_BASE = 'http://localhost:8080/api';

async function cargarUsuarios() {
    const cargandoDiv = document.getElementById('cargando');
    const tabla = document.getElementById('tabla-usuarios');
    const mensajeError = document.getElementById('mensaje-error');
    
    try {
        const response = await fetch(API_BASE + '/usuarios');
        if (!response.ok) throw new Error('Error al cargar usuarios');
        
        const usuarios = await response.json();
        cargandoDiv.style.display = 'none';
        tabla.style.display = 'table';
        
        // Limpiar filas existentes (excepto header)
        const filas = tabla.querySelectorAll('tr:not(:first-child)');
        filas.forEach(fila => fila.remove());
        
        // Agregar usuarios
        usuarios.forEach((usuario) => {
            const fila = tabla.insertRow();
            fila.innerHTML = `
                <td>${usuario.id || '-'}</td>
                <td>${usuario.nombre}</td>
                <td>${usuario.correo}</td>
                <td>${usuario.edad}</td>
                <td>${usuario.rol}</td>
                <td>${usuario.estado}</td>
                <td><button onclick="eliminarUsuario(${usuario.id})">Eliminar</button></td>
                <td><button onclick="editarUsuario(${usuario.id})">Editar</button></td>
            `;
        });
    } catch (error) {
        cargandoDiv.style.display = 'none';
        mensajeError.style.display = 'block';
        mensajeError.textContent = 'Error al cargar usuarios: ' + error.message;
    }
}

async function eliminarUsuario(id) {
    if (confirm('¿Estás seguro de que deseas eliminar este usuario?')) {
        try {
            const response = await fetch(API_BASE + '/usuarios/' + id, {
                method: 'DELETE'
            });
            if (!response.ok) throw new Error('Error al eliminar');
            alert('Usuario eliminado exitosamente');
            cargarUsuarios();
        } catch (error) {
            alert('Error al eliminar usuario: ' + error.message);
        }
    }
}

function editarUsuario(id) {
    alert('Funcionalidad de edición próximamente disponible para ID: ' + id);
}

function redirigirARegistro() {
    window.location.href = 'registro.html';
}
