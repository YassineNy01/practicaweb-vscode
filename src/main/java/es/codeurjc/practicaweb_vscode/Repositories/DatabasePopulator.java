package es.codeurjc.practicaweb_vscode.Repositories;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import es.codeurjc.practicaweb_vscode.models.Cart;
import es.codeurjc.practicaweb_vscode.models.Catalog;
import es.codeurjc.practicaweb_vscode.models.Product;
import jakarta.annotation.PostConstruct;

@Component
@Profile("local")
public class DatabasePopulator {


        @Autowired
        private CatalogRepository repoC;
        @Autowired
        private ProductRepository repoP;
        @Autowired
        private CartRepository repoCart;


        @PostConstruct
        private void populateDB(){

            Cart cart = new Cart();
            repoCart.save(cart);

            Catalog CRopa  = new Catalog("Ropa");
            Catalog CTecnologia = new Catalog("Tecnologia");

            repoC.saveAll(
                Arrays.asList(
                    CRopa,
                    CTecnologia)
                );

            Product camiseta = new Product("Camiseta", 200d, "Gamusino por favor funciona de una vez", true, "https://locall.host/wp-content/uploads/2023/06/localhost-8080-1-300x300.webp");
            camiseta.setCatalog(CRopa);
            Product pantalon = new Product("Pantalon", 250d, "Gamusino por favor funciona de una vez demonios", false, "https://locall.host/wp-content/uploads/2023/06/localhost-8080-1-300x300.webp");
            pantalon.setCatalog(CRopa);
            
            repoP.saveAll(
                Arrays.asList(
                    camiseta,
                    pantalon
                    )
                );

            
            
                
        }

}
