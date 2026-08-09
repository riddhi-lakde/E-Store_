package com.estore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.estore.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // =====================================================
    // FIND PRODUCTS BY CATEGORY
    // Includes:
    // 1. Direct category
    // 2. Child category
    // 3. Grandchild category
    // =====================================================

    @Query("""
        SELECT DISTINCT p
        FROM Product p
        LEFT JOIN p.category c
        LEFT JOIN c.parentCategory parent
        LEFT JOIN parent.parentCategory grandParent
        WHERE
            LOWER(c.categoryName) = LOWER(:category)
            OR LOWER(parent.categoryName) = LOWER(:category)
            OR LOWER(grandParent.categoryName) = LOWER(:category)
    """)
    List<Product> findByCategory(
            @Param("category") String category
    );


    // =====================================================
    // SEARCH PRODUCTS
    // =====================================================

    @Query("""
        SELECT p
        FROM Product p
        WHERE
            LOWER(p.title) LIKE LOWER(CONCAT('%', :query, '%'))
            OR LOWER(p.description) LIKE LOWER(CONCAT('%', :query, '%'))
            OR LOWER(p.brand) LIKE LOWER(CONCAT('%', :query, '%'))
            OR LOWER(p.category.categoryName)
                LIKE LOWER(CONCAT('%', :query, '%'))
    """)
    List<Product> searchProduct(
            @Param("query") String query
    );


    // =====================================================
    // FILTER PRODUCTS
    // =====================================================

    @Query("""
    	    SELECT DISTINCT p
    	    FROM Product p
    	    LEFT JOIN p.category c
    	    LEFT JOIN c.parentCategory parent
    	    LEFT JOIN parent.parentCategory grandParent
    	    WHERE
    	        (
    	            :category = ''
    	            OR LOWER(c.categoryName) = LOWER(:category)
    	            OR LOWER(parent.categoryName) = LOWER(:category)
    	            OR LOWER(grandParent.categoryName) = LOWER(:category)
    	        )
    	        AND
    	        (
    	            (:minPrice IS NULL AND :maxPrice IS NULL)
    	            OR p.discountedPrice BETWEEN :minPrice AND :maxPrice
    	        )
    	        AND
    	        (
    	            :minDiscount IS NULL
    	            OR p.discountPercent >= :minDiscount
    	        )
    	    ORDER BY
    	        CASE
    	            WHEN :sort = 'price_low'
    	            THEN p.discountedPrice
    	        END ASC,

    	        CASE
    	            WHEN :sort = 'price_high'
    	            THEN p.discountedPrice
    	        END DESC
    	""")
    	List<Product> filterProducts(
    	        @Param("category") String category,
    	        @Param("minPrice") Integer minPrice,
    	        @Param("maxPrice") Integer maxPrice,
    	        @Param("minDiscount") Integer minDiscount,
    	        @Param("sort") String sort
    	);


    // =====================================================
    // FIND BY BRAND
    // =====================================================

    @Query("""
        SELECT p
        FROM Product p
        WHERE LOWER(p.brand) = LOWER(:brand)
    """)
    List<Product> findByBrand(
            @Param("brand") String brand
    );


    // =====================================================
    // FIND BY COLOR
    // =====================================================

    @Query("""
        SELECT p
        FROM Product p
        WHERE LOWER(p.color) = LOWER(:color)
    """)
    List<Product> findByColor(
            @Param("color") String color
    );


    // =====================================================
    // FIND BY PRICE RANGE
    // =====================================================

    @Query("""
        SELECT p
        FROM Product p
        WHERE p.discountedPrice
        BETWEEN :minPrice AND :maxPrice
    """)
    List<Product> findByPriceRange(
            @Param("minPrice") Integer minPrice,
            @Param("maxPrice") Integer maxPrice
    );


    // =====================================================
    // FIND BY MINIMUM DISCOUNT
    // =====================================================

    @Query("""
        SELECT p
        FROM Product p
        WHERE p.discountPercent >= :discount
    """)
    List<Product> findByMinimumDiscount(
            @Param("discount") Integer discount
    );


    // =====================================================
    // FIND BY CATEGORY AND BRAND
    // =====================================================

    @Query("""
        SELECT p
        FROM Product p
        WHERE
            LOWER(p.category.categoryName)
                = LOWER(:category)
            AND
            LOWER(p.brand)
                = LOWER(:brand)
    """)
    List<Product> findByCategoryAndBrand(
            @Param("category") String category,
            @Param("brand") String brand
    );

}