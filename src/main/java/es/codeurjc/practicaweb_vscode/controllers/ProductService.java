package es.codeurjc.practicaweb_vscode.controllers;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import es.codeurjc.practicaweb_vscode.models.Product;

@Service
public class ProductService {

    private Map<Long, Product> products = new HashMap<>();
    private long nextId = 1;

    public void save(Product product) {
        if (product.getId() == null || product.getId() == 0) {
            product.setId(nextId++);
        }
        products.put(product.getId(), product);
    }

    public void deleteById(long id) {
        products.remove(id);
    }

    public Collection<Product> findAll() {
        return products.values();
    }

    public Product findById(long id) {
        return products.get(id);
    }
}
