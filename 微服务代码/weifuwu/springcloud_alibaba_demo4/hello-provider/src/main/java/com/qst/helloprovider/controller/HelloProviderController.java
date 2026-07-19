package com.qst.helloprovider.controller;

import com.qst.hellocommon.Name;
import com.qst.hellocommon.Result;
import com.qst.hellocommon.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.TimeUnit;

@RestController
public class HelloProviderController {

    // 提供服务具体方法
    /*@GetMapping(value = "/greet/{username}")
    public String greet(@PathVariable String username) {
        return "Hello," + username;
    }*/


    /**************验证LoadBalancer负载均衡器作用****************/
    // 从application.properties
    @Value("${server.port}")
    private String servicePort;

    @Value("${spring.application.name}")
    private String serviceName;

    @GetMapping(value = "/greet/{username}")
    public String greet(@PathVariable String username) {
        try {
            TimeUnit.SECONDS.sleep(60);   //睡眠60秒
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Hello," + username
                + "<br>Service Name:" + serviceName + "<br>Service Port:" + servicePort;
    }

    @GetMapping(value = "/user/testname")
    public Result testName(@SpringQueryMap Name name) {
        System.out.println("firstname:"+name.getFirstname()
                +",lastname:"+name.getLastname());

        return new Result(100,"OK");
    }

    @PostMapping(value = "/user/testuser")
    public Result testUser(@RequestBody User user) {
        System.out.println("id:"+user.getId()
                +",name:"+user.getName().getFirstname()
                +" "+user.getName().getLastname());

        return new Result(100,"OK");
    }

}


