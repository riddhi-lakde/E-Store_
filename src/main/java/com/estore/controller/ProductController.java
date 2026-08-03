package com.estore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.*;

import com.estore.entity.Product;
import com.estore.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Save Product
    @PostMapping
    public Product saveProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }

    // Get All Products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Get Product By Id
    @GetMapping("/{id}")
    public Optional<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Update Product
    @PutMapping
    public Product updateProduct(@RequestBody Product product) {
        return productService.updateProduct(product);
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product Deleted Successfully";
    }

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

}