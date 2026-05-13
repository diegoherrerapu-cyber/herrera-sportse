const API_BASE = 'http://localhost:8080/api';

async function manejarRegistroUsuario(event) {
    event.preventDefault();
    
    const nombre = document.getElementById('nombre-registro').value;
    const correo = document.getElementById('email-registro').value;
    const edad = document.getElementById('edad-registro').value;
    const password = document.getElementById('password-registro').value;
    const mensajeDiv = document.getElementById('mensaje-registro');
    
    try {
        const response = await fetch(API_BASE + '/usuarios', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                nombre: nombre,
                correo: correo,
                edad: parseInt(edad),
                rol: 'USUARIO',
                estado: 'ACTIVO',
                contrasena: password
            })
        });
        
        if (!response.ok) throw new Error('Error al registrar');
        
        mensajeDiv.style.display = 'block';
        mensajeDiv.style.color = 'green';
        mensajeDiv.textContent = '¡Usuario registrado exitosamente! Redirigiendo...';
        
        setTimeout(() => {
            window.location.href = 'index.html';
        }, 2000);
    } catch (error) {
        mensajeDiv.style.display = 'block';
        mensajeDiv.style.color = 'red';
        mensajeDiv.textContent = 'Error: ' + error.message;
    }
}
