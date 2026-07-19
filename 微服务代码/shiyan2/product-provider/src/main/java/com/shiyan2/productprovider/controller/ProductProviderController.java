package com.shiyan2.productprovider.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductProviderController {
    @Value("{server.port}")
    private String port; // 确保此处无拼写错误

    @GetMapping("/product/{id}")
    public String getProduct(@PathVariable String id) {
        return "商品ID:" + id + "，服务端口:" + port;
    }
}