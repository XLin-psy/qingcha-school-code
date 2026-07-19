package com.qst.service;

import com.qst.mapper.UserMapper;
import com.qst.pojo.Result;
import com.qst.pojo.User;
import main.java.com.qst.exception.MyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class UserService {
   @Autowired
    private UserMapper userMapper;

    public List<User> getUserList() {
        return userMapper.getUserList();
    }
    public Result Login (String uname, String pwd){
        //1.非空校验

        if (!StringUtils.hasText(uname)){
            return  Result.fail("用户名不能为空");
        }
        if (!StringUtils.hasText(pwd)){
            return  Result.fail("密码不能为空");
        }
        //2.查询用户信息
        User  user = UserMapper.getUserByNameAndPwd(uname,pwd);
        if (user == null){//用户名或密码错误
            return  Result.fail("用户名或密码错误");
        }
        //3.登录成功返回信息
        return  Result.ok("登录成功",user);
    }
@Transactional(rollbackFor = {Exception.class})
    public Result delBatch(Integer[] ids) {
        if (ids.length==0){
            Result.fail("请选择要删除的记录");
        }try {
            userMapper.delBatch(ids);
        }catch (Exception e){
           throw new MyException(e.getMessage());
        }
}}
