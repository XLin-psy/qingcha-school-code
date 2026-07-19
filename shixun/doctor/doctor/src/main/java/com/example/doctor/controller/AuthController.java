package com.example.doctor.controller;

import com.example.doctor.common.Result;
import com.example.doctor.dto.LoginDTO;
import com.example.doctor.entity.User;
import com.example.doctor.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO) {
        User user = authService.authenticate(loginDTO);
        if (user == null) {
            return Result.error(401, "用户名或密码错误");
        }
        return Result.success(user);
    }
}