package com.shiyan2.helloconsumer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import javax.annotation.Resource;

@RestController
public class ProductConsumerController {

    @Resource
    private RestTemplate restTemplate; // 确保已注入负载均衡的RestTemplate

    @GetMapping("/product/{id}")
    public String getProduct(@PathVariable String id) {
        // 使用服务名调用商品服务（无需硬编码IP和端口）
        String url = "http://product-provider-service/product/" + id;
        return restTemplate.getForObject(url, String.class);
    }
}