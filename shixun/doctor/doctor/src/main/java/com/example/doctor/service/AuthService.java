package com.example.doctor.service;

import com.example.doctor.dto.LoginDTO;
import com.example.doctor.entity.User;

public interface AuthService {
    User authenticate(LoginDTO loginDTO);
}