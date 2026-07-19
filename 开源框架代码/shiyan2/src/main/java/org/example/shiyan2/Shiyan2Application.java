package org.example.shiyan2;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.shiyan2.dao")
public class Shiyan2Application {

    public static void main(String[] args) {
        SpringApplication.run(Shiyan2Application.class, args);
    }

}