package com.example.provider.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable("name") String name) {
        return "Hello " + name + " from provider!";
    }

    @GetMapping("/slow-hello/{name}")
    public String slowHello(@PathVariable("name") String name) throws InterruptedException {
        // 模拟响应缓慢，睡眠 6 秒
        Thread.sleep(6000);
        return "Hello " + name + " from provider after a long wait!";
    }
}