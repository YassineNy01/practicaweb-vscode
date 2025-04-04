// scripts.js

// Breadcrumb "Catálogo" en PaginaAdd.html
document.getElementById('ir-catalogo')?.addEventListener('click', function(event) {
    event.preventDefault(); // Evita el comportamiento predeterminado del enlace
    window.location.href = '/PaginaDistribuidos'; // Redirige a la página de catálogo
});

// Breadcrumb "Carrito" en PaginaComprar.html
document.getElementById('ir-carrito')?.addEventListener('click', function(event) {
    event.preventDefault();
    window.location.href = '/PaginaCarrito'; // Redirige a la página del carrito
});

// Breadcrumb "Producto"
document.getElementById('ir-producto')?.addEventListener('click', function(event) {
    event.preventDefault();
    window.location.href = '/PaginaProducto'; // Redirige a la página del producto
});

// Botón "Cancelar" en PaginaAdd.html
document.getElementById('cancelar')?.addEventListener('click', function(event) {
    event.preventDefault(); // Evita el comportamiento predeterminado del enlace
    window.location.href = '/PaginaDistribuidos'; // Redirige a la página de catálogo
});

// Botón "Cancelar"
document.getElementById('cancelar-edicion')?.addEventListener('click', function(event) {
    event.preventDefault();
    window.location.href = '/PaginaProducto'; // Redirige a la página del producto
});


// Botón "Añadir artículo" en PaginaAdd.html
document.getElementById('añadir-articulo')?.addEventListener('click', function(event) {
    // Obtén los valores de los campos
    const nombre = document.getElementById('nombre')?.value.trim();
    const precio = document.getElementById('precio')?.value.trim();
    const tipo = document.getElementById('tipo')?.value.trim();
    const imagen = document.getElementById('imagen')?.value.trim();
    const descripcion = document.getElementById('descripcion')?.value.trim();

    if (!nombre || !precio || !tipo || !imagen || !descripcion) {
        alert('Por favor, rellena todos los campos antes de añadir el artículo.');
        return;
    }

    alert('Artículo añadido correctamente.');
    window.location.href = '/PaginaDistribuidos';
});

// Botón "Realizar compra" en PaginaCarrito.html
document.getElementById('checkout-button')?.addEventListener('click', function() {
    window.location.href = '/PaginaComprar'; // Redirige a la página de compra
});

// Botón "Vaciar carrito" en PaginaCarrito.html
document.getElementById('clear-cart-button')?.addEventListener('click', function() {
    alert('Carrito vaciado'); // Muestra un mensaje de confirmación
    document.getElementById('cart-items').innerHTML = '<p class="text-muted">No hay productos en el carrito.</p>'; // Limpia el contenido del carrito
});

// Botón "Guardar cambios"
document.querySelector('.btn-success')?.addEventListener('click', function(event) {
    const nombre = document.getElementById('nombre')?.value.trim();
    const precio = document.getElementById('precio')?.value.trim();
    const tipo = document.getElementById('tipo')?.value.trim();
    const imagen = document.getElementById('imagen')?.value.trim();
    const descripcion = document.getElementById('descripcion')?.value.trim();

    if (!nombre || !precio || !tipo || !imagen || !descripcion) {
        alert('Por favor, rellena todos los campos antes de guardar los cambios.');
        event.preventDefault();
        return;
    }

    alert('Cambios guardados correctamente.');
});

// Botón "Eliminar producto"
document.querySelector('.btn-danger')?.addEventListener('click', function(event) {
    const confirmacion = confirm('¿Estás seguro de que deseas eliminar este producto?');
    if (!confirmacion) {
        event.preventDefault();
        return;
    }
    alert('Producto eliminado correctamente.');
});

// Botón "Cancelar" en PaginaComprar.html
document.getElementById('cancelar-compra')?.addEventListener('click', function(event) {
    event.preventDefault();
    window.location.href = '/PaginaCarrito'; // Redirige a la página del carrito
});

// Botón "Comprar" en PaginaComprar.html
document.getElementById('realizar-compra')?.addEventListener('click', function(event) {
    const numeroTarjeta = document.getElementById('numerotarjeta')?.value.trim();
    const fechaCaduca = document.getElementById('fechacaduca')?.value.trim();
    const numeroSeguridad = document.getElementById('seguridad')?.value.trim();
    const direccion = document.getElementById('direccion')?.value.trim();
    const codigoPostal = document.getElementById('postal')?.value.trim();
    const telefono = document.getElementById('telefono')?.value.trim();
    const terminos = document.getElementById('Terms')?.checked;

    if (!numeroTarjeta || !fechaCaduca || !numeroSeguridad || !direccion || !codigoPostal || !telefono || !terminos) {
        alert('Por favor, rellena todos los campos y acepta los términos y condiciones antes de realizar la compra.');
        return; // Detiene la ejecución si algún campo está vacío
    }

    alert('Compra realizada correctamente.');
    window.location.href = '/PaginaDistribuidos'; // Redirige al catálogo después de la compra
});
// Botón "Carrito"
document.getElementById('ir-carrito')?.addEventListener('click', function(event) {
    event.preventDefault(); // Evita el comportamiento predeterminado del enlace
    window.location.href = '/PaginaCarrito'; // Redirige a la página del carrito
});

// Botón "Nuevo producto"
document.getElementById('nuevo-producto')?.addEventListener('click', function(event) {
    event.preventDefault(); // Evita el comportamiento predeterminado del enlace
    window.location.href = '/PaginaAdd'; // Redirige a la página para añadir un nuevo producto
});

// Botón "Modificar producto"
document.getElementById('modificar-producto')?.addEventListener('click', function(event) {
    event.preventDefault();
    window.location.href = '/PaginaEdit'; // Redirige a la página de edición
});

// Botón "Ir al catálogo desde el carrito"
document.getElementById('ir-catalogo-desde-carro')?.addEventListener('click', function(event) {
    event.preventDefault();
    window.location.href = '/PaginaDistribuidos'; // Redirige a la página de catálogo
});