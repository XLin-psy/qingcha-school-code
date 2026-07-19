package com.shiyan2.helloprovider.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloProviderController {

    // 提供服务具体方法
    @GetMapping(value = "/greet/{username}")
    public String greet(@PathVariable String username) {
        return "Hello," + username;
    }


    /**************验证LoadBalancer负载均衡器作用****************/
    // 从application.properties
    /*@Value("${server.port}")
    private String servicePort;

    @Value("${spring.application.name}")
    private String serviceName;

    @GetMapping(value = "/greet/{username}")
    public String greet(@PathVariable String username) {
        return "Hello," + username
               +"<br>Service Name:" + serviceName+"<br>Service Port:"+servicePort;
    }*/

}


