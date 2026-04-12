package com.example.demo.service;
package com.example.demo.repository.;

import org.springframework.stereotype.Service;

import com.example.demo.dto.CategoryDto;

@Service
public class CategoryService {
    //create category
    public CategoryDto createCategory(CategoryDto categoryDto) {
        // Logic to save category to the database
        private CategoryRepository
         categoryRepository;

        public CategoryDto createCategory(CategoryDto categoryDto) {
            Category category = categoryRepository.save(categoryDto.toEntity());
            return categoryDto;
        }

        // return categoryDto; // Return the saved category (for simplicity)
    }
   /*  public CategoryDto getCategory(Long id) {
        // Logic to fetch category from the database
        return new CategoryDto(); // Return the fetched category (for simplicity)
    } */
}
