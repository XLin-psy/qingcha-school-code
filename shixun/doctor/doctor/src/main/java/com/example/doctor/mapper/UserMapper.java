package com.example.doctor.mapper;

import com.example.doctor.entity.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {
    @Insert("INSERT INTO user(username, password, role, create_time) " +
            "VALUES(#{username}, #{password}, #{role}, #{createTime})")
    void insert(User user);

    @Update("UPDATE user SET username=#{username}, password=#{password}, " +
            "role=#{role}, update_time=#{updateTime} WHERE id=#{id}")
    void update(User user);

    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);

    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(Long id);

    @Select("SELECT COUNT(*) FROM user")
    int countAll();
}