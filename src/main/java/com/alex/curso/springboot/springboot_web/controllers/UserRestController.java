package com.alex.curso.springboot.springboot_web.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alex.curso.springboot.springboot_web.models.User;


// Controlador REST: sus métodos devuelven datos (JSON), no una vista
@RestController
@RequestMapping("/api") // Prefijo común de las rutas; evita el choque con /details de UserController
public class UserRestController {
    // Instancia de ejemplo; se incluye en la respuesta como objeto JSON anidado
    User user = new User("Alex", "Guzman");
    // GET /api/details: Spring convierte el Map a JSON
    @GetMapping("/details")
    public Map<String, Object> details() {
        Map<String, Object> response = new HashMap<>();
        response.put("title", "Hola Mundo");
        response.put("user", user);
        return response;
    }
}
