package com.example.doctor.service.impl;

import com.example.doctor.dto.LoginDTO;
import com.example.doctor.entity.User;
import com.example.doctor.mapper.UserMapper;
import com.example.doctor.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User authenticate(LoginDTO loginDTO) {
        User user = userMapper.findByUsername(loginDTO.getUsername());
        if (user != null && user.getPassword().equals(loginDTO.getPassword())) {
            return user;
        }
        return null;
    }
}