package es.codeurjc.practicaweb_vscode.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.codeurjc.practicaweb_vscode.Repositories.CatalogRepository;
import es.codeurjc.practicaweb_vscode.models.Catalog;

@Service
public class CatalogService {

    @Autowired
    private CatalogRepository catalogRepository;


    public List<Catalog> getAllCatalogs() {
        return catalogRepository.findAll();
    }

    public Catalog getCatalogById(Long id) {
        return catalogRepository.getReferenceById(id);
    }

    public Catalog saveCatalog(Catalog catalog) {
        return catalogRepository.save(catalog);
    }

    public void deleteCatalog(Long id) {
        catalogRepository.deleteById(id);
    }
    

    
}
