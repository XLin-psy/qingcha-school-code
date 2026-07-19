package org.example.shiyan3.service;


import org.example.shiyan3.entity.Question;

import java.util.List;

public interface QuestionService {
    Question getQuestionById(Integer id);

    List<Question> getQuestionsByUserId(Integer userId);

    List<Question> getAllQuestions();

    boolean createQuestion(Question question);

    boolean updateQuestion(Question question);

    boolean deleteQuestion(Integer id);
}