package com.example.trainingui.client;

import com.example.trainingcore.domain.TrainingCourse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 培训课程Feign客户端接口
 * 用于与training-core微服务进行通信
 */
@FeignClient(name = "training-core") // 指定服务名称
public interface TrainingClient {

    /**
     * 根据关键词搜索课程
     * @param keyword 搜索关键词
     * @return 匹配的课程列表
     */
    @GetMapping("/api/training/search")
    List<TrainingCourse> search(@RequestParam("keyword") String keyword);

    /**
     * 获取所有课程列表
     * @return 所有课程列表
     */
    @GetMapping("/api/training")
    List<TrainingCourse> getAll();

    /**
     * 根据ID获取单个课程
     * @param id 课程ID
     * @return 课程详情
     */
    @GetMapping("/api/training/{id}")
    TrainingCourse getById(@PathVariable Long id);

    /**
     * 创建新课程
     * @param course 课程对象
     * @return 创建后的课程
     */
    @PostMapping("/api/training")
    TrainingCourse create(@RequestBody TrainingCourse course);

    /**
     * 更新课程
     * @param id 课程ID
     * @param course 更新后的课程对象
     * @return 更新后的课程
     */
    @PutMapping("/api/training/{id}")
    TrainingCourse update(@PathVariable Long id, @RequestBody TrainingCourse course);

    /**
     * 删除课程
     * @param id 课程ID
     */
    @DeleteMapping("/api/training/{id}")
    void delete(@PathVariable Long id);
}