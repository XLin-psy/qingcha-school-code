package com.example.trainingui;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 培训系统UI模块启动类
 * 主要功能：
 * 1. 启动Spring Boot应用
 * 2. 启用服务发现客户端
 * 3. 启用Feign客户端
 */
@SpringBootApplication // 标识为Spring Boot应用
@EnableDiscoveryClient // 启用服务发现功能
@EnableFeignClients // 启用Feign客户端功能
public class TrainingUiApplication {
    /**
     * 应用主入口方法
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(TrainingUiApplication.class, args);
    }
}