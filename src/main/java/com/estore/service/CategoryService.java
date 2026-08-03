package com.estore.service;

import java.util.List;
import java.util.Optional;

import com.estore.entity.Category;

public interface CategoryService {

    Category saveCategory(Category category);

    List<Category> getAllCategories();

    Optional<Category> getCategoryById(Long categoryId);

    Category updateCategory(Category category);

    void deleteCategory(Long categoryId);

    Category findByCategoryName(String categoryName);

    Category findByCategoryNameAndParentCategory(String categoryName, String parentCategoryName);

}