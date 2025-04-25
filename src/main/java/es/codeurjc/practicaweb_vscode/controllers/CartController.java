package es.codeurjc.practicaweb_vscode.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.codeurjc.practicaweb_vscode.Repositories.CartRepository;
import es.codeurjc.practicaweb_vscode.models.Cart;
import es.codeurjc.practicaweb_vscode.models.Product;

@RestController
@RequestMapping("/carts")
public class CartController {


    @Autowired
    private CartRepository cartList;

    @PostMapping
    public Cart createCart(@RequestBody Cart cart) {
        cartList.save(cart);
        return cart;
    }

    @GetMapping
    public List<Cart> getAllCarts() {
        return cartList.findAll();
    }

    @GetMapping("/{id}")
    public Cart getCartById(@PathVariable Long id) {
        return cartList.getReferenceById(id);
    }

    @PostMapping("/{id}/products")
    public Cart addProductToCart(@PathVariable Long id, @RequestBody Product product) {
        Cart cart = cartList.getReferenceById(id);

        if (cart != null){

            if(product.getInStock()) {
                cart.addProduct(product);
                cartList.save(cart);
            } else {
                throw new RuntimeException("Error: El producto no tiene stock disponible");
            }
        } else{
            throw new RuntimeException("Error: No se pudo cargar el carro");
        }
        return cart;
    }


    @DeleteMapping("/{id}/products/{productId}")
    public Cart removeProductFromCart(@PathVariable Long id, @PathVariable Long productId) {
        Cart cart = cartList.getReferenceById(id);

        if (cart != null) {
            cart.removeProduct(cart.getProducts().stream()
                    .filter(product -> product.getId().equals(productId))
                    .findFirst()
                    .orElse(null));
        }

        return cart;
    }


    @DeleteMapping("/{id}/clear")
    public String clearActiveCart(@PathVariable Long id) {
        Cart cart = cartList.getReferenceById(id);

        if (cart != null) {
            cart.clearCart();
            return "Carrito vaciado correctamente";
        }

        return "No se encontró un carrito activo";
    }


}