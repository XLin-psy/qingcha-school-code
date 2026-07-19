// TrainingController.java（完整修改后）
package com.example.trainingui.web;

import com.example.trainingcore.domain.TrainingCourse;
import com.example.trainingui.client.TrainingClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/training")
@RequiredArgsConstructor
public class TrainingController {
    private final TrainingClient trainingClient;

    // 新增搜索处理方法
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        model.addAttribute("courses", trainingClient.search(keyword));
        return "training/list";
    }

    // 以下是原有方法保持不变
    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", trainingClient.getAll());
        return "training/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("course", new TrainingCourse());
        return "training/add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute TrainingCourse course) {
        if (course.getId() == null) {
            trainingClient.create(course);
        } else {
            trainingClient.update(course.getId(), course);
        }
        return "redirect:/training";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", trainingClient.getById(id));
        return "training/edit";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        trainingClient.delete(id);
        return "redirect:/training";
    }
}