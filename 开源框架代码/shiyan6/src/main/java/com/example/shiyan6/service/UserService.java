package com.example.shiyan6.service;

import com.example.shiyan6.entity.RoleCount;
import com.example.shiyan6.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    public List<RoleCount> getRoleCounts() {
        return userMapper.countUsersByRole();
    }
}