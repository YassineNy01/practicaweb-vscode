package es.codeurjc.practicaweb_vscode.models;


import java.util.ArrayList;
import java.util.List;

public class Cart {
    private Long id;
    private List<Product> products;
    private Double totalPrice;

    public Cart() {
        this.products = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    public Cart(Long id) {
        this.id = id;
        this.products = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
        recalculateTotal();
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    // Utility methods
    public void addProduct(Product product) {
        this.products.add(product);
        this.totalPrice += product.getPrice();
    }

    public void removeProduct(Long productId) {
        for (Product p : products) {
            if (p.getId().equals(productId)) {
                this.totalPrice -= p.getPrice();
                products.remove(p);
                break;
            }
        }
    }

    public void clearCart() {
        this.products.clear();
        this.totalPrice = 0.0;
    }

    private void recalculateTotal() {
        double sum = 0.0;
        for (Product p : products) {
            sum += p.getPrice();
        }
        this.totalPrice = sum;
    }
}
