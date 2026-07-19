package com.example.doctor.entity;

import lombok.Data;

@Data
public class SalesLocation {
    private Long id;
    private String name;
    private String address;
    private Double longitude;
    private Double latitude;
    private String description;
}