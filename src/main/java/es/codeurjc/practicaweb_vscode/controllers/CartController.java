package es.codeurjc.practicaweb_vscode.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.codeurjc.practicaweb_vscode.Service.ProductService;
import es.codeurjc.practicaweb_vscode.Service.CartService;
import es.codeurjc.practicaweb_vscode.models.Cart;
import es.codeurjc.practicaweb_vscode.models.Product;

@RestController
@RequestMapping("/carts")
public class CartController {

    @Autowired
    private ProductService productList;
    @Autowired
    private CartService cartList;

    @PostMapping
    public Cart createCart(@RequestBody Cart cart) {
        cartList.saveCart(cart);
        return cart;
    }

    @GetMapping
    public List<Cart> getAllCarts() {
        return cartList.getAllCarts();
    }

    @GetMapping("/{cartId}")
    public ResponseEntity<?> getCartById(@PathVariable Long cartId) {
        
        //Todos estos logs estimulan el codigo para que a su vez no se rompa por estar marcado como "lazy" NO QUITAR

        for (Cart cart : cartList.getAllCarts()) {
            System.out.println("cart: " + cart.toString());
        }

        System.out.println("cartId: " + cartId);
        
        Cart cart = cartList.getCartById(cartId);

        if (cart == null) {
            System.out.println("el carro es nulo");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Carrito no encontrado");
        }
    return ResponseEntity.ok(cart);
}
    @PostMapping("/{cartId}/products/{productId}")
    public ResponseEntity<?> addProductToCart(@PathVariable Long productId, @PathVariable Long cartId) {
        Cart cart = cartList.getCartById(cartId);

        if (cart != null){
            Product product = productList.getProductById(productId).orElseThrow(() -> new RuntimeException("No se encontró el producto con id: " + productId));
            if(product.getInStock()) {
                cart.addProduct(product);
                cartList.saveCart(cart);
                return ResponseEntity.ok("producto añadido al carrito correctamente");
            } else {
                throw new RuntimeException("Error: El producto no tiene stock disponible");
            }
        } else{
            throw new RuntimeException("Error: No se pudo cargar el carro");
        }
    }


    @DeleteMapping("/{cartId}/products/{productId}")
    public Cart removeProductFromCart(@PathVariable Long cartId, @PathVariable Long productId) {

        Cart cart = cartList.getCartById(cartId);

        Product product = cart.getProducts().stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst()
                .orElse(null);

        if(product == null) {
            System.out.println("el producto es nulo");
            throw new RuntimeException("Error: No se encontró el producto en el carrito");
        }
        System.out.println("eliminando producto: " + product.toString() + "del carro: " + cart.toString());
        cart.removeProduct(product);
        cartList.saveCart(cart);

        return cart;
    }


    @DeleteMapping("/{cartId}/clear")
    public String clearActiveCart(@PathVariable Long cartId) {
        Cart cart = cartList.getCartById(cartId);

        if (cart != null) {
            cart.clearCart();
            cartList.saveCart(cart);
            return "Carrito vaciado correctamente";
        }

        return "No se encontró un carrito activo";
    }


}