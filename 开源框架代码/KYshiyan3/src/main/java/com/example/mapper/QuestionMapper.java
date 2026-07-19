package com.example.mapper;

import com.example.entity.Question;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface QuestionMapper {
    @Insert("INSERT INTO question(user_id, title, content, created_at) " +
            "VALUES(#{userId}, #{title}, #{content}, #{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Question question);

    @Select("SELECT * FROM question WHERE id = #{id}")
    Question selectById(Integer id);

    @Select("SELECT * FROM question WHERE user_id = #{userId}")
    List<Question> selectByUserId(Integer userId);

    @Select("SELECT * FROM question")
    List<Question> selectAll();

    @Update("UPDATE question SET title=#{title}, content=#{content} " +
            "WHERE id=#{id}")
    int update(Question question);

    @Delete("DELETE FROM question WHERE id=#{id}")
    int deleteById(Integer id);
}