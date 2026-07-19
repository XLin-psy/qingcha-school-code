package com.example.product.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/info")
    public String getProductInfo() {
        return "Product Service is running on port: " + port;
    }
} 