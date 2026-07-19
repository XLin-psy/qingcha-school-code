package com.example.doctor.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Doctor {
    private Long id;
    private String name;
    private String department;
    private String title;
    private String specialty;
    private String introduction;
    private String imageUrl;
    private Date createTime;
    private Date updateTime;
}