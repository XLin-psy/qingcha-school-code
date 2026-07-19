package org.example.shiyan3;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.shiyan3.mapper")
public class Shiyan3Application {
    public static void main(String[] args) {
        SpringApplication.run(Shiyan3Application.class, args);
    }
}