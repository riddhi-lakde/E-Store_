package com.estore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.estore.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

<<<<<<< HEAD
=======
    // Find products by category
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    @Query("SELECT p FROM Product p WHERE LOWER(p.category.name) = LOWER(:category)")
    List<Product> findByCategory(@Param("category") String category);

<<<<<<< HEAD
=======
    // Search products
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    @Query("SELECT p FROM Product p " +
           "WHERE LOWER(p.title) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(p.description) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(p.brand) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(p.category.name) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Product> searchProduct(@Param("query") String query);

<<<<<<< HEAD
=======
    // Filter products
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    @Query("SELECT p FROM Product p " +
           "WHERE (:category = '' OR LOWER(p.category.name) = LOWER(:category)) " +
           "AND ((:minPrice IS NULL AND :maxPrice IS NULL) " +
           "OR p.discountedPrice BETWEEN :minPrice AND :maxPrice) " +
           "AND (:minDiscount IS NULL OR p.discountPercent >= :minDiscount) " +
           "ORDER BY " +
           "CASE WHEN :sort = 'price_low' THEN p.discountedPrice END ASC, " +
           "CASE WHEN :sort = 'price_high' THEN p.discountedPrice END DESC")
    List<Product> filterProducts(
            @Param("category") String category,
            @Param("minPrice") Integer minPrice,
            @Param("maxPrice") Integer maxPrice,
            @Param("minDiscount") Integer minDiscount,
            @Param("sort") String sort
    );
}