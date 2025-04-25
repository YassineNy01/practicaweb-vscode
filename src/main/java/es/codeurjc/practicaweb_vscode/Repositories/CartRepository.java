package es.codeurjc.practicaweb_vscode.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import es.codeurjc.practicaweb_vscode.models.Cart;


public interface CartRepository extends JpaRepository <Cart,Long> {

}
