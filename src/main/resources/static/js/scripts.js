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
    const productId = 1; // Cambia esto para obtener dinámicamente el ID del producto
    window.location.href = `/PaginaProducto?id=${productId}`;
});

// Botón "Cancelar" en PaginaAdd.html
document.getElementById('cancelar')?.addEventListener('click', function(event) {
    event.preventDefault(); // Evita el comportamiento predeterminado del enlace
    window.location.href = '/PaginaDistribuidos'; // Redirige a la página de catálogo
});

// Botón "Cancelar"
document.getElementById('cancelar-edicion')?.addEventListener('click', function(event) {
    event.preventDefault();
    window.location.href = '/PaginaDistribuidos';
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
document.getElementById('guardar-cambios')?.addEventListener('click', function(event) {
    const urlParams = new URLSearchParams(window.location.search);
    const productId = urlParams.get('id');

    const nombre = document.getElementById('nombre').value.trim();
    const precio = document.getElementById('precio').value.trim();
    const tipo = document.getElementById('tipo').value.trim();
    const imagen = document.getElementById('imagen').value.trim();
    const descripcion = document.getElementById('descripcion').value.trim();

    if (!nombre || !precio || !tipo || !imagen || !descripcion) {
        alert('Por favor, rellena todos los campos antes de guardar los cambios.');
        return;
    }

    fetch(`/products/${productId}`, {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify({ name: nombre, price: precio, type: tipo, image: imagen, description: descripcion }),
    })
        .then(response => {
            if (!response.ok) {
                throw new Error('Error al guardar los cambios');
            }
            alert('Cambios guardados correctamente.');
            window.location.href = '/PaginaDistribuidos';
        })
        .catch(error => {
            console.error('Error:', error);
            alert('Ocurrió un error al guardar los cambios.');
        });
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
    const productId = 1; // Cambia esto para obtener dinámicamente el ID del producto
    window.location.href = `/PaginaEdit?id=${productId}`;
});

// Botón "Ir al catálogo desde el carrito"
document.getElementById('ir-catalogo-desde-carro')?.addEventListener('click', function(event) {
    event.preventDefault();
    window.location.href = '/PaginaDistribuidos'; // Redirige a la página de catálogo
});

// Redirigir al hacer clic en el nombre de la tienda
document.getElementById('nombre-tienda')?.addEventListener('click', function(event) {
    event.preventDefault(); // Evita el comportamiento predeterminado
    window.location.href = '/PaginaPrincipal'; // Redirige a la página principal
});

// Botón "Guardar cambios" en PaginaEdit.html
if (window.location.pathname === '/PaginaEdit') {
    document.getElementById('guardar-cambios')?.addEventListener('click', function(event) {
        const urlParams = new URLSearchParams(window.location.search);
        const productId = urlParams.get('id');

        const nombre = document.getElementById('nombre').value.trim();
        const precio = document.getElementById('precio').value.trim();
        const tipo = document.getElementById('tipo').value.trim();
        const imagen = document.getElementById('imagen').value.trim();
        const descripcion = document.getElementById('descripcion').value.trim();

        if (!nombre || !precio || !tipo || !imagen || !descripcion) {
            alert('Por favor, rellena todos los campos antes de guardar los cambios.');
            event.preventDefault();
            return;
        }

        // Lógica para enviar los datos al backend
        fetch(`/products/${productId}`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                nombre,
                precio,
                tipo,
                imagen,
                descripcion,
            }),
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error('Error en la solicitud');
                }
                return response.json();
            })
            .then(data => {
                alert('Producto actualizado correctamente.');
                window.location.href = '/PaginaDistribuidos'; // Redirige al catálogo después de guardar
            })
            .catch(error => {
                console.error('Error:', error);
                alert('Ocurrió un error al actualizar el producto.');
            });
    });

    // Botón "Cancelar edición" en PaginaEdit.html
    document.getElementById('cancelar-edicion')?.addEventListener('click', function(event) {
        event.preventDefault();
        const confirmacion = confirm('¿Estás seguro de que deseas cancelar los cambios?');
        if (confirmacion) {
            window.location.href = '/PaginaDistribuidos'; // Redirige al catálogo
        }
    });

    // Botón "Eliminar producto" en PaginaEdit.html
    document.getElementById('eliminar-producto')?.addEventListener('click', function(event) {
        event.preventDefault();
        const urlParams = new URLSearchParams(window.location.search);
        const productId = urlParams.get('id');

        const confirmacion = confirm('¿Estás seguro de que deseas eliminar este producto?');
        if (!confirmacion) return;

        // Lógica para eliminar el producto
        fetch(`/products/${productId}`, {
            method: 'DELETE',
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error('Error al eliminar el producto');
                }
                alert('Producto eliminado correctamente.');
                window.location.href = '/PaginaDistribuidos'; // Redirige al catálogo después de eliminar
            })
            .catch(error => {
                console.error('Error:', error);
                alert('Ocurrió un error al intentar eliminar el producto.');
            });
    });

    // Cargar datos del producto en PaginaEdit
    document.addEventListener('DOMContentLoaded', function() {
        const urlParams = new URLSearchParams(window.location.search);
        const productId = urlParams.get('id');

        if (productId) {
            fetch(`/products/${productId}`)
                .then(response => response.json())
                .then(product => {
                    document.getElementById('nombre').value = product.name;
                    document.getElementById('precio').value = product.price;
                    document.getElementById('tipo').value = product.type;
                    document.getElementById('imagen').value = product.image;
                    document.getElementById('descripcion').value = product.description;
                })
                .catch(error => console.error('Error al cargar el producto:', error));
        }
    });
}

