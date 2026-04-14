package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(info = @Info(title = "Product API", version = "1.0", description = "API for managing products and categories",
	contact = @Contact(name = "Biswajit", email = "biswajit@gamil.com")
))
@SpringBootApplication
public class ProductApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(ProductApplication.class, args);
		/* MyComponent myComponent = context.getBean(MyComponent.class);
		System.out.println(myComponent.getMessage()); */
		/* MyApp myApp = context.getBean(MyApp.class);
		myApp.run(); */
		
	}
}

/* @RestController
class HelloController {

	@GetMapping("/hello")
	public String hello() {
		return "Spring Boot is working!";
	}
} */
