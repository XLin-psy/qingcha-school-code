package org.example.shiyan3.mapper;

import org.apache.ibatis.annotations.*;
import org.example.shiyan3.entity.User;

import java.util.List;

@Mapper
public interface UserMapper {
    User getUserById(Integer id);

    User getUserByUsername(String username);

    List<User> getAllUsers();

    int insertUser(User user);

    int updateUser(User user);

    int deleteUser(Integer id);

    // 用于关联查询
    User getUserWithAssociations(Integer id);
}