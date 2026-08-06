package com.estore.service;

import java.util.List;

import com.estore.exception.ProductException;
import com.estore.request.AddProductRequest;
import com.estore.request.UpdateProductRequest;
import com.estore.response.ProductResponse;

public interface ProductService {

    ProductResponse saveProduct(AddProductRequest request)
            throws ProductException;

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(Long id)
            throws ProductException;

    ProductResponse updateProduct(Long id,
            UpdateProductRequest request)
            throws ProductException;

    void deleteProduct(Long id)
            throws ProductException;

    List<ProductResponse> findByCategory(String category);

    List<ProductResponse> searchProduct(String query);

    List<ProductResponse> filterProducts(
            String category,
            Integer minPrice,
            Integer maxPrice,
            Integer minDiscount,
            String sort);

    List<ProductResponse> findByBrand(String brand);

    List<ProductResponse> findByColor(String color);

    List<ProductResponse> findByPriceRange(
            Integer minPrice,
            Integer maxPrice);

    List<ProductResponse> findByMinimumDiscount(
            Integer discount);

    List<ProductResponse> findByCategoryAndBrand(
            String category,
            String brand);
}