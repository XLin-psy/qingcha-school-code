package com.example.keshe;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.event.EventListener;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

@SpringBootApplication
@MapperScan("com.example.keshe.dao")
@EnableConfigurationProperties(com.example.keshe.util.FileUploadProperties.class) // 启用配置属性
public class KesheApplication implements WebMvcConfigurer {

    private final com.example.keshe.util.FileUploadProperties fileUploadProperties;

    // 通过构造器注入（避免字段注入循环依赖）
    public KesheApplication(com.example.keshe.util.FileUploadProperties fileUploadProperties) {
        this.fileUploadProperties = fileUploadProperties;
    }

    public static void main(String[] args) {
        SpringApplication.run(KesheApplication.class, args);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 添加路径分隔符兼容处理
        String path = fileUploadProperties.getUploadDir().endsWith("/") ?
                fileUploadProperties.getUploadDir() :
                fileUploadProperties.getUploadDir() + "/";

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + path);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void initUploadDirectory() {
        File uploadDir = new File(fileUploadProperties.getUploadDir());
        if (!uploadDir.exists() && uploadDir.mkdirs()) {
            System.out.println("上传目录创建成功: " + uploadDir.getAbsolutePath());
        }
    }
}