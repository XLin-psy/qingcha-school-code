package org.example.shiyan3.controller;
import org.example.shiyan3.entity.Question;
import org.example.shiyan3.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Integer id) {
        Question question = questionService.getQuestionById(id);
        return ResponseEntity.ok(question);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Question>> getQuestionsByUserId(@PathVariable Integer userId) {
        List<Question> questions = questionService.getQuestionsByUserId(userId);
        return ResponseEntity.ok(questions);
    }

    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }

    @PostMapping
    public ResponseEntity<String> createQuestion(@RequestBody Question question) {
        boolean success = questionService.createQuestion(question);
        if (success) {
            return ResponseEntity.ok("Question created successfully");
        }
        return ResponseEntity.badRequest().body("Creation failed");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateQuestion(@PathVariable Integer id, @RequestBody Question question) {
        question.setId(id);
        boolean success = questionService.updateQuestion(question);
        if (success) {
            return ResponseEntity.ok("Question updated successfully");
        }
        return ResponseEntity.badRequest().body("Update failed");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable Integer id) {
        boolean success = questionService.deleteQuestion(id);
        if (success) {
            return ResponseEntity.ok("Question deleted successfully");
        }
        return ResponseEntity.badRequest().body("Deletion failed");
    }
}