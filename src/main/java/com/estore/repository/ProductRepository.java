package com.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

}