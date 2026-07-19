package com.example.trainingcore.repository;

import com.example.trainingcore.domain.TrainingCourse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * 培训课程数据访问接口
 * 继承JpaRepository提供基础CRUD操作
 */
public interface TrainingRepository extends JpaRepository<TrainingCourse, Long> {
    
    /**
     * 根据技能名称模糊查询课程
     * @param keyword 搜索关键词
     * @return 匹配的课程列表
     */
    List<TrainingCourse> findBySkillNameContaining(String keyword);
}