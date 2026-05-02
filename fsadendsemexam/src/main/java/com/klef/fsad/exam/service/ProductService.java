package com.klef.fsad.exam.service;

import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Product;
import com.klef.fsad.exam.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor Injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Insert Product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Update Product using ID
    public Product updateProduct(int id, Product product) {

    	Product existingProduct = productRepository.findById((long) id).orElse(null);

        if (existingProduct != null) {

            existingProduct.setName(product.getName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setStatus(product.getStatus());
            existingProduct.setDate(product.getDate());

            return productRepository.save(existingProduct);
        }

        return null;
    }
}