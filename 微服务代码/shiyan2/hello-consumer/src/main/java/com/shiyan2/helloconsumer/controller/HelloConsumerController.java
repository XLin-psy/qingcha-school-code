package com.shiyan2.helloconsumer.controller;

import com.shiyan2.helloconsumer.service.HelloFeignService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
@RestController
public class HelloConsumerController {
    @Resource
    private HelloFeignService helloFeignService;

    @Resource
    private RestTemplate restTemplate; // 注入RestTemplate

    // Feign调用方式
    @GetMapping("/feign/{username}")
    public String feignHello(@PathVariable String username) {
        return helloFeignService.sayHello(username);
    }

    // RestTemplate调用方式
    @GetMapping("/rest/{username}")
    public String restHello(@PathVariable String username) {
        // 直接使用服务名调用（需配合@LoadBalanced）
        String url = "http://hello-provider-service/greet/" + username;
        return restTemplate.getForObject(url, String.class);
    }
}

