package com.shiyan2.helloconsumer.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(value="hello-provider-service")
public interface HelloFeignService {

    @RequestMapping(method = RequestMethod.GET,value = "/greet/{username}")
    String sayHello(@PathVariable("username") String username);

}

