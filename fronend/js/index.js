const API_BASE = 'http://localhost:8080/api';

async function manejarLogin(event) {
    event.preventDefault();
    
    const email = document.getElementById('email-login').value;
    const password = document.getElementById('password-login').value;
    const mensajeDiv = document.getElementById('mensaje-login');
    
    try {
        // Obtener lista de usuarios para validar
        const response = await fetch(API_BASE + '/usuarios');
        if (!response.ok) throw new Error('No se pudo conectar');
        
        const usuarios = await response.json();
        
        // Buscar usuario por correo
        const usuarioEncontrado = usuarios.find(u => u.correo === email && u.contrasena === password);
        
        if (usuarioEncontrado) {
            mensajeDiv.style.display = 'block';
            mensajeDiv.style.color = 'green';
            mensajeDiv.textContent = '¡Bienvenido ' + usuarioEncontrado.nombre + '! Redirigiendo...';
            
            localStorage.setItem('usuarioLogeado', JSON.stringify(usuarioEncontrado));
            
            setTimeout(() => {
                window.location.href = 'Tabla_de_producto.html';
            }, 2000);
        } else {
            mensajeDiv.style.display = 'block';
            mensajeDiv.style.color = 'red';
            mensajeDiv.textContent = 'Email o contraseña incorrectos';
        }
    } catch (error) {
        mensajeDiv.style.display = 'block';
        mensajeDiv.style.color = 'red';
        mensajeDiv.textContent = 'Error: No se pudo conectar al servidor en localhost:8080';
    }
}
