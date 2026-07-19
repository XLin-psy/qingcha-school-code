package com.example.sentinel.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/mock/user")
@Slf4j
public class MockUserController {

    @GetMapping("/{id}")
    @SentinelResource(value = "getUserById", blockHandler = "handleBlock")
    public String getUserById(@PathVariable Long id) throws InterruptedException {
        // 模拟有时会延迟
        if (id % 3 == 0) {
            TimeUnit.MILLISECONDS.sleep(300);
        }
        log.info("Get user by id: {}", id);
        return "User " + id;
    }

    public String handleBlock(@PathVariable Long id, BlockException ex) {
        log.warn("Blocked when getting user by id: {}, reason: {}", id, ex.getClass().getSimpleName());
        return "Blocked when getting user by id: " + id;
    }
}