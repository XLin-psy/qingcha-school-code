package com.example.shiyan6.controller;

import com.example.shiyan6.entity.RoleCount;
import com.example.shiyan6.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/roleCounts")
    public List<RoleCount> getRoleCounts() {
        return userService.getRoleCounts();
    }
}