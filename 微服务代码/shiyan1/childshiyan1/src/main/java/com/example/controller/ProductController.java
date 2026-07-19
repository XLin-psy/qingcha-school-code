package com.example.controller;
import com.example.entity.Product;
import com.example.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductMapper productMapper;

    @GetMapping
    public List<Product> getAllProducts() {
        return productMapper.findAll();
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        productMapper.insert(product);
        return product;
    }
}