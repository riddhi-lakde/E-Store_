package com.estore.service;

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
import java.util.List;

import com.estore.entity.Category;

public interface CategoryService {

    Category createCategory(Category category);

    Category updateCategory(Long id, Category category);

    void deleteCategory(Long id);

    Category getCategoryById(Long id);

    List<Category> getAllCategories();
=======
import com.estore.entity.Category;

public interface CategoryService {

    Category saveCategory(Category category);

    Iterable<Category> getAllCategories();

    Category getCategoryById(Long id);

    void deleteCategory(Long id);

>>>>>>> c3f048b Added ProductController
}