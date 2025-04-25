package es.codeurjc.practicaweb_vscode.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.codeurjc.practicaweb_vscode.Repositories.CartRepository;
import es.codeurjc.practicaweb_vscode.models.Cart;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }
    public Cart getCartById(Long id) {
        return cartRepository.getReferenceById(id);
    }
    public Cart saveCart(Cart cart) {
        return cartRepository.save(cart);
    }
    public void deleteCart(Long id) {
        cartRepository.deleteById(id);
    }

}
