package com.estore.service;

import com.estore.entity.Product;

public interface ProductService {

    // Save Product
    Product saveProduct(Product product);

    // Get All Products
    Iterable<Product> getAllProducts();

    // Get Product By Id
    Product getProductById(Integer id);

    // Delete Product
    void deleteProduct(Integer id);
}