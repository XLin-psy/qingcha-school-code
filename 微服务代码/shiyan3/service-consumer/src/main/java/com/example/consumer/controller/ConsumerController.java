package com.example.consumer.controller;

import com.example.consumer.client.ProviderFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ConsumerController {

    @Autowired
    private ProviderFeignClient providerFeignClient;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/feign-call/{name}")
    public String feignCall(@PathVariable("name") String name) {
        return providerFeignClient.hello(name);
    }

    @GetMapping("/rest-template-call/{name}")
    public String restTemplateCall(@PathVariable("name") String name) {
        return restTemplate.getForObject("http://service-provider/hello/" + name, String.class);
    }

    @GetMapping("/feign-slow-call/{name}")
    public String feignSlowCall(@PathVariable("name") String name) {
        try {
            return providerFeignClient.slowHello(name);
        } catch (Exception e) {
            return "Feign call timed out: " + e.getMessage();
        }
    }

    @GetMapping("/rest-template-slow-call/{name}")
    public String restTemplateSlowCall(@PathVariable("name") String name) {
        try {
            return restTemplate.getForObject("http://service-provider/slow-hello/" + name, String.class);
        } catch (Exception e) {
            return "RestTemplate call timed out: " + e.getMessage();
        }
    }
}