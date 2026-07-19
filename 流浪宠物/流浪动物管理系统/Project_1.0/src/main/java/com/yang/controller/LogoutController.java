package com.yang.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import javax.servlet.http.HttpSession;

/**
 * 作者：星河滚烫
 * 时间：2021/1/6-16:24
 */
@Controller
public class LogoutController {

    @GetMapping(value = "logout")
    public String logout(HttpSession session)
    {
        session.invalidate();
        return "index";
    }
}
