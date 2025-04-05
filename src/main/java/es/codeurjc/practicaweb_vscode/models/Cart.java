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

    // Agregar producto al carrito
    public void addProduct(Product product) {
        this.products.add(product);
        this.totalPrice += product.getPrice();
    }

    // Eliminar producto del carrito
    public void removeProduct(Long productId) {
        for (Product product : products) {
            if (product.getId().equals(productId)) {
                this.totalPrice -= product.getPrice();
                products.remove(product);
                break;
            }
        }
    }

    // Vaciar el carrito
    public void clearCart() {
        this.products.clear();
        this.totalPrice = 0.0;
    }

    // Recalcular el precio total
    private void recalculateTotal() {
        this.totalPrice = products.stream().mapToDouble(Product::getPrice).sum();
    }
}