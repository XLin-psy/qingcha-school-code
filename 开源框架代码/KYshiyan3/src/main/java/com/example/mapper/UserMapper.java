package com.example.mapper;

import com.example.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    // 基本CRUD
    @Insert("INSERT INTO user(username, password, email, created_at) " +
            "VALUES(#{username}, #{password}, #{email}, #{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertUser(User user);

    @Select("SELECT * FROM user WHERE id = #{id}")
    User selectById(Integer id);

    @Select("SELECT * FROM user")
    List<User> selectAll();

    @Update("UPDATE user SET username=#{username}, password=#{password}, " +
            "email=#{email} WHERE id=#{id}")
    int updateUser(User user);

    @Delete("DELETE FROM user WHERE id=#{id}")
    int deleteById(Integer id);

    // 关联查询
    @Select("SELECT * FROM user WHERE id = #{id}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "userProfile", column = "id",
                    one = @One(select = "com.example.mapper.UserProfileMapper.selectByUserId")),
            @Result(property = "questions", column = "id",
                    many = @Many(select = "com.example.mapper.QuestionMapper.selectByUserId"))
    })
    User selectUserWithAssociations(Integer id);
}