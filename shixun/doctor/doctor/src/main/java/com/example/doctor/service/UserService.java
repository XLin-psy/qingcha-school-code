package com.example.doctor.service;

import com.example.doctor.entity.User;
import java.util.List;

public interface UserService {
    void saveUser(User user);
    User findByUsername(String username);
    User findById(Long id);
    int countAllUsers();
}