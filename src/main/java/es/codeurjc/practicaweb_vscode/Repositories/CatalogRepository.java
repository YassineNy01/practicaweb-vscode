package es.codeurjc.practicaweb_vscode.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import es.codeurjc.practicaweb_vscode.models.Catalog;


public interface CatalogRepository extends JpaRepository <Catalog , Long >{

}
