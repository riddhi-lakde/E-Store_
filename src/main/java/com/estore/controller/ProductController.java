package com.estore.controller;

import java.util.List;
<<<<<<< HEAD
import java.util.Optional;
=======

<<<<<<< HEAD
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
=======
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git

import org.springframework.web.bind.annotation.*;
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git

import com.estore.entity.Product;
import com.estore.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

<<<<<<< HEAD
    public ProductController(ProductService productService) {
=======
<<<<<<< HEAD
    // Save Product
    @PostMapping("/save")
    public ResponseEntity<Product> saveProduct(@RequestBody Product product) {
        Product savedProduct = productService.saveProduct(product);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
=======
    ProductController(ProductService productService) {
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
        this.productService = productService;
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    }

<<<<<<< HEAD
    // Save Product
=======
<<<<<<< HEAD
    // Get All Products
    @GetMapping("/all")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
=======
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    @PostMapping
    public Product saveProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }

    // Get All Products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    }

    // Get Product By Id
    @GetMapping("/{id}")
<<<<<<< HEAD
    public Optional<Product> getProductById(@PathVariable Long id) {
=======
<<<<<<< HEAD
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
=======
    public Product getProductById(@PathVariable Long id) {
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
        return productService.getProductById(id);
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    }

<<<<<<< HEAD
    // Update Product
    @PutMapping
    public Product updateProduct(@RequestBody Product product) {
        return productService.updateProduct(product);
=======
<<<<<<< HEAD
    // Delete Product
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product Deleted Successfully");
=======
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {
        return productService.updateProduct(id, product);
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    }
<<<<<<< HEAD
=======

    // Delete Product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product Deleted Successfully";
    }
<<<<<<< HEAD

    // Find By Category
    @GetMapping("/category/{category}")
    public List<Product> findByCategory(@PathVariable String category) {
        return productService.findByCategory(category);
    }

    // Search Product
    @GetMapping("/search")
    public List<Product> searchProduct(@RequestParam String query) {
        return productService.searchProduct(query);
    }

    // Filter Products
    @GetMapping("/filter")
    public List<Product> filterProducts(
            @RequestParam(defaultValue = "") String category,
            @RequestParam(required = false) Integer minPrice,
            @RequestParam(required = false) Integer maxPrice,
            @RequestParam(required = false) Integer minDiscount,
            @RequestParam(defaultValue = "") String sort) {

        return productService.filterProducts(
                category,
                minPrice,
                maxPrice,
                minDiscount,
                sort);
    }

    // Find By Brand
    @GetMapping("/brand/{brand}")
    public List<Product> findByBrand(@PathVariable String brand) {
        return productService.findByBrand(brand);
    }

    // Find By Color
    @GetMapping("/color/{color}")
    public List<Product> findByColor(@PathVariable String color) {
        return productService.findByColor(color);
    }

    // Find By Price Range
    @GetMapping("/price")
    public List<Product> findByPriceRange(
            @RequestParam Integer minPrice,
            @RequestParam Integer maxPrice) {

        return productService.findByPriceRange(minPrice, maxPrice);
    }

    // Find By Minimum Discount
    @GetMapping("/discount/{discount}")
    public List<Product> findByMinimumDiscount(@PathVariable Integer discount) {
        return productService.findByMinimumDiscount(discount);
    }

    // Find By Category And Brand
    @GetMapping("/category-brand")
    public List<Product> findByCategoryAndBrand(
            @RequestParam String category,
            @RequestParam String brand) {

        return productService.findByCategoryAndBrand(category, brand);
    }

=======
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
}