package com.example.demo.controller;

import com.example.demo.dto.ProductDto;
import com.example.demo.dto.ProductFilterRequest;
import com.example.demo.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Product API", description = "API for managing products")
@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Get products with optional filtering, pagination, and sorting")
    @GetMapping
    public ResponseEntity<Page<ProductDto>> getProducts(@Valid ProductFilterRequest filter) {
        Page<ProductDto> products = productService.getProducts(filter);
        return ResponseEntity.ok(products);
    }
    
    @Operation(summary = "Create a new product")
    @ApiResponse(responseCode = "201", description = "Product created successfully")
    @PreAuthorize("hasAuthority('ROLE_SELLER')") // Only allow users with the SELLER role to create products
    @PostMapping
    public ResponseEntity<ProductDto> postMethodName(@RequestBody ProductDto entity) {
        System.out.println("Received controller product: " + entity);    
        return new ResponseEntity<>(productService.createProduct(entity), HttpStatus.CREATED);
    }

    @Operation(summary = "Get a product by its ID")
    @GetMapping("/{id}")
    public ProductDto getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }
    
    @Operation(summary = "Update an existing product by its ID")
    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @RequestBody ProductDto entity) {
        
        return new ResponseEntity<>(productService.updateProduct(id, entity), HttpStatus.OK);
    }

    @Operation(summary = "Delete a product by its ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return new ResponseEntity<>("Product with id " + id + " deleted successfully.", HttpStatus.OK);
    }
}
