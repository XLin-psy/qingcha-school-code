package com.example.order.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/product-info")
    public String getProductInfo() {
        // 使用服务名进行调用，LoadBalancer会自动进行负载均衡
        return restTemplate.getForObject("http://product-service/product/api/info", String.class);
    }
} 