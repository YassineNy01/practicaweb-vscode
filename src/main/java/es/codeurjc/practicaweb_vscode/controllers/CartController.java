package es.codeurjc.practicaweb_vscode.controllers;

import es.codeurjc.practicaweb_vscode.models.Cart;
import es.codeurjc.practicaweb_vscode.models.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/carts")
public class CartController {

    private static List<Cart> cartList = new ArrayList<>();
    private static Long currentCartId = 1L;
    private static Long currentUserCartId = null; // Id del carrito activo para el usuario

    // Crear un nuevo carrito (si no existe) al obtener el carrito activo
    public Cart getActiveCart() {
        // Si no hay carrito activo del usuario, creamos uno
        if (currentUserCartId == null) {
            Cart newCart = new Cart(currentCartId++);
            currentUserCartId = newCart.getId();
            cartList.add(newCart);
        }

        // Retorna el carrito activo del usuario
        return cartList.stream()
                .filter(c -> c.getId().equals(currentUserCartId))
                .findFirst()
                .orElse(null);
    }

    // Obtener el carrito activo (GET /carts/active)
    @GetMapping("/active")
    public Cart fetchActiveCart() {
        return getActiveCart();
    }

    // Añadir producto al carrito activo (POST /carts/active/products)
    @PostMapping("/active/products")
    public Cart addProductToActiveCart(@RequestBody Product product) {
        Cart cart = getActiveCart();

        if (cart != null) {
            cart.addProduct(product); // Añade el producto recibido al carrito
        } else {
            throw new RuntimeException("Error: No se pudo encontrar o crear un carrito activo");
        }

        return cart; // Devuelve el carrito actualizado
    }

    // Eliminar un producto del carrito activo (DELETE /carts/active/products/{productId})
    @DeleteMapping("/active/products/{productId}")
    public Cart removeProductFromActiveCart(@PathVariable Long productId) {
        Cart cart = getActiveCart();

        if (cart != null) {
            cart.removeProduct(productId); // Elimina el producto por su ID
        }

        return cart;
    }

    // Vaciar el carrito activo (DELETE /carts/active/clear)
    @DeleteMapping("/active/clear")
    public String clearActiveCart() {
        Cart cart = getActiveCart();

        if (cart != null) {
            cart.clearCart(); // Vaciar el carrito
            return "Carrito vaciado correctamente";
        }

        return "No se encontró un carrito activo";
    }

    // Obtener todos los carritos (GET /carts)
    @GetMapping
    public List<Cart> getAllCarts() {
        return cartList;
    }
}