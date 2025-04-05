package es.codeurjc.practicaweb_vscode.models;

public class Product {
    private Long id;
    private String name;
    private Double price;
    private String description;
    private Boolean inStock;
    private String image; // Nuevo atributo para la URL de la imagen

    // Constructor con parámetros
    public Product(Long id, String name, Double price, String description, Boolean inStock, String image) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.inStock = inStock;
        this.image = image; // Asignar el valor del nuevo campo
    }

    // Constructor vacío
    public Product() {}

    // Getters y setters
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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
