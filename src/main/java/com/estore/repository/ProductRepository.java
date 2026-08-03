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
<<<<<<< HEAD
    @Query("SELECT p FROM Product p WHERE LOWER(p.category.categoryName) = LOWER(:category)")
=======
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    @Query("SELECT p FROM Product p WHERE LOWER(p.category.name) = LOWER(:category)")
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    List<Product> findByCategory(@Param("category") String category);

<<<<<<< HEAD
    // Search products by title, description, brand or category
=======
<<<<<<< HEAD
=======
    // Search products
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    @Query("SELECT p FROM Product p " +
           "WHERE LOWER(p.title) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(p.description) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(p.brand) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(p.category.categoryName) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Product> searchProduct(@Param("query") String query);

<<<<<<< HEAD
=======
    // Filter products
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    @Query("SELECT p FROM Product p " +
           "WHERE (:category = '' OR LOWER(p.category.categoryName) = LOWER(:category)) " +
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
            @Param("sort") String sort);

    // Find products by brand
    @Query("SELECT p FROM Product p WHERE LOWER(p.brand) = LOWER(:brand)")
    List<Product> findByBrand(@Param("brand") String brand);

    // Find products by color
    @Query("SELECT p FROM Product p WHERE LOWER(p.color) = LOWER(:color)")
    List<Product> findByColor(@Param("color") String color);

    // Find products in price range
    @Query("SELECT p FROM Product p WHERE p.discountedPrice BETWEEN :minPrice AND :maxPrice")
    List<Product> findByPriceRange(
            @Param("minPrice") Integer minPrice,
            @Param("maxPrice") Integer maxPrice);

    // Find products by minimum discount
    @Query("SELECT p FROM Product p WHERE p.discountPercent >= :discount")
    List<Product> findByMinimumDiscount(
            @Param("discount") Integer discount);

    // Find products by category and brand
    @Query("SELECT p FROM Product p " +
           "WHERE LOWER(p.category.categoryName) = LOWER(:category) " +
           "AND LOWER(p.brand) = LOWER(:brand)")
    List<Product> findByCategoryAndBrand(
            @Param("category") String category,
            @Param("brand") String brand);

}