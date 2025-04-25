package es.codeurjc.practicaweb_vscode.controllers;

import es.codeurjc.practicaweb_vscode.models.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import es.codeurjc.practicaweb_vscode.Repositories.ProductRepository;
import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository products;

    private long nextId = 1;

    @GetMapping
    public Collection<Product> getAllProducts() {
        return products.findAll();
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return products.getReferenceById(id);
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        product.setId(nextId++);
        products.save(product);
        return product;
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);

        products.deleteById(id);
        products.save(product);

        return product;
    }

    @PatchMapping("/{id}")
    public Product patchProduct(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Product product = products.getReferenceById(id);
        if (product != null) {
            updates.forEach((key, value) -> {
                switch (key) {
                    case "name":
                        product.setName((String) value);
                        break;
                    case "price":
                        product.setPrice((double) value);
                        break;
                    case "image":
                        product.setImage((String) value);
                        break;
                }
            });
        }
        return product;
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        products.deleteById(id);
    }

}