package es.codeurjc.practicaweb_vscode.controllers;

import es.codeurjc.practicaweb_vscode.models.Product;

import org.springframework.web.bind.annotation.*;

import org.springframework.http;

import java.util.*;


@Service
public class ProductService {

	private Map<Long, Product> products = new HashMap<>();
    private long nextId = 1;


	//Aqui poner las clases que existan por defecto al iniciar la aplicacion
	public productService(){




	}

	public void save(Product product){
		if(product.getId() == null || product.getId() == 0){
			long id = nextId;
			nextId++;
			product.setId(id);
		}
        products.put(product.getId(), product);
	}

	public void deleteById(long id){
		this.product.remove(id);
	}


	public Collection<Post> findAll() {
		return products.values();
	}

	public Product findById(long id){
		return products.get(id);
	}
	

}
