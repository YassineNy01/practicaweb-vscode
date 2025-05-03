package es.codeurjc.practicaweb_vscode.controllers;

import es.codeurjc.practicaweb_vscode.models.Catalog;
import es.codeurjc.practicaweb_vscode.models.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import es.codeurjc.practicaweb_vscode.Service.CatalogService;
import es.codeurjc.practicaweb_vscode.Service.ProductService;

import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private CatalogService catalogService;
    

    @GetMapping
    public List<Product> getAllProducts() {
        return  productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.getProductById(id).orElseThrow(() -> new RuntimeException("No se encontró el producto con id: " + id));
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product, @RequestParam Long catalogId) {
        Catalog catalog = catalogService.getCatalogById(catalogId);
        product.setCatalog(catalog);
        return productService.saveProduct(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        return productService.saveProduct(product);

    }

    // Revisar la implementacion del patch
    @PatchMapping("/{id}")
    public Product patchProduct(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Product product = productService.getProductById(id).orElseThrow(() -> new RuntimeException("No se encontró el producto con id: " + id));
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
        productService.deleteProduct(id);
    }



}