document.addEventListener("DOMContentLoaded", function () {
    cargarProductos();

    document.getElementById("añadir-articulo")?.addEventListener("click", function () {
        agregarProducto();
    });

    document.getElementById("ir-catalogo")?.addEventListener("click", function () {
        window.location.href = "PaginaPrincipal.html";
    });

    document.getElementById("ir-carrito")?.addEventListener("click", function () {
        window.location.href = "PaginaCarrito.html";
    });

    document.getElementById("nuevo-producto")?.addEventListener("click", function () {
        window.location.href = "AñadirProducto.html";
    });
});

async function cargarProductos() {
    try {
        const response = await fetch("/products");
        const productos = await response.json();
        const contenedor = document.querySelector(".row.py-3");

        contenedor.innerHTML = "";  // Limpiar productos anteriores

        productos.forEach(producto => {
            const productoHTML = `
                <div class="col-md-2">
                    <h2>${producto.name}</h2>
                    <p>${producto.price} €</p>
                    <img src="${producto.image || '../static/assets/Placeholder.png'}" alt="img_producto" class="img-thumbnail">
                    <button class="btn btn-success mt-2" onclick="agregarAlCarrito(${producto.id})">Añadir al carrito</button>
                </div>
            `;
            contenedor.innerHTML += productoHTML;
        });
    } catch (error) {
        console.error("Error cargando productos:", error);
    }
}

async function agregarProducto() {
    const nombre = document.getElementById("nombre").value;
    const precio = document.getElementById("precio").value;
    const imagen = document.getElementById("imagen").value;

    if (!nombre || !precio) {
        alert("Por favor, completa el nombre y el precio.");
        return;
    }

    const producto = {
        name: nombre,
        price: parseFloat(precio),
        image: imagen
    };

    try {
        const response = await fetch("/products", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(producto)
        });

        if (response.ok) {
            alert("Producto añadido correctamente");
            window.location.href = "PaginaPrincipal.html";
        } else {
            alert("Error al añadir el producto");
        }
    } catch (error) {
        console.error("Error:", error);
    }
}

function agregarAlCarrito(id) {
    alert(`Producto con ID ${id} añadido al carrito (pendiente de implementar).`);
}
