package com.example.trainingcore.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * 数据库配置类
 * 主要功能：
 * 1. 启用JPA审计功能（自动填充创建时间、更新时间等字段）
 * 2. 集中管理数据库相关配置
 */
@Configuration // 标识为Spring配置类
@EnableJpaAuditing // 启用JPA审计功能
public class DatabaseConfig {
    // 该类目前为空，所有配置通过注解实现
    // 未来可在此添加数据库相关配置方法，如：
    // - 自定义JPA审计监听器
    // - 数据源配置
    // - 实体管理器工厂配置等
}