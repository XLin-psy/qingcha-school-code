package com.example.sentinel.feign;

import com.example.sentinel.fallback.UserServiceFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service", url = "http://localhost:8081", fallback = UserServiceFallback.class)
public interface UserService {

    @GetMapping("/user/{id}")
    String getUser(@PathVariable("id") Long id);
}