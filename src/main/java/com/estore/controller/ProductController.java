package com.estore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.estore.exception.ProductException;
import com.estore.request.AddProductRequest;
import com.estore.request.UpdateProductRequest;
import com.estore.response.ProductResponse;
import com.estore.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // =======================
    // Add Product
    // =======================

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponse> saveProduct(
            @RequestBody AddProductRequest request)
            throws ProductException {

        ProductResponse response = productService.saveProduct(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // =======================
    // Get All Products
    // =======================

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {

        List<ProductResponse> response = productService.getAllProducts();

        return ResponseEntity.ok(response);
    }

    // =======================
    // Get Product By Id
    // =======================

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(
            @PathVariable Long id)
            throws ProductException {

        ProductResponse response = productService.getProductById(id);

        return ResponseEntity.ok(response);
    }

    // =======================
    // Update Product
    // =======================

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @RequestBody UpdateProductRequest request)
            throws ProductException {

        ProductResponse response =
                productService.updateProduct(id, request);

        return ResponseEntity.ok(response);
    }

    // =======================
    // Delete Product
    // =======================

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id)
            throws ProductException {

        productService.deleteProduct(id);

        return ResponseEntity.ok("Product deleted successfully.");
    }

    // =======================
    // Find By Category
    // =======================

    @GetMapping("/category/{category}")
    public ResponseEntity<List<ProductResponse>> findByCategory(
            @PathVariable String category) {

        return ResponseEntity.ok(
                productService.findByCategory(category));
    }

    // =======================
    // Search Product
    // =======================

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchProduct(
            @RequestParam String query) {

        return ResponseEntity.ok(
                productService.searchProduct(query));
    }

    // =======================
    // Filter Products
    // =======================

    @GetMapping("/filter")
    public ResponseEntity<List<ProductResponse>> filterProducts(

            @RequestParam(defaultValue = "") String category,

            @RequestParam(required = false) Integer minPrice,

            @RequestParam(required = false) Integer maxPrice,

            @RequestParam(required = false) Integer minDiscount,

            @RequestParam(defaultValue = "") String sort) {

        return ResponseEntity.ok(

                productService.filterProducts(
                        category,
                        minPrice,
                        maxPrice,
                        minDiscount,
                        sort));
    }

    // =======================
    // Find By Brand
    // =======================

    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<ProductResponse>> findByBrand(
            @PathVariable String brand) {

        return ResponseEntity.ok(
                productService.findByBrand(brand));
    }

    // =======================
    // Find By Color
    // =======================

    @GetMapping("/color/{color}")
    public ResponseEntity<List<ProductResponse>> findByColor(
            @PathVariable String color) {

        return ResponseEntity.ok(
                productService.findByColor(color));
    }

    // =======================
    // Find By Price Range
    // =======================

    @GetMapping("/price")
    public ResponseEntity<List<ProductResponse>> findByPriceRange(

            @RequestParam Integer minPrice,

            @RequestParam Integer maxPrice) {

        return ResponseEntity.ok(

                productService.findByPriceRange(
                        minPrice,
                        maxPrice));
    }

    // =======================
    // Find By Discount
    // =======================

    @GetMapping("/discount/{discount}")
    public ResponseEntity<List<ProductResponse>> findByMinimumDiscount(
            @PathVariable Integer discount) {

        return ResponseEntity.ok(

                productService.findByMinimumDiscount(
                        discount));
    }

    // =======================
    // Find By Category And Brand
    // =======================

    @GetMapping("/category-brand")
    public ResponseEntity<List<ProductResponse>>
            findByCategoryAndBrand(

                    @RequestParam String category,

                    @RequestParam String brand) {

        return ResponseEntity.ok(

                productService.findByCategoryAndBrand(
                        category,
                        brand));
    }
}