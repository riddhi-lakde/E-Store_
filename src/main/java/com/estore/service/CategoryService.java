package com.estore.service;

import java.util.List;
import java.util.Optional;

import com.estore.entity.Category;

public interface CategoryService {

    Category saveCategory(Category category);

    List<Category> getAllCategories();
<<<<<<< HEAD
}
=======

<<<<<<< HEAD
    Optional<Category> getCategoryById(Long categoryId);

    Category updateCategory(Category category);

    void deleteCategory(Long categoryId);

    Category findByCategoryName(String categoryName);

    Category findByCategoryNameAndParentCategory(String categoryName, String parentCategoryName);

}
=======
}
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
