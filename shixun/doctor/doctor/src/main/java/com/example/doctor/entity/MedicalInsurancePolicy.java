package com.example.doctor.entity;

import lombok.Data;
import java.util.Date;

@Data
public class MedicalInsurancePolicy {
    private Long id;
    private String title;
    private String content;
    private Date effectiveDate;
    private Date expiryDate;
    private Date createTime;
    private Date updateTime;
}