package com.example.demo.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * spring4 注解 @RestController
 */
@RestController
@RequestMapping("/helloController")
public class HelloController {
    // 127.0.0.1:8081/helloController/hello
    @RequestMapping("/hello")
    public String hello() {
        return "hello springboot!";
    }
}
