package com.estore.controller;

<<<<<<< HEAD

=======
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.estore.entity.Category;
import com.estore.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // Save Category
    @PostMapping
    public Category saveCategory(@RequestBody Category category) {
        return categoryService.saveCategory(category);
    }

    // Get All Categories
    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    // Get Category By Id
    @GetMapping("/{id}")
    public Optional<Category> getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }

    // Update Category
    @PutMapping
    public Category updateCategory(@RequestBody Category category) {
        return categoryService.updateCategory(category);
    }

    // Delete Category
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return "Category Deleted Successfully";
    }
<<<<<<< HEAD

    // Find Category By Name
    @GetMapping("/name/{categoryName}")
    public Category findByCategoryName(@PathVariable String categoryName) {
        return categoryService.findByCategoryName(categoryName);
    }

    // Find Category By Name And Parent Category
    @GetMapping("/search")
    public Category findByCategoryNameAndParentCategory(
            @RequestParam String categoryName,
            @RequestParam String parentCategoryName) {

        return categoryService.findByCategoryNameAndParentCategory(categoryName, parentCategoryName);
    }

}
=======
<<<<<<< HEAD
}

=======
}
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
