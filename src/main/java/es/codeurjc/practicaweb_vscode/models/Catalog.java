package es.codeurjc.practicaweb_vscode.models;


import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private Long id;
    private String catalogName;
    private List<Product> products;

    public Catalog() {
        // Initialize list by default
        this.products = new ArrayList<>();
    }

    public Catalog(Long id, String catalogName) {
        this.id = id;
        this.catalogName = catalogName;
        this.products = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCatalogName() {
        return catalogName;
    }

    public void setCatalogName(String catalogName) {
        this.catalogName = catalogName;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    // Utility methods
    public void addProduct(Product product) {
        this.products.add(product);
    }

    public void removeProduct(Long productId) {
        this.products.removeIf(p -> p.getId().equals(productId));
    }
}
