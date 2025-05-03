package es.codeurjc.practicaweb_vscode.controllers;
 
 import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
 import org.springframework.web.bind.annotation.GetMapping;
 import org.springframework.web.bind.annotation.RequestParam;

import es.codeurjc.practicaweb_vscode.Service.CartService;
import es.codeurjc.practicaweb_vscode.Service.CatalogService;
import es.codeurjc.practicaweb_vscode.models.Catalog;

import org.springframework.ui.Model;
 
 @Controller
 public class HomeController {
 
    @Autowired
    private CatalogService catalogList;
    @Autowired
    private CartService cartList;

     @GetMapping("/")
     public String home() {
        Catalog catalog = catalogList.getAllCatalogs().stream().findFirst()
                .orElseThrow(() -> new RuntimeException("No se encontró ningún catálogo en la base de datos"));

        return "redirect:/PaginaDistribuidos?catalogId=" + catalog.getId();
     }

     @GetMapping("/PaginaDistribuidos")
     public String paginaDistribuidos(@RequestParam(required = false) Long catalogId, @RequestParam(required = false) Long cartId, Model model) {
        if(catalogId == null || cartId == null) {
            catalogId = catalogList.getAllCatalogs().stream().findFirst()
                    .orElseThrow(() -> new RuntimeException("No se encontró ningún catálogo en la base de datos")).getId();
            cartId = cartList.getAllCarts().stream().findFirst()
                    .orElseThrow(() -> new RuntimeException("No se encontró ningún carrito en la base de datos")).getId();
                    return "redirect:/PaginaDistribuidos?catalogId=" + catalogId + "&cartId=" + cartId;
        }

        return "PaginaDistribuidos";
     }

     @GetMapping("/PaginaAdd")
    public String paginaAdd(@RequestParam Long catalogId, Model model) {
        model.addAttribute("catalogId", catalogId);
        return "PaginaAdd"; 
    }
    @GetMapping("/PaginaCarrito")
    public String paginaCarrito(@RequestParam(required = false) Long cartId, Model model) {
        if(cartId == null) {
            cartId = cartList.getAllCarts().stream().findFirst()
                    .orElseThrow(() -> new RuntimeException("No se encontró ningún carrito en la base de datos")).getId();
                    return "redirect:/PaginaCarrito?cartId=" + cartId;
        }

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