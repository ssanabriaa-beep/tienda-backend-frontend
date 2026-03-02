// URL base del backend
const API_URL = 'http://localhost:8080/api';

// Funciones globales
async function verificarBackend() {
    try {
        const response = await fetch(`${API_URL}/productos`);
        console.log('Backend conectado:', response.ok);
        return response.ok;
    } catch (error) {
        console.error('Error conectando al backend:', error);
        return false;
    }
}

// Función para obtener productos
async function obtenerProductos() {
    try {
        const response = await fetch(`${API_URL}/productos`);
        if (!response.ok) throw new Error('Error al obtener productos');
        return await response.json();
    } catch (error) {
        console.error('Error:', error);
        return [];
    }
}

// Función para agregar al carrito (versión mejorada)
async function agregarAlCarrito(productoId, cantidad = 1) {
    const usuario = JSON.parse(localStorage.getItem('usuario'));
    
    if (!usuario) {
        alert('Debes iniciar sesión');
        window.location.href = 'login.html';
        return false;
    }

    try {
        // Aquí iría la llamada al endpoint de carrito
        // Por ahora usamos localStorage
        let carrito = JSON.parse(localStorage.getItem('carrito')) || [];
        
        const itemExistente = carrito.find(item => item.productoId === productoId);
        
        if (itemExistente) {
            itemExistente.cantidad += cantidad;
        } else {
            carrito.push({
                productoId: productoId,
                cantidad: cantidad,
                usuarioId: usuario.id
            });
        }
        
        localStorage.setItem('carrito', JSON.stringify(carrito));
        return true;
    } catch (error) {
        console.error('Error:', error);
        return false;
    }
}

// Exportar funciones si es necesario
window.agregarAlCarrito = agregarAlCarrito;
window.verificarBackend = verificarBackend;