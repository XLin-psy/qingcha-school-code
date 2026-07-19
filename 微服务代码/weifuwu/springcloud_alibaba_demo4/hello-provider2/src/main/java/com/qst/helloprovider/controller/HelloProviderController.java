package com.qst.helloprovider.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloProviderController {

    // 提供服务具体方法
    /*@GetMapping(value = "/greet/{username}")
    public String greet(@PathVariable String username) {
        return "Hello," + username;
    }
*/

    /**************验证LoadBalancer负载均衡器作用****************/
    // 从application.properties
    @Value("${server.port}")
    private String servicePort;

    @Value("${spring.application.name}")
    private String serviceName;

    @GetMapping(value = "/greet/{username}")
    public String greet(@PathVariable String username) {
        /*try {
            TimeUnit.SECONDS.sleep(60);   //睡眠60秒
        } catch (Exception e) {
            e.printStackTrace();
        }*/
        return "Hello," + username
                + "<br>Service Name:" + serviceName + "<br>Service Port:" + servicePort;
    }

}


