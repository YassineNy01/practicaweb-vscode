package es.codeurjc.practicaweb_vscode.controllers;


import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.codeurjc.practicaweb_vscode.models.Product;

@RestController
@RequestMapping("/products")
public class ProductControler {

    // Simulated in-memory database
    private static List<Product> productList = new ArrayList<>();
    private static Long currentId = 1L;

    // CREATE - POST /products
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        product.setId(currentId++);
        productList.add(product);
        return product;
    }

    // READ - GET /products
    @GetMapping
    public List<Product> getAllProducts() {
        return productList;
    }

    // READ - GET /products/{id}
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productList.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // UPDATE (full) - PUT /products/{id}
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product updated) {
        for (Product p : productList) {
            if (p.getId().equals(id)) {
                p.setName(updated.getName());
                p.setPrice(updated.getPrice());
                p.setDescription(updated.getDescription());
                p.setInStock(updated.getInStock());
                return p;
            }
        }
        return null;
    }

    // UPDATE (partial) - PATCH /products/{id}
    @PatchMapping("/{id}")
    public Product patchProduct(@PathVariable Long id, @RequestBody Product partialUpdate) {
        for (Product p : productList) {
            if (p.getId().equals(id)) {
                if (partialUpdate.getName() != null) {
                    p.setName(partialUpdate.getName());
                }
                if (partialUpdate.getPrice() != null) {
                    p.setPrice(partialUpdate.getPrice());
                }
                if (partialUpdate.getDescription() != null) {
                    p.setDescription(partialUpdate.getDescription());
                }
                if (partialUpdate.getInStock() != null) {
                    p.setInStock(partialUpdate.getInStock());
                }
                return p;
            }
        }
        return null;
    }

    // DELETE - DELETE /products/{id}
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        boolean removed = productList.removeIf(p -> p.getId().equals(id));
        if (removed) {
            return "Product with ID " + id + " was removed.";
        } else {
            return "Product with ID " + id + " not found.";
        }
    }
}