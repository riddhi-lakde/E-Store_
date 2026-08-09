package com.estore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.estore.entity.Category;
import com.estore.request.CategoryRequest;
import com.estore.request.UpdateCategoryRequest;
import com.estore.response.CategoryResponse;
import com.estore.service.CategoryService;
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<CategoryResponse> saveCategory(
            @RequestBody CategoryRequest request) {

        return ResponseEntity.ok(categoryService.saveCategory(request));
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAllCategories() {

        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getCategoryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(categoryService.getCategoryById(id));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> updateCategory(
            @PathVariable Long id,
            @RequestBody UpdateCategoryRequest request) {

        return ResponseEntity.ok(
                categoryService.updateCategory(id, request));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(
            @PathVariable Long id) {

        categoryService.deleteCategory(id);

        return ResponseEntity.ok("Category deleted successfully");
    }

    @GetMapping("/name/{categoryName}")
    public ResponseEntity<CategoryResponse> findByCategoryName(
            @PathVariable String categoryName) {

        return ResponseEntity.ok(
                categoryService.findByCategoryName(categoryName));
    }

    @GetMapping("/search")
    public ResponseEntity<CategoryResponse> findByCategoryNameAndParentCategory(
            @RequestParam String categoryName,
            @RequestParam String parentCategoryName) {

        return ResponseEntity.ok(
                categoryService.findByCategoryNameAndParentCategory(
                        categoryName, parentCategoryName));
    }
}