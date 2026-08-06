package com.estore.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.Category;
import com.estore.entity.Product;
import com.estore.exception.CategoryException;
import com.estore.exception.ProductException;
import com.estore.repository.CategoryRepository;
import com.estore.repository.ProductRepository;
import com.estore.request.AddProductRequest;
import com.estore.request.UpdateProductRequest;
import com.estore.response.ProductResponse;
import com.estore.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository,
                              CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductResponse saveProduct(AddProductRequest request)
            throws ProductException {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new CategoryException("Category not found"));

        Product product = new Product();

        product.setTitle(request.getTitle());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setDiscountedPrice(request.getDiscountedPrice());
        product.setDiscountPercent(request.getDiscountPercent());
        product.setQuantity(request.getQuantity());
        product.setBrand(request.getBrand());
        product.setColor(request.getColor());
        product.setSizes(request.getSizes());
        product.setImageUrl(request.getImageUrl());
        product.setCategory(category);
        product.setCreatedAt(LocalDateTime.now());

        Product savedProduct = productRepository.save(product);

        return mapToResponse(savedProduct);
    }

    @Override
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ProductResponse getProductById(Long id)
            throws ProductException {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductException("Product not found"));

        return mapToResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Long id,
                                         UpdateProductRequest request)
            throws ProductException {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductException("Product not found"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new CategoryException("Category not found"));

        product.setTitle(request.getTitle());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setDiscountedPrice(request.getDiscountedPrice());
        product.setDiscountPercent(request.getDiscountPercent());
        product.setQuantity(request.getQuantity());
        product.setBrand(request.getBrand());
        product.setColor(request.getColor());
        product.setSizes(request.getSizes());
        product.setImageUrl(request.getImageUrl());
        product.setCategory(category);

        Product updatedProduct = productRepository.save(product);

        return mapToResponse(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id)
            throws ProductException {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductException("Product not found"));

        productRepository.delete(product);
    }

    @Override
    public List<ProductResponse> findByCategory(String category) {

        return productRepository.findByCategory(category)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> searchProduct(String query) {

        return productRepository.searchProduct(query)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> filterProducts(String category,
                                                Integer minPrice,
                                                Integer maxPrice,
                                                Integer minDiscount,
                                                String sort) {

        return productRepository.filterProducts(
                category,
                minPrice,
                maxPrice,
                minDiscount,
                sort)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> findByBrand(String brand) {

        return productRepository.findByBrand(brand)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> findByColor(String color) {

        return productRepository.findByColor(color)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> findByPriceRange(Integer minPrice,
                                                  Integer maxPrice) {

        return productRepository.findByPriceRange(minPrice, maxPrice)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> findByMinimumDiscount(Integer discount) {

        return productRepository.findByMinimumDiscount(discount)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> findByCategoryAndBrand(String category,
                                                        String brand) {

        return productRepository.findByCategoryAndBrand(category, brand)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ProductResponse mapToResponse(Product product) {

        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setTitle(product.getTitle());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setDiscountedPrice(product.getDiscountedPrice());
        response.setDiscountPercent(product.getDiscountPercent());
        response.setQuantity(product.getQuantity());
        response.setBrand(product.getBrand());
        response.setColor(product.getColor());
        response.setSizes(product.getSizes());
        response.setImageUrl(product.getImageUrl());
        response.setNumRatings(product.getNumRatings());

        if (product.getCategory() != null) {
            response.setCategoryId(product.getCategory().getCategoryId());
            response.setCategoryName(product.getCategory().getCategoryName());
        }

        return response;
    }
}