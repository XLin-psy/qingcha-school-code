package com.yang.controller.admin;

import com.yang.bean.Admin;
import com.yang.bean.AdoptRelationship;
import com.yang.bean.Notice;
import com.yang.bean.User;
import com.yang.controller.util.ControllerTools;
import com.yang.service.AdminService;
import com.yang.service.AdoptRelationshipService;
import com.yang.service.NoticeService;
import com.yang.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 作者：星河滚烫
 * 时间：2021/1/14-20:30
 * 管理员管理用户的类
 */
@Controller
public class AdminManageUserController {
    @Autowired
    private NoticeService noticeService;
    @Autowired
    private AdoptRelationshipService adoptRelationshipService;
    @Autowired
    private AdminService adminService;
    @Autowired
    private UserService userService;

    /**
     * @Description 转发到 管理用户页面
     * @param session 用来信息回显
     * @param model 给前端传参的容器
     * @return 管理用户页面
     */
    @GetMapping("toMangeUserPage")
    public String toMangeUserPage(HttpSession session, Model model)
    {

        ControllerTools.informationEcho(session,model,1);

        List<User> allUser = userService.getAllUser();
        model.addAttribute("allUser",allUser);
        return "manageUserPage";
    }

//    @GetMapping("deleteUser")
//    public String deleteUser(@RequestParam("UserId") Integer userid,Model model)
//    {
//
//        List<AdoptRelationship> relationships = adoptRelationshipService.getAdoptRelationshipByUserId(userid);
//        List<Notice> notices = noticeService.getNoticeByUserId(userid);
//        System.out.println("\\\\\\"+relationships.size());
//        System.out.println(notices.size());
//
//        if(relationships.size()==0&&notices.size()==0)
//        {
//            int i = userService.deleteUserById(userid);
//            if(i!=0)
//            {
//                model.addAttribute("msg","删除用户成功");
//            }
//            else {
//                model.addAttribute("msg","删除用户失败");
//            }
//        }
//        else{
//            model.addAttribute("msg","不能删除该用户，因为该用户领养了动物或发布了动物丢失信息");
//        }
//        return "redirect:/toMangeUserPage";
//    }

}
