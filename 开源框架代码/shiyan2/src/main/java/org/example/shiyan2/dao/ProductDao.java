package org.example.shiyan2.dao;


import org.apache.ibatis.annotations.Mapper;
import org.example.shiyan2.entity.Product;

import java.util.List;

@Mapper
public interface ProductDao {
    List<Product> getAllProducts();
    Product getProductById(Integer id);
    void addProduct(Product product);
    void updateProduct(Product product);
    void deleteProduct(Integer id);
    List<Product> searchProducts(String keyword);}