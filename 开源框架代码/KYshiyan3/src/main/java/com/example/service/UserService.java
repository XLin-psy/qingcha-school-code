package com.example.service;

import com.example.entity.User;
import com.example.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserMapper userMapper;
    private Integer id;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    // 创建用户
    public int createUser(User user) {
        return userMapper.insertUser(user);
    }

    // 查询所有用户
    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }

    // 查询单个用户（带关联数据）
    public User getUserById(Integer id) {
        return userMapper.selectUserWithAssociations(id);
    }

    // 更新用户
    public int updateUser(User user) {
        user.setId(id);
        return userMapper.updateUser(user);
    }

    // 删除用户
    public int deleteUser(Integer id) {
        return userMapper.deleteById(id);
    }
}