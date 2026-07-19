package org.example.shiyan2.service;

import org.example.shiyan2.entity.Product;

import java.util.List;


public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Integer id);
    void addProduct(Product product);
    void updateProduct(Product product);
    void deleteProduct(Integer id);
    List<Product> searchProducts(String keyword);
}