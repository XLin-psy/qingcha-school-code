package com.yang.controller.util;

import com.yang.bean.Admin;
import com.yang.bean.User;
import com.yang.service.AdminService;
import com.yang.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.ui.Model;

import javax.servlet.http.HttpSession;

/**
 * @Author 星河滚烫
 * @Date 2021/1/17 16:04
 * @Description 工具类，代码复用
 */
@Component
public class ControllerTools {
    private static UserService userService;
    private static AdminService adminService;
    /**
     * @Description 对静态变量的注入要使用setter方法进行注入，并且在该类上标注 @Component
     * @param userService
     * @return
     */
    @Autowired
    public  void setUserService(UserService userService)
    {
        ControllerTools.userService = userService;
    }
    @Autowired
    public  void setAdminService(AdminService adminService)
    {
        ControllerTools.adminService = adminService;
    }

    /**
     * @Description 用来信息回显
     * @param session
     * @param model
     * @param flag 区别 管理员和用户
     * @return
     */
    public static void informationEcho(HttpSession session, Model model,Integer flag)
    {

        if (flag == 1)
        {
            //管理员
            Admin loginAdmin = (Admin) session.getAttribute("loginAdmin");
            Admin admin = adminService.getAdminById(loginAdmin.getAdminId());
            model.addAttribute("admin", admin);
        }
        else
        {
            //普通用户
            User user = (User) session.getAttribute("loginUser");
            System.out.println("============="+user);
            User newUser = userService.getUserById(user.getUserid());
            model.addAttribute("loginUser",newUser);
            String filename = (String) session.getAttribute("filename");
            model.addAttribute("fileName",filename);
        }
    }
}
