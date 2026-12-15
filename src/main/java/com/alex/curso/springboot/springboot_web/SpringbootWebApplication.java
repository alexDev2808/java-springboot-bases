package com.alex.curso.springboot.springboot_web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan:
// busca componentes (@Controller, @RestController...) en este paquete y sus subpaquetes
@SpringBootApplication
public class SpringbootWebApplication {

	public static void main(String[] args) {
		// Arranca el contexto de Spring y el servidor embebido (Tomcat, puerto 8080 por defecto)
		SpringApplication.run(SpringbootWebApplication.class, args);
	}

}
