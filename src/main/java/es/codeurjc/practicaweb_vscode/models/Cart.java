package es.codeurjc.practicaweb_vscode.models;

import java.util.ArrayList;
import java.util.List;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToMany
    @JoinTable (
        name = "cart_products",
        joinColumns = @JoinColumn(name = "cart_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id")
    )   
    private List<Product> products = new ArrayList<>();

    private Double totalPrice;

    public Cart() {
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


    public void addProduct(Product product) {
        this.products.add(product);
        product.getCarts().add(this);
        recalculateTotal();
    }


    public void removeProduct(Product product) {
        if(this.products.contains(product)){
                this.products.remove(product);
                product.getCarts().remove(this);
                recalculateTotal();
            }         
        } 


    public void clearCart() {

        for (Product product : products) {
            product.getCarts().remove(this);
        }
        this.products.clear();
        this.totalPrice = 0.0;
    }


    private void recalculateTotal() {
        this.totalPrice = products.stream().mapToDouble(Product::getPrice).sum();
    }


    @Override
    public String toString() {
        return "Cart [id=" + id + ", products=" + products + ", totalPrice=" + totalPrice + "]";
    }
}