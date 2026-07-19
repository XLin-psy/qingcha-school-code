package com.example.trainingcore.web;

import com.example.trainingcore.domain.TrainingCourse;
import com.example.trainingcore.repository.TrainingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * 培训课程API控制器
 * 提供培训课程的RESTful API接口
 */
@RestController
@RequestMapping("/api/training")
@RequiredArgsConstructor
public class TrainingController {
    private final TrainingRepository repository;

    /**
     * 根据关键词搜索课程
     * @param keyword 搜索关键词
     * @return 包含课程列表的响应实体
     */
    @GetMapping("/search")
    public ResponseEntity<List<TrainingCourse>> search(@RequestParam String keyword) {
        return ResponseEntity.ok(repository.findBySkillNameContaining(keyword));
    }

    /**
     * 获取所有课程列表
     * @return 包含所有课程的响应实体
     */
    @GetMapping
    public ResponseEntity<List<TrainingCourse>> getAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    /**
     * 根据ID获取单个课程详情
     * @param id 课程ID
     * @return 包含课程详情的响应实体
     * @throws NoSuchElementException 当课程不存在时抛出异常
     */
    @GetMapping("/{id}")
    public ResponseEntity<TrainingCourse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Course not found")));
    }

    /**
     * 创建新课程
     * @param course 课程对象
     * @return 包含创建后课程的响应实体
     */
    @PostMapping
    public ResponseEntity<TrainingCourse> create(@RequestBody TrainingCourse course) {
        return ResponseEntity.ok(repository.save(course));
    }

    /**
     * 更新指定ID的课程
     * @param id 课程ID
     * @param course 更新后的课程对象
     * @return 包含更新后课程的响应实体
     */
    @PutMapping("/{id}")
    public ResponseEntity<TrainingCourse> update(@PathVariable Long id, @RequestBody TrainingCourse course) {
        course.setId(id);
        return ResponseEntity.ok(repository.save(course));
    }

    /**
     * 删除指定ID的课程
     * @param id 课程ID
     * @return 空内容的响应实体(204状态码)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}