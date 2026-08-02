package com.estore.service;


import java.util.List;

import com.estore.entity.Category;

public interface CategoryService {

    Category createCategory(Category category);

    Category updateCategory(Long id, Category category);

    void deleteCategory(Long id);

    Category getCategoryById(Long id);

    List<Category> getAllCategories();
<<<<<<< HEAD
}
=======

}
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
