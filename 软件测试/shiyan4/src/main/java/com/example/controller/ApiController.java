package com.example.controller;

import com.example.model.Course;
import com.example.service.CourseService;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {
    @Autowired
    private UserService userService;
    
    @Autowired
    private CourseService courseService;

    @PostMapping("/register")
    public Map<String, Object> register(
            @RequestParam String username,
            @RequestParam String password) {
        boolean success = userService.register(username, password);
        return Map.of(
            "success", success,
            "message", success ? "注册成功" : "用户名已存在"
        );
    }

    @PostMapping("/login")
    public Map<String, Object> login(
            @RequestParam String username,
            @RequestParam String password) {
        boolean success = userService.login(username, password);
        return Map.of(
            "success", success,
            "message", success ? "登录成功" : "用户名或密码错误"
        );
    }

    @GetMapping("/courses")
    public Map<String, Object> getAllCourses() {
        return Map.of(
            "success", true,
            "data", courseService.getAllCourses()
        );
    }

    @PostMapping("/courses")
    public Map<String, Object> addCourse(
            @RequestParam String name,
            @RequestParam String description) {
        Course course = courseService.addCourse(name, description);
        return Map.of(
            "success", course != null,
            "data", course
        );
    }

    @PutMapping("/courses/{id}")
    public Map<String, Object> updateCourse(
            @PathVariable int id,
            @RequestParam String name,
            @RequestParam String description) {
        Course course = courseService.updateCourse(id, name, description);
        return Map.of(
            "success", course != null,
            "data", course
        );
    }

    @DeleteMapping("/courses/{id}")
    public Map<String, Object> deleteCourse(@PathVariable int id) {
        boolean success = courseService.deleteCourse(id);
        return Map.of(
            "success", success,
            "message", success ? "删除成功" : "课程不存在"
        );
    }
}