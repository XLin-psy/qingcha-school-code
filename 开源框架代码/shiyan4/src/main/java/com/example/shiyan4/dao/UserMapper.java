package com.example.shiyan4.dao;

import com.example.shiyan4.entity.User;
import java.util.List;

public interface UserMapper {
    int insertUser(User user);
    User selectUserById(Integer id);
    List<User> selectAllUsers();
    int updateUser(User user);
    int deleteUserById(Integer id);
}