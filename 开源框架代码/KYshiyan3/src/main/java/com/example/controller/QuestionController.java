package com.example.controller;

import com.example.entity.Question;
import com.example.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {
    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // 创建问题
    @PostMapping
    public int createQuestion(@RequestBody Question question) {
        return questionService.createQuestion(question);
    }

    // 查询所有问题
    @GetMapping
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    // 查询单个问题
    @GetMapping("/{id}")
    public Question getQuestionById(@PathVariable Integer id) {
        return questionService.getQuestionById(id);
    }

    // 查询用户的所有问题
    @GetMapping("/user/{userId}")
    public List<Question> getQuestionsByUser(@PathVariable Integer userId) {
        return questionService.getQuestionsByUser(userId);
    }

    // 更新问题
    @PutMapping("/{id}")
    public int updateQuestion(@PathVariable Integer id, @RequestBody Question question) {
        question.setId(id);
        return questionService.updateQuestion(question);
    }

    // 删除问题
    @DeleteMapping("/{id}")
    public int deleteQuestion(@PathVariable Integer id) {
        return questionService.deleteQuestion(id);
    }
}