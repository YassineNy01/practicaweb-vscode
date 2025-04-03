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

    // CREATE - POST /carts
    @PostMapping
    public Cart createCart() {
        Cart cart = new Cart(currentCartId++);
        cartList.add(cart);
        return cart;
    }

    // READ - GET /carts
    @GetMapping
    public List<Cart> getAllCarts() {
        return cartList;
    }

    // READ - GET /carts/{id}
    @GetMapping("/{id}")
    public Cart getCartById(@PathVariable Long id) {
        return cartList.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Add product to a cart
    // POST /carts/{id}/products
    @PostMapping("/{id}/products")
    public Cart addProductToCart(@PathVariable Long id, @RequestBody Product product) {
        Cart cart = cartList.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (cart != null) {
            cart.addProduct(product);
        }
        return cart;
    }

    // Remove product from a cart
    // DELETE /carts/{cartId}/products/{productId}
    @DeleteMapping("/{cartId}/products/{productId}")
    public Cart removeProductFromCart(@PathVariable Long cartId, @PathVariable Long productId) {
        Cart cart = cartList.stream()
                .filter(c -> c.getId().equals(cartId))
                .findFirst()
                .orElse(null);

        if (cart != null) {
            cart.removeProduct(productId);
        }
        return cart;
    }

    // Clear entire cart
    // DELETE /carts/{id}/clear
    @DeleteMapping("/{id}/clear")
    public Cart clearCart(@PathVariable Long id) {
        Cart cart = cartList.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (cart != null) {
            cart.clearCart();
        }
        return cart;
    }

    // DELETE - Delete a cart
    @DeleteMapping("/{id}")
    public String deleteCart(@PathVariable Long id) {
        boolean removed = cartList.removeIf(c -> c.getId().equals(id));
        if (removed) {
            return "Cart with ID " + id + " was removed.";
        } else {
            return "Cart with ID " + id + " not found.";
        }
    }
} 
    
