<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
=======
package com.estore.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.estore.entity.Product;
import com.estore.repository.ProductRepository;
import com.estore.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Iterable<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Integer id) {
        return productRepository.findById(Long.valueOf(id)).orElse(null);
    }

    @Override
    public void deleteProduct(Integer id) {
        productRepository.deleteById(Long.valueOf(id));
    }
}
>>>>>>> c3f048b Added ProductController
