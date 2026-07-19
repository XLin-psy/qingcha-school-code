package com.qst;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
@MapperScan(basePackages = {"com.qst.mapper"})
public class Medical20250901Application {
    public static void main(String[] args) {
        SpringApplication.run(Medical20250901Application.class, args);
    }

}
