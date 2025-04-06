package es.codeurjc.practicaweb_vscode.controllers;

import es.codeurjc.practicaweb_vscode.models.Product;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private Map<Long, Product> products = new HashMap<>();
    private long nextId = 1;

    @GetMapping
    public Collection<Product> getAllProducts() {
        return products.values();
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return products.get(id);
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        // Genera un ID único para el nuevo producto
        product.setId(nextId++);

        // Almacena el producto en el mapa
        products.put(product.getId(), product);

        // Devuelve el producto recién agregado
        return product;
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        products.put(id, product);
        return product;
    }

    @PatchMapping("/{id}")
    public Product patchProduct(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Product product = products.get(id);
        if (product != null) {
            updates.forEach((key, value) -> {
                switch (key) {
                    case "name":
                        product.setName((String) value);
                        break;
                    case "price":
                        product.setPrice((double) value);
                        break;
                    case "image": // Actualiza el campo de imagen si se incluye en los updates
                        product.setImage((String) value);
                        break;
                }
            });
        }
        return product;
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        products.remove(id);
    }

}