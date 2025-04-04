package es.codeurjc.practicaweb_vscode.models;




public class Product {
    private Long id;
    private String name;
    private Double price;
    private String description;
    private Boolean inStock;
    private String imagen;

    // Empty constructor (required for frameworks)
    public Product() {
    }

    // Constructor with parameters
    public Product(Long id, String name, Double price, String description, Boolean inStock, String imagen) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.inStock = inStock;
        this.imagen = imagen;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getInStock() {
        return inStock;
    }

    public void setInStock(Boolean inStock) {
        this.inStock = inStock;
    }

    public String getImagen() {
        return imagen;
    }

    public void setInStock(String imagen) {
        this.imagen = imagen;
    }


}
