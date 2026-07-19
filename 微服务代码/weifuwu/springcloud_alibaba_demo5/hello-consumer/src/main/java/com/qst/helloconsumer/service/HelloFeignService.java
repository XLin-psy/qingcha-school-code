package com.qst.helloconsumer.service;

import com.qst.hellocommon.Name;
import com.qst.hellocommon.Result;
import com.qst.hellocommon.User;
import com.qst.helloconsumer.config.HelloFeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.*;

//@FeignClient(value="hello-provider-service")
@FeignClient(value="${provider.name}",configuration = HelloFeignConfig.class)
public interface HelloFeignService {

    @RequestMapping(method = RequestMethod.GET,value = "/greet/{username}")
    String sayHello(@PathVariable("username") String username);

    @GetMapping(value = "/user/testname")
    Result testName(@SpringQueryMap Name name);

    @PostMapping(value = "/user/testuser")
    Result testUser(@RequestBody User user);
}

