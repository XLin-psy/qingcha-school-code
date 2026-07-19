package com.example.doctor.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.example.doctor.mapper")
public class MyBatisConfig {
}