// Este es el archivo principal de la aplicación Spring Boot 
//para el microservicio de productos.

package com.manubp.productos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
// @RestController
public class ApirestProductosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApirestProductosApplication.class, args);
	}
	
	@GetMapping
	public String home() {
		return "Hola Mundo desde el microservicio de productos";
	}

}
