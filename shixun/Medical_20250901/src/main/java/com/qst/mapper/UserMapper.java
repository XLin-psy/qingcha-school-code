package com.qst.mapper;

import com.qst.pojo.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserMapper {


    List<User> getUserList();
    User getUserByNameAndPwd(String uname, String pwd) ;
    void
}


