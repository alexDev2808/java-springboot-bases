package com.alex.curso.springboot.springboot_web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


// Controlador MVC: sus métodos devuelven el nombre de una vista
@Controller
public class UserController {

    // GET /details: pasa los datos a la vista mediante Model
    @GetMapping("/details")    
    public String details(Model model) {
        model.addAttribute("title", "Hola Mundo");
        model.addAttribute("name", "Alex");
        model.addAttribute("lastname", "Guzman");
        return "details"; // templates/details.html
    }
}
