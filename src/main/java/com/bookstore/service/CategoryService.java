package com.bookstore.service;

import com.bookstore.entity.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    List<Category> getAllCategories();
    void saveCategory(Category category);
    Optional<Category> getCategoryById(Long id);
    void deleteCategoryById(Long id);
}
