package com.example.sentinel.fallback;

import com.example.sentinel.feign.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class UserServiceFallback implements UserService {

    @Override
    public String getUser(Long id) {
        log.warn("UserService fallback triggered for user id: {}", id);
        return "UserService fallback response for user id: " + id;
    }
}