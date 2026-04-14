package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.CategoryDto;
import com.example.demo.entity.Category;
import com.example.demo.mapper.CategoryMapper;
import com.example.demo.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryDto createCategory(CategoryDto categoryDto) {
        Optional<Category> categoryExists = categoryRepository.findByName(categoryDto.getName());
        if (categoryExists.isPresent()) {
            throw new RuntimeException("Category already exists with name: " + categoryDto.getName());
        }
        Category category = CategoryMapper.toCategoryEntity(categoryDto);
        Category saved = categoryRepository.save(category);
        return CategoryMapper.toCategoryDto(saved);
    }

    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(CategoryMapper::toCategoryDto)
                .collect(Collectors.toList());
    }

    public CategoryDto getCategoryById(Long id) {
        System.out.println("Received service category id: " + id);
        return categoryRepository.findById(id)
                .map(CategoryMapper::toCategoryDto)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }

    public CategoryDto getCategoryByName(String name) {
        return categoryRepository.findByName(name)
                .map(CategoryMapper::toCategoryDto)
                .orElseThrow(() -> new RuntimeException("Category not found with name: " + name));
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
