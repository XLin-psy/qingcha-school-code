package org.example.shiyan3.service;
import org.example.shiyan3.entity.Question;
import org.example.shiyan3.mapper.QuestionMapper;
import org.example.shiyan3.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private QuestionMapper questionMapper;

    @Override
    public Question getQuestionById(Integer id) {
        return questionMapper.getQuestionById(id);
    }

    @Override
    public List<Question> getQuestionsByUserId(Integer userId) {
        return questionMapper.getQuestionsByUserId(userId);
    }

    @Override
    public List<Question> getAllQuestions() {
        return questionMapper.getAllQuestions();
    }

    @Override
    public boolean createQuestion(Question question) {
        int result = questionMapper.insertQuestion(question);
        return result > 0;
    }

    @Override
    public boolean updateQuestion(Question question) {
        int result = questionMapper.updateQuestion(question);
        return result > 0;
    }

    @Override
    public boolean deleteQuestion(Integer id) {
        int result = questionMapper.deleteQuestion(id);
        return result > 0;
    }
}