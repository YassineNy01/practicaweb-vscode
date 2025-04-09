package es.codeurjc.practicaweb_vscode.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.codeurjc.practicaweb_vscode.models.Cart;
import es.codeurjc.practicaweb_vscode.models.Product;

@RestController
@RequestMapping("/carts")
public class CartController {

    private static List<Cart> cartList = new ArrayList<>();
    private static Long currentCartId = 1L;
    private static Long currentUserCartId = null; //


    public Cart getActiveCart() {
        if (currentUserCartId == null) {
            Cart newCart = new Cart(currentCartId++);
            currentUserCartId = newCart.getId();
            cartList.add(newCart);
        }

        return cartList.stream()
                .filter(c -> c.getId().equals(currentUserCartId))
                .findFirst()
                .orElse(null);
    }


    @GetMapping("/active")
    public Cart fetchActiveCart() {
        return getActiveCart();
    }

    @PostMapping("/active/products")
    public Cart addProductToActiveCart(@RequestBody Product product) {
        Cart cart = getActiveCart();
        if (product.getInStock() == null || !product.getInStock()) {
            throw new RuntimeException("Error: El producto no tiene stock disponible");
        }

        if (cart != null) {
            cart.addProduct(product);
            cart.getTotalPrice();
        } else {
            throw new RuntimeException("Error: No se pudo encontrar o crear un carrito activo");
        }

        return cart;
    }


    @DeleteMapping("/active/products/{productId}")
    public Cart removeProductFromActiveCart(@PathVariable Long productId) {
        Cart cart = getActiveCart();

        if (cart != null) {
            cart.removeProduct(productId);
        }

        return cart;
    }


    @DeleteMapping("/active/clear")
    public String clearActiveCart() {
        Cart cart = getActiveCart();

        if (cart != null) {
            cart.clearCart();
            return "Carrito vaciado correctamente";
        }

        return "No se encontró un carrito activo";
    }


    @GetMapping
    public List<Cart> getAllCarts() {
        return cartList;
    }
}