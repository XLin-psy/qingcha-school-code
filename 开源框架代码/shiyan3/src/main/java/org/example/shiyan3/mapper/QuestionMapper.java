package org.example.shiyan3.mapper;

import org.apache.ibatis.annotations.*;
import org.example.shiyan3.entity.Question;

import java.util.List;

public interface QuestionMapper {
    List<Question> getQuestionsByUserId(Integer userId);

    Question getQuestionById(Integer id);

    List<Question> getAllQuestions();

    int insertQuestion(Question question);

    int updateQuestion(Question question);

    int deleteQuestion(Integer id);

    int deleteQuestionsByUserId(Integer userId);
}