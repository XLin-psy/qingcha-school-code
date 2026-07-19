package com.yang.controller.user;

import com.yang.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2020/12/31-18:29
 */
@Controller
public class UserRegisterController {

    @Autowired
    private UserService userService;
    /**
     * 转到注册页面
     * @return
     */
    @GetMapping(value = "toRegisterPage")
    public String toRegisterPage()
    {
        return "register";
    }

    /**
     * 处理注册，将用户的注册信息写入数据库
     * @param account 账号
     * @param username 用户名
     * @param password_01 密码
     * @return
     */
//    @ResponseBody
    @PostMapping(value = "register")
    public String UserRegister(String account, String username,
                               String password_01,Map<String,Object> map)
    {
        System.out.println(account);
        System.out.println(username);
        System.out.println(password_01);
        int i=0;
        i = userService.UserRegister(account, username, password_01);
        if(i==1)
        {
            map.put("reg_msg","注册成功");
            return "register";
        }
        else {
            return "register";
        }
    }

    @ResponseBody
    @PostMapping(value = "checkAccount")
    public List<Map<String,Object>> checkAccount(String account)
    {
        System.out.println(account);
        Map<String,Object> accountMsg = new HashMap<>();
        List<Map<String,Object>> accountList = new ArrayList<>();
        accountList.add(accountMsg);
        int userId = userService.getUserByAccount(account);
        //表示此账号可以注册
        if(userId==0)
        {
            accountMsg.put("account_msg","账号合法");
        }
        else {
            //表示此账号已注册
            accountMsg.put("account_msg","账号非法");
        }
        return accountList;
    }

    @GetMapping(value = "returnLogin")
    public String returnLogin()
    {
        return "index";
    }
}
