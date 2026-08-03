package com.estore.service;

import java.util.List;
import java.util.Optional;

import com.estore.entity.Product;

public interface ProductService {

    Product saveProduct(Product product);

    List<Product> getAllProducts();

    Optional<Product> getProductById(Long id);

    Product updateProduct(Product product);

    void deleteProduct(Long id);

    List<Product> findByCategory(String category);

    List<Product> searchProduct(String query);

    List<Product> filterProducts(String category,
                                 Integer minPrice,
                                 Integer maxPrice,
                                 Integer minDiscount,
                                 String sort);

    List<Product> findByBrand(String brand);

    List<Product> findByColor(String color);

    List<Product> findByPriceRange(Integer minPrice, Integer maxPrice);

    List<Product> findByMinimumDiscount(Integer discount);

    List<Product> findByCategoryAndBrand(String category, String brand);

}