package es.codeurjc.practicaweb_vscode.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import es.codeurjc.practicaweb_vscode.models.Product;


public interface ProductRepository extends JpaRepository <Product, Long> {

}
