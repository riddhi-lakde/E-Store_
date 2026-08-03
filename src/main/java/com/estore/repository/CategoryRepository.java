package com.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.estore.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Category findByCategoryName(String categoryName);

    @Query("SELECT c FROM Category c WHERE c.categoryName = :categoryName AND c.parentCategory.categoryName = :parentCategoryName")
    Category findByCategoryNameAndParentCategory(
            @Param("categoryName") String categoryName,
            @Param("parentCategoryName") String parentCategoryName);

}