package com.yang.controller.admin;

import com.yang.bean.Admin;
import com.yang.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;

/**
 * 作者：星河滚烫
 * 时间：2021/1/8-8:52
 * 管理员的登录处理类
 */
@Controller
public class AdminLoginController {
    @Autowired
    private AdminService adminService;

    /**
     * @Description 转去到管理员登录页面
     * @return 管理员登录页面页面
     */
    @GetMapping(value = "toAdminLoginPage")
    public String toAdminLoginPage()
    {
        return "adminLogin";
    }

    /**
     * @Description 处理管理员登录请求
     * @param adminAccount 管理员账号
     * @param adminPassword 密码
     * @param model 将管理员信息放在model中返回给前端显示
     * @param session 用来判断登录状态的
     * @return 登录成功则返回到 管理员页面 失败则返回到登录首页
     */
    @RequestMapping(value = "adminLogin")
    public String adminLogin(String adminAccount, String adminPassword,
                             Model model, HttpSession session)
    {
        //根据管理员填写的 账号 密码 去数据库中查询该管理员
        Admin admin = adminService.getAdminByAccountAndPassword(adminAccount, adminPassword);
        if(admin!=null)
        {
            model.addAttribute("admin",admin);
            session.setAttribute("loginAdmin",admin);
            return "adminPage";
        }
        else {
            model.addAttribute("msg","账号或密码错误");
            System.out.println("登录失败");
            return "adminLogin";
        }
    }


}
