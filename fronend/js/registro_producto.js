const API_BASE = 'http://localhost:8080/api';

async function manejarRegistroProducto(event) {
    event.preventDefault();
    
    const nombre = document.getElementById('nombre-producto').value;
    const categoria = document.getElementById('categoria-producto').value;
    const precio = document.getElementById('precio-producto').value;
    const stock = document.getElementById('stock-producto').value;
    const mensajeDiv = document.getElementById('mensaje-producto');
    
    try {
        const response = await fetch(API_BASE + '/productos', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                nombre: nombre,
                categoria: categoria,
                precio: parseFloat(precio),
                stock: parseInt(stock)
            })
        });
        
        if (!response.ok) throw new Error('Error al crear producto');
        
        mensajeDiv.style.display = 'block';
        mensajeDiv.style.color = 'green';
        mensajeDiv.textContent = '¡Producto registrado exitosamente!';
        
        setTimeout(() => {
            document.getElementById('form-producto').reset();
            window.location.href = 'Tabla_de_producto.html';
        }, 2000);
    } catch (error) {
        mensajeDiv.style.display = 'block';
        mensajeDiv.style.color = 'red';
        mensajeDiv.textContent = 'Error: ' + error.message;
    }
}
