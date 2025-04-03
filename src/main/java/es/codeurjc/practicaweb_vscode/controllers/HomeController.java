package es.codeurjc.practicaweb_vscode.controllers;
 
 import org.springframework.stereotype.Controller;
 import org.springframework.web.bind.annotation.GetMapping;
 
 @Controller
 public class HomeController {
 
     @GetMapping("/")
     public String home() {
         return "PaginaDistribuidos"; // Nombre del archivo HTML sin la extensión
     }
 }