package com.example.trainingcore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 培训核心服务启动类
 * 主要功能：
 * 1. 启动Spring Boot应用
 * 2. 启用服务发现客户端
 */
@SpringBootApplication // 标识为Spring Boot应用
@EnableDiscoveryClient // 启用服务发现客户端
public class TrainingCoreApplication {
    /**
     * 应用主入口方法
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(TrainingCoreApplication.class, args);
    }
}