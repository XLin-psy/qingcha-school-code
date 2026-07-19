package com.example.doctor.entity;

import lombok.Data;
import java.util.Date;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String role; // ADMIN, DOCTOR, PHARMACIST
    private String status;
    private Date createTime;
    private Date updateTime;
}