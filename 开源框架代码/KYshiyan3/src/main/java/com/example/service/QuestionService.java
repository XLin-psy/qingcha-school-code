package com.example.service;

import com.example.entity.Question;
import com.example.mapper.QuestionMapper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class QuestionService {

    private final QuestionMapper questionMapper;

    public QuestionService(QuestionMapper questionMapper) {
        this.questionMapper = questionMapper;
    }

    // 创建问题
    public int createQuestion(Question question) {
        // 模拟获取当前登录用户的ID，这里使用固定值1
        Integer currentUserId = 1;
        question.setUserId(currentUserId);
        // 设置当前时间为createdAt
        Date currentDate = new Date();
        question.setCreatedAt(currentDate);

        return questionMapper.insert(question);
    }

    // 查询所有问题
    public List<Question> getAllQuestions() {
        return questionMapper.selectAll();
    }

    // 查询单个问题
    public Question getQuestionById(Integer id) {
        return questionMapper.selectById(id);
    }

    // 查询用户的所有问题
    public List<Question> getQuestionsByUser(Integer userId) {
        return questionMapper.selectByUserId(userId);
    }

    // 更新问题
    public int updateQuestion(Question question) {
        return questionMapper.update(question);
    }

    // 删除问题
    public int deleteQuestion(Integer id) {
        return questionMapper.deleteById(id);
    }
}