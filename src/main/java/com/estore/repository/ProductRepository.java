package com.estore.repository;


import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Find product by Product ID
    Product findByProductId(Integer productId);

    // Find products by Product Name
    List<Product> findByProductName(String productName);

    // Find products by Status
    List<Product> findByStatus(String status);

    // Find products by Amount
    List<Product> findByAmount(Double amount);

}