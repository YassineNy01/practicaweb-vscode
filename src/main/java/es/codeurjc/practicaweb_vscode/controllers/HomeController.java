package es.codeurjc.practicaweb_vscode.controllers;
 
 import org.springframework.stereotype.Controller;
 import org.springframework.web.bind.annotation.GetMapping;
 
 @Controller
 public class HomeController {
 
     @GetMapping("/")
     public String home() {
         return "PaginaDistribuidos"; 
     }
     @GetMapping("/PaginaDistribuidos")
     public String paginaDistribuidos() {
         return "PaginaDistribuidos"; 
     }
     @GetMapping("/PaginaAdd")
    public String paginaAdd() {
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