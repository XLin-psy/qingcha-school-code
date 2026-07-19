package com.example.trainingcore.domain;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 培训课程实体类
 * 对应数据库中的培训课程表
 */
@Data // Lombok注解，自动生成getter/setter等方法
@Entity // 标识为JPA实体类
public class TrainingCourse {
    /**
     * 主键ID
     * 自增策略
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    /**
     * 技能名称
     */
    private String skillName;
    
    /**
     * 课程内容
     */
    private String content;
    
    /**
     * 开始时间
     * 使用ISO格式(yyyy-MM-dd'T'HH:mm)
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime startTime;
    
    /**
     * 结束时间 
     * 使用ISO格式(yyyy-MM-dd'T'HH:mm)
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime endTime;

    /**
     * 创建时间
     * 不可为空且创建后不可修改
     * 默认值为当前时间
     */
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime = LocalDateTime.now();
}