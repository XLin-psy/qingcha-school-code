package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication
@MapperScan("com.example.mapper")
public class KYshiyan3Application {
    public static void main(String[] args) {
        SpringApplication.run(KYshiyan3Application.class, args);
    }
}