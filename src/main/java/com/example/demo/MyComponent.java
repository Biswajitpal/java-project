package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class MyComponent {
	public MyComponent() {
		System.out.println("MyComponent has been initialized!");
	}

	public String getMessage() {
		return "Hello from MyComponent!";
	}
}

/* @RestController
class HelloController {

	@GetMapping("/hello")
	public String hello() {
		return "Spring Boot is working!";
	}
} */
