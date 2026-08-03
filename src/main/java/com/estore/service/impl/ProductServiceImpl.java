package com.estore.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.estore.entity.Product;
import com.estore.repository.ProductRepository;
import com.estore.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Product updateProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    public List<Product> searchProduct(String query) {
        return productRepository.searchProduct(query);
    }

    @Override
    public List<Product> filterProducts(String category,
                                        Integer minPrice,
                                        Integer maxPrice,
                                        Integer minDiscount,
                                        String sort) {
        return productRepository.filterProducts(category,
                minPrice,
                maxPrice,
                minDiscount,
                sort);
    }

    @Override
    public List<Product> findByBrand(String brand) {
        return productRepository.findByBrand(brand);
    }

    @Override
    public List<Product> findByColor(String color) {
        return productRepository.findByColor(color);
    }

    @Override
    public List<Product> findByPriceRange(Integer minPrice,
                                          Integer maxPrice) {
        return productRepository.findByPriceRange(minPrice, maxPrice);
    }

    @Override
    public List<Product> findByMinimumDiscount(Integer discount) {
        return productRepository.findByMinimumDiscount(discount);
    }

    @Override
    public List<Product> findByCategoryAndBrand(String category,
                                                String brand) {
        return productRepository.findByCategoryAndBrand(category, brand);
    }

}