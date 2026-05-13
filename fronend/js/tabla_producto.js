const API_BASE = 'http://localhost:8080/api';

async function cargarProductos() {
    const cargandoDiv = document.getElementById('cargando');
    const tabla = document.getElementById('tabla-productos');
    const mensajeError = document.getElementById('mensaje-error');
    
    try {
        const response = await fetch(API_BASE + '/productos');
        if (!response.ok) throw new Error('Error al cargar productos');
        
        const productos = await response.json();
        cargandoDiv.style.display = 'none';
        tabla.style.display = 'table';
        
        // Limpiar filas existentes (excepto header)
        const filas = tabla.querySelectorAll('tr:not(:first-child)');
        filas.forEach(fila => fila.remove());
        
        // Agregar productos
        productos.forEach((producto) => {
            const fila = tabla.insertRow();
            fila.innerHTML = `
                <td>${producto.id || '-'}</td>
                <td>${producto.nombre}</td>
                <td>${producto.categoria}</td>
                <td>$${parseFloat(producto.precio).toFixed(2)}</td>
                <td><input type="number" value="${producto.stock}" min="0" onchange="actualizarStock(${producto.id}, this.value)"></td>
                <td><button onclick="eliminarProducto(${producto.id})">Eliminar</button></td>
                <td><button onclick="editarProducto(${producto.id})">Editar</button></td>
            `;
        });
    } catch (error) {
        cargandoDiv.style.display = 'none';
        mensajeError.style.display = 'block';
        mensajeError.textContent = 'Error al cargar productos: ' + error.message;
    }
}

async function eliminarProducto(id) {
    if (confirm('¿Estás seguro de que deseas eliminar este producto?')) {
        try {
            const response = await fetch(API_BASE + '/productos/' + id, {
                method: 'DELETE'
            });
            if (!response.ok) throw new Error('Error al eliminar');
            alert('Producto eliminado exitosamente');
            cargarProductos();
        } catch (error) {
            alert('Error al eliminar producto: ' + error.message);
        }
    }
}

async function actualizarStock(id, nuevoStock) {
    try {
        // Primero obtener el producto actual
        const response = await fetch(API_BASE + '/productos/' + id);
        const producto = await response.json();
        
        // Actualizar solo el stock
        const updateResponse = await fetch(API_BASE + '/productos/' + id, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                nombre: producto.nombre,
                categoria: producto.categoria,
                precio: producto.precio,
                stock: parseInt(nuevoStock)
            })
        });
        if (!updateResponse.ok) throw new Error('Error al actualizar');
    } catch (error) {
        alert('Error al actualizar stock: ' + error.message);
        cargarProductos();
    }
}

function editarProducto(id) {
    alert('Funcionalidad de edición próximamente disponible para ID: ' + id);
}

function redirigirARegistroProducto() {
    window.location.href = 'registro de producto.html';
}
