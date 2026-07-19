package com.example.doctor.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Medicine {
    private Long id;
    private String name;
    private String specification;
    private String manufacturer;
    private Double price;
    private String imageUrl;
    private String description;
    private Date createTime;
    private Date updateTime;
}