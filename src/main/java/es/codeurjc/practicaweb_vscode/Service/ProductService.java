package es.codeurjc.practicaweb_vscode.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.codeurjc.practicaweb_vscode.Repositories.ProductRepository;
import es.codeurjc.practicaweb_vscode.models.Cart;
import es.codeurjc.practicaweb_vscode.models.Product;

@Service
public class ProductService {

    @Autowired
    private ProductRepository products;

    public List<Product> getAllProducts() {
        return products.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return products.findById(id);
    }

    public Product saveProduct(Product product) {
        return products.save(product);
    }

    public void deleteProduct(Long id) {
        Product product = products.getReferenceById(id);

        //manten el duplicado de la lista de carritops para que no se modifique la original mientras se seta iterando
        List<Cart> cartsToUpdate = new ArrayList<>(product.getCarts());

        for (Cart cart : cartsToUpdate) {
            cart.removeProduct(product);
        }

        products.deleteById(id);
    }



}
