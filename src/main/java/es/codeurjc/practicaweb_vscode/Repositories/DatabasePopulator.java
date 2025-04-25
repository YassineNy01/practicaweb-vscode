package es.codeurjc.practicaweb_vscode.Repositories;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import es.codeurjc.practicaweb_vscode.models.Catalog;
import es.codeurjc.practicaweb_vscode.models.Product;
import jakarta.annotation.PostConstruct;

@Component
@Profile("local")
public class DatabasePopulator {


        @Autowired
        private CatalogRepository repoC;
        private ProductRepository repoP;

        @PostConstruct
        private void populateDB(){


            //repoP.save(new Product(50, "camiseta", 200d, "Gamusino por favor funciona de una vez", true, "https://locall.host/wp-content/uploads/2023/06/localhost-8080-1-300x300.webp"));
            repoC.saveAll(
                Arrays.asList(
                    new Catalog(),
                    new Catalog()
                    )
                );
        }

}
