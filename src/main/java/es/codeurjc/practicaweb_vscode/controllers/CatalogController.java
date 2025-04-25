package es.codeurjc.practicaweb_vscode.controllers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.codeurjc.practicaweb_vscode.Repositories.CatalogRepository;
import es.codeurjc.practicaweb_vscode.models.Catalog;
import es.codeurjc.practicaweb_vscode.models.Product;

@RestController
@RequestMapping("/catalogs")
public class CatalogController {

    //private static List<Catalog> catalogList = new ArrayList<>();
    
    @Autowired
    private CatalogRepository catalogList;
    
    private static Long currentCatalogId = 1L;

    // CREATE - POST /catalogs
    @PostMapping
    public Catalog createCatalog(@RequestBody Catalog catalog) {
        catalog.setId(currentCatalogId++);
        catalogList.save(catalog);
        return catalog;
    }

    // READ - GET /catalogs
    @GetMapping
    public List<Catalog> getAllCatalogs() {
        List<Catalog> auxCataloglList = catalogList.findAll();
        return auxCataloglList;
    }

    // READ - GET /catalogs/{id}
    @GetMapping("/{id}")
    public Catalog getCatalogById(@PathVariable Long id) {
        
        return catalogList.getReferenceById(id);
    }

    // Add product to a specific catalog
    // POST /catalogs/{id}/products
    @PostMapping("/{id}/products")
    public Catalog addProductToCatalog(@PathVariable Long id, @RequestBody Product product) {
        Catalog catalog = catalogList.getReferenceById(id);

        if (catalog != null) {
            catalog.addProduct(product);
        }

        return catalog;
    }

    // Remove product from a catalog
    // DELETE /catalogs/{catalogId}/products/{productId}
    @DeleteMapping("/{catalogId}/products/{productId}")
    public Catalog removeProductFromCatalog(@PathVariable Long catalogId, @PathVariable Long productId) {
        Catalog catalog = catalogList.getReferenceById(productId);

        if (catalog != null) {
            catalog.removeProduct(productId);
        }
        return catalog;
    }

    // DELETE - Delete a catalog entirely
    @DeleteMapping("/{id}")
    public String deleteCatalog(@PathVariable Long id) {
        catalogList.deleteById(id);

        return "Catalog with ID " + id + " was removed.";
    }
}
