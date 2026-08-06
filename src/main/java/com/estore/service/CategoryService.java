package com.estore.service;

import java.util.List;

import com.estore.exception.CategoryException;
import com.estore.request.CategoryRequest;
import com.estore.request.UpdateCategoryRequest;
import com.estore.response.CategoryResponse;

public interface CategoryService {

    CategoryResponse saveCategory(CategoryRequest request)
            throws CategoryException;

    List<CategoryResponse> getAllCategories();

    CategoryResponse getCategoryById(Long id)
            throws CategoryException;

    CategoryResponse updateCategory(Long id,
            UpdateCategoryRequest request)
            throws CategoryException;

    void deleteCategory(Long id)
            throws CategoryException;

    CategoryResponse findByCategoryName(String categoryName)
            throws CategoryException;

    CategoryResponse findByCategoryNameAndParentCategory(
            String categoryName,
            String parentCategoryName)
            throws CategoryException;
}