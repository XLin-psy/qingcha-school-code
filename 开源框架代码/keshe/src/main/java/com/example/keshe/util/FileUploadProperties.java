package com.example.keshe.util;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 1. 文件上传配置属性类（核心功能）
 * 作用：将application.properties中的文件上传配置，自动绑定到JavaBean属性
 * 场景：统一管理文件上传相关的配置参数（如存储路径、大小限制等）
 * 依赖：需在Spring Boot主类添加@EnableConfigurationProperties(FileUploadProperties.class)
 */
@ConfigurationProperties(prefix = "file") // 2. 配置前缀：绑定所有以`file.`开头的配置项
public class FileUploadProperties {

    /**
     * 3. 文件上传目录（必填配置）
     * 对应配置项：file.upload-dir
     * 示例：
     * - Windows: file.upload-dir=D:/keshe_uploads/
     * - Linux/Mac: file.upload-dir=/var/lib/keshe_uploads/
     * 注意：路径需以斜杠结尾，支持${user.home}等占位符
     */
    private String uploadDir;

    // ======================= 【Spring Bean标准访问方法】 =======================

    /**
     * 4. 获取上传目录（供其他组件注入使用）
     * 自动绑定逻辑：
     * Spring Boot在启动时，会通过setUploadDir()方法，
     * 将配置文件中的file.upload-dir值注入到此属性
     */
    public String getUploadDir() {
        return uploadDir;
    }

    /**
     * 5. 设置上传目录（Spring反射调用，无需手动调用）
     * 约定：必须提供setter方法，否则@ConfigurationProperties无法绑定
     * 注意：方法名需符合Java Bean规范（set+属性名首字母大写）
     */
    public void setUploadDir(String uploadDir) {
        this.uploadDir = uploadDir;
    }
}