package com.example.demo.mapper;

import com.example.demo.dto.CategoryDto;
import com.example.demo.entity.Category;

public class CategoryMapper {
    public static CategoryDto toCategoryDto(Category category) {
        if (category == null) {
            return null;
        }
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(category.getId());
        categoryDto.setName(category.getName());
        categoryDto.setProducts(category.getProducts().stream().map(ProductMapper::toProductDto).toList());
        return categoryDto;
    }

    // here we can used library like mapstruct to avoid this boilerplate code
    public static Category toCategoryEntity(CategoryDto categoryDto) {
        if (categoryDto == null) {
            return null;
        }
        Category category = new Category();
        // category.setId(categoryDto.getId());
        category.setName(categoryDto.getName());
        return category;
    }
}
