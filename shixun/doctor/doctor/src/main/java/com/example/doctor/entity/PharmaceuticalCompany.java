package com.example.doctor.entity;

import lombok.Data;
import java.util.Date;

@Data
public class PharmaceuticalCompany {
    private Long id;
    private String name;
    private String address;
    private String contact;
    private String phone;
    private Date createTime;
    private Date updateTime;
}