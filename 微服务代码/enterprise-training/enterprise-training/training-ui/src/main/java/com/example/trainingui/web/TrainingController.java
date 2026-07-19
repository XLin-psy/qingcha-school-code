package com.example.trainingui.web;

import com.example.trainingcore.domain.TrainingCourse;
import com.example.trainingui.client.TrainingClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 培训课程控制器
 * 处理所有与培训课程相关的HTTP请求
 */
@Controller
@RequestMapping("/training")
public class TrainingController {

    private final TrainingClient trainingClient;

    /**
     * 构造函数注入TrainingClient
     * @param trainingClient 培训课程客户端
     */
    public TrainingController(TrainingClient trainingClient) {
        this.trainingClient = trainingClient;
    }

    /**
     * 获取所有课程列表
     * @param model 视图模型
     * @return 课程列表视图
     */
    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", trainingClient.getAll());
        return "training/list";
    }

    /**
     * 根据关键词搜索课程
     * @param keyword 搜索关键词
     * @param model 视图模型
     * @return 课程列表视图(带搜索结果)
     */
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        model.addAttribute("courses", trainingClient.search(keyword));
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

    /**
     * 显示课程详情页面
     * @param id 课程ID
     * @param model 视图模型
     * @return 课程详情视图
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("course", trainingClient.getById(id));
        return "training/detail";
    }

    /**
     * 删除指定课程
     * @param id 课程ID
     * @return 重定向到课程列表
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        trainingClient.delete(id);
        return "redirect:/training";
    }
}