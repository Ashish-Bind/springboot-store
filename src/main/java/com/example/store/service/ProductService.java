package com.example.store.service;

import com.example.store.model.Product;
import com.example.store.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    // constructor based dependency injection
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    // Create Method
    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    // Get all
    public List<Product> getProducts(){
        return productRepository.findAll();
    }

    // Read one
    public Product getProductById(Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // update one
    public Product updateProductById(Long id, Product updatedProduct){
        Product existingProduct = getProductById(id);

        existingProduct.setName(updatedProduct.getName());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setQuantity(updatedProduct.getQuantity());

        return productRepository.save(existingProduct);
    }

    // Delete one
    public void deleteProduct(Long id){
        Product foundProduct = getProductById(id);
        productRepository.delete(foundProduct);
    }
}
