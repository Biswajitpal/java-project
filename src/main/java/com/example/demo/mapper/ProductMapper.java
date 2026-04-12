package com.example.demo.mapper;

import java.util.Locale.Category;

import com.example.demo.dto.ProductDto;
import com.example.demo.entity.Product;

public class ProductMapper {
    // entity to dto
    public static ProductDto toProductDto(Product product) {
        if (product == null) {
            return null;
        }
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setName(product.getName());
        productDto.setPrice(product.getPrice());
        productDto.setDescription(product.getDescription());
        productDto.setCategoryId(product.getCategory().getId());
        return productDto;
    }

    // dto to entity
    public static Product toProductEntity(ProductDto productDto, com.example.demo.entity.Category category) {
        if (productDto == null) {
            return null;
        }
        Product product = new Product();
        // product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setDescription(productDto.getDescription());
        product.setCategory(category);
        return product;
    }
}