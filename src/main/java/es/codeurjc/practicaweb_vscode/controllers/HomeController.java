package es.codeurjc.practicaweb_vscode.controllers;
 
 import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
 import org.springframework.web.bind.annotation.GetMapping;
 import org.springframework.web.bind.annotation.RequestParam;

import es.codeurjc.practicaweb_vscode.Service.CatalogService;
import es.codeurjc.practicaweb_vscode.models.Catalog;

import org.springframework.ui.Model;
 
 @Controller
 public class HomeController {
 
    @Autowired
    private CatalogService catalogList;


     @GetMapping("/")
     public String home() {
        Catalog catalog = catalogList.getAllCatalogs().stream().findFirst()
                .orElseThrow(() -> new RuntimeException("No se encontró ningún catálogo en la base de datos"));

        return "redirect:/PaginaDistribuidos?catalogId=" + catalog.getId();
     }

     @GetMapping("/PaginaDistribuidos")
     public String paginaDistribuidos(@RequestParam(required = false) Long catalogId, Model model) {
        if(catalogId == null) {
            catalogId = catalogList.getAllCatalogs().stream().findFirst()
                    .orElseThrow(() -> new RuntimeException("No se encontró ningún catálogo en la base de datos")).getId();
                    return "redirect:/PaginaDistribuidos?catalogId=" + catalogId;
        }else{
            model.addAttribute("catalogId", catalogId);
        }
        return "PaginaDistribuidos"; 
     }

     @GetMapping("/PaginaAdd")
    public String paginaAdd(@RequestParam Long catalogId, Model model) {
        model.addAttribute("catalogId", catalogId);
        return "PaginaAdd"; 
    }
    @GetMapping("/PaginaCarrito")
    public String paginaCarrito() {
        return "PaginaCarrito"; 
    }
    @GetMapping("/PaginaComprar")
    public String paginaComprar() {
        return "PaginaComprar"; 
    }
        @GetMapping("/PaginaEdit")
    public String paginaEdit() {
        return "PaginaEdit"; 
    }
        @GetMapping("/PaginaProducto")
    public String paginaProducto() {
        return "PaginaProducto"; 
    }

 }