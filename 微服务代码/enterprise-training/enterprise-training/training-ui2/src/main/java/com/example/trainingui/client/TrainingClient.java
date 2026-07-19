// TrainingClient.java（完整修改后）
package com.example.trainingui.client;

import com.example.trainingcore.domain.TrainingCourse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "training-core")
public interface TrainingClient {

    // 新增搜索方法
    @GetMapping("/api/training/search")
    List<TrainingCourse> search(@RequestParam("keyword") String keyword);

    // 原有方法保持不变
    @GetMapping("/api/training")
    List<TrainingCourse> getAll();

    @GetMapping("/api/training/{id}")
    TrainingCourse getById(@PathVariable Long id);

    @PostMapping("/api/training")
    TrainingCourse create(@RequestBody TrainingCourse course);

    @PutMapping("/api/training/{id}")
    TrainingCourse update(@PathVariable Long id, @RequestBody TrainingCourse course);

    @DeleteMapping("/api/training/{id}")
    void delete(@PathVariable Long id);
}