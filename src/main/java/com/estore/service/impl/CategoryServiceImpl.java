package com.estore.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.Category;
import com.estore.exception.CategoryException;
import com.estore.repository.CategoryRepository;
import com.estore.request.CategoryRequest;
import com.estore.request.UpdateCategoryRequest;
import com.estore.response.CategoryResponse;
import com.estore.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public CategoryResponse saveCategory(CategoryRequest request)
            throws CategoryException {

        Category category = new Category();

        category.setCategoryName(request.getCategoryName());
        category.setLevel(request.getLevel());

        if (request.getParentCategoryId() != null) {

            Category parentCategory = categoryRepository
                    .findById(request.getParentCategoryId())
                    .orElseThrow(() ->
                            new CategoryException("Parent Category not found"));

            category.setParentCategory(parentCategory);
        }

        Category savedCategory = categoryRepository.save(category);

        return mapToResponse(savedCategory);
    }

    @Override
    public List<CategoryResponse> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CategoryResponse getCategoryById(Long id)
            throws CategoryException {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryException("Category not found"));

        return mapToResponse(category);
    }

    @Override
    public CategoryResponse updateCategory(Long id,
                                           UpdateCategoryRequest request)
            throws CategoryException {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryException("Category not found"));

        category.setCategoryName(request.getCategoryName());
        category.setLevel(request.getLevel());

        if (request.getParentCategoryId() != null) {

            Category parentCategory = categoryRepository
                    .findById(request.getParentCategoryId())
                    .orElseThrow(() ->
                            new CategoryException("Parent Category not found"));

            category.setParentCategory(parentCategory);

        } else {

            category.setParentCategory(null);
        }

        Category updatedCategory = categoryRepository.save(category);

        return mapToResponse(updatedCategory);
    }

    @Override
    public void deleteCategory(Long id)
            throws CategoryException {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryException("Category not found"));

        categoryRepository.delete(category);
    }

    @Override
    public CategoryResponse findByCategoryName(String categoryName)
            throws CategoryException {

        Category category = categoryRepository.findByCategoryName(categoryName);

        if (category == null) {
            throw new CategoryException("Category not found");
        }

        return mapToResponse(category);
    }

    @Override
    public CategoryResponse findByCategoryNameAndParentCategory(
            String categoryName,
            String parentCategoryName)
            throws CategoryException {

        Category category = categoryRepository
                .findByCategoryNameAndParentCategory(
                        categoryName,
                        parentCategoryName);

        if (category == null) {
            throw new CategoryException("Category not found");
        }

        return mapToResponse(category);
    }

    private CategoryResponse mapToResponse(Category category) {

        CategoryResponse response = new CategoryResponse();

        response.setCategoryId(category.getCategoryId());
        response.setCategoryName(category.getCategoryName());
        response.setLevel(category.getLevel());

        if (category.getParentCategory() != null) {

            response.setParentCategoryId(
                    category.getParentCategory().getCategoryId());

            response.setParentCategoryName(
                    category.getParentCategory().getCategoryName());
        }

        return response;
    }


}