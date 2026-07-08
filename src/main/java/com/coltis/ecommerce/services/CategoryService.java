package com.coltis.ecommerce.services;

import com.coltis.ecommerce.exceptions.ResourceNotFoundException;
import com.coltis.ecommerce.models.Category;
import com.coltis.ecommerce.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    // Constructor explícito para inyección de dependencias
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    public Category readCategory(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con id: " + id));
    }

    public List<Category> readAllCategories() {
        return categoryRepository.findAll();
    }

    public Category updateCategory(Integer id, Category categoryRequest) {
        Category category = readCategory(id);
        category.setName(categoryRequest.getName());
        category.setDescription(categoryRequest.getDescription());
        return categoryRepository.save(category);
    }

    public void deleteCategory(Integer id) {
        Category category = readCategory(id);
        categoryRepository.delete(category);
    }
}