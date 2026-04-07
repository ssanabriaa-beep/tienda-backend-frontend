// URL base del backend
const API_URL = 'http://localhost:8080/api';

// Variables globales
let usuarioActual = null;

// ============================================
// INICIALIZACIÓN
// ============================================
document.addEventListener('DOMContentLoaded', () => {
    // Verificar usuario logueado
    const usuarioGuardado = localStorage.getItem('usuario');
    if (usuarioGuardado) {
        try {
            usuarioActual = JSON.parse(usuarioGuardado);
        } catch(e) {
            console.error('Error parsing usuario:', e);
            usuarioActual = null;
        }
    }
    actualizarNavbar();
    
    // Cargar productos
    cargarProductos();
});

// ============================================
// CARGAR PRODUCTOS
// ============================================
async function cargarProductos() {
    const contenedor = document.getElementById("productos");
    const loading = document.getElementById("loading");
    const errorDiv = document.getElementById("errorMessage");
    
    if (!contenedor) return;
    
    try {
        const response = await fetch(`${API_URL}/productos`);
        
        if (!response.ok) {
            throw new Error(`Error HTTP: ${response.status}`);
        }
        
        const productos = await response.json();
        
        loading.style.display = 'none';
        
        if (!productos || productos.length === 0) {
            contenedor.innerHTML = '<p style="text-align:center; padding:40px;">📦 No hay productos disponibles</p>';
            contenedor.style.display = 'block';
            return;
        }

        contenedor.style.display = 'grid';
        contenedor.innerHTML = "";

        for (let i = 0; i < productos.length; i++) {
            const p = productos[i];
            const precioVenta = p.precioVenta || 0;
            const imagen = p.imagen || 'https://via.placeholder.com/200x150?text=Producto';
            const nombre = p.nombreProducto || p.nombre || 'Producto';
            const codigo = p.codigoProducto || p.id || i;
            
            contenedor.innerHTML += `
                <div class="card">
                    <img src="${imagen}" alt="${nombre}" style="width:100%; height:150px; object-fit:cover; border-radius:8px 8px 0 0;">
                    <h3>${nombre}</h3>
                    <p>Código: ${codigo}</p>
                    <p class="precio">$${precioVenta.toLocaleString()}</p>
                    <button onclick="agregarAlCarrito(${codigo})">🛒 Agregar al carrito</button>
                </div>
            `;
        }
        
    } catch (error) {
        console.error('Error:', error);
        loading.style.display = 'none';
        errorDiv.style.display = 'block';
        errorDiv.innerHTML = `
            ❌ <strong>Error al cargar productos</strong><br>
            ${error.message}<br>
            <small>Asegúrate que el backend esté corriendo en http://localhost:8080</small>
        `;
        contenedor.style.display = 'block';
        contenedor.innerHTML = '<p style="text-align:center; padding:40px; color:#dc2626;">❌ No se pudieron cargar los productos</p>';
    }
}

// ============================================
// AGREGAR AL CARRITO
// ============================================
async function agregarAlCarrito(productoId) {
    if (!usuarioActual) {
        alert('⚠️ Debes iniciar sesión para agregar productos al carrito');
        window.location.href = 'login.html';
        return;
    }

    try {
        const response = await fetch(`${API_URL}/carrito/agregar?usuarioId=${usuarioActual.id}&productoId=${productoId}`, {
            method: 'POST'
        });
        
        if (response.ok) {
            alert('✅ Producto agregado al carrito');
        } else {
            // Fallback a localStorage
            let carrito = JSON.parse(localStorage.getItem('carrito')) || [];
            carrito.push({
                productoId: productoId,
                usuarioId: usuarioActual.id,
                fecha: new Date().toISOString()
            });
            localStorage.setItem('carrito', JSON.stringify(carrito));
            alert('✅ Producto agregado al carrito (local)');
        }
    } catch (error) {
        // Fallback a localStorage
        let carrito = JSON.parse(localStorage.getItem('carrito')) || [];
        carrito.push({
            productoId: productoId,
            usuarioId: usuarioActual.id,
            fecha: new Date().toISOString()
        });
        localStorage.setItem('carrito', JSON.stringify(carrito));
        alert('✅ Producto agregado al carrito');
    }
}

// ============================================
// ACTUALIZAR NAVBAR
// ============================================
function actualizarNavbar() {
    const userWelcome = document.getElementById('userWelcome');
    const loginLink = document.getElementById('loginLink');
    const registerLink = document.getElementById('registerLink');
    const logoutLink = document.getElementById('logoutLink');
    
    if (usuarioActual && usuarioActual.id) {
        if (userWelcome) userWelcome.textContent = `Hola, ${usuarioActual.nombreCompleto || usuarioActual.usuario || 'Usuario'}`;
        if (loginLink) loginLink.style.display = 'none';
        if (registerLink) registerLink.style.display = 'none';
        if (logoutLink) logoutLink.style.display = 'inline';
    } else {
        if (userWelcome) userWelcome.textContent = '';
        if (loginLink) loginLink.style.display = 'inline';
        if (registerLink) registerLink.style.display = 'inline';
        if (logoutLink) logoutLink.style.display = 'none';
    }
}

// ============================================
// CERRAR SESIÓN
// ============================================
function logout() {
    localStorage.removeItem('usuario');
    localStorage.removeItem('carrito');
    usuarioActual = null;
    window.location.href = 'login.html';
}

// ============================================
// VERIFICAR BACKEND
// ============================================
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

// ============================================
// EXPORTAR FUNCIONES GLOBALES
// ============================================
window.agregarAlCarrito = agregarAlCarrito;
window.verificarBackend = verificarBackend;
window.cargarProductos = cargarProductos;
window.logout = logout;