package com.yang.controller.user;

import com.yang.bean.AdoptRelationship;
import com.yang.bean.Animal;
import com.yang.bean.User;
import com.yang.controller.util.ControllerTools;
import com.yang.service.AdoptRelationshipService;
import com.yang.service.AnimalService;
import com.yang.service.UserService;
import com.yang.util.PageSupport;
import com.yang.util.PaginationTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.*;

/**
 * 作者：星河滚烫
 * 时间：2021/1/4-16:44
 *
 * 用户领养动物的处理类
 */
@Controller
public class UserAdoptPatController {
    @Autowired
    private UserService userService;
    @Autowired
    private AdoptRelationshipService adoptRelationshipService;
    @Autowired
    private AnimalService animalService;


    /**
     * @Description 去动物展示页面，该类中实现动物的分页查询
     * @param session 信息回显
     * @param model 用来存放分页查询出来的动物
     * @param currentPage 当前页面号
     * @return 转到动物列表页面
     */
    @GetMapping("toPatListPage")
    public String toPatListPage(HttpSession session, Model model,
                                @RequestParam("currentPage") Integer currentPage)
    {
        //分页支持的工具类
        PageSupport pageSupport = new PageSupport();

        ArrayList<Integer> list = PaginationTool.paginationTool(currentPage, animalService.getNumberOfAnimalsAtUntreated(),
                pageSupport, 3);
        //以下五行代码用来展示用户照片，即：将用户头像地址提供给要去的页面
//        User user = (User) session.getAttribute("loginUser");
//        User newUser = userService.getUserById(user.getUserid());
//        model.addAttribute("loginUser",newUser);
//        String filename = (String) session.getAttribute("filename");
//        model.addAttribute("fileName",filename);
        //用户信息回显
        ControllerTools.informationEcho(session,model,0);

        //分页查询出的动物
        List<Animal> animals =
                animalService.getAnimalsBySeparate(currentPage,pageSupport.getPageSize());

        int size = animals.size();
        //用来存放 动物照片的路径
        Map<Integer, String> photoFileName = new HashMap<>();
        for(int k=0;k<size;k++)
        {
            Integer id = animals.get(k).getAnimalID();
            if(animals.get(k).getPhoto()!=null)
            {
                String animalPhotoFileName = "/asserts/animalphoto/"+id+".jpg";
                photoFileName.put(id,animalPhotoFileName);
            }
        }

        model.addAttribute("animalPhotoFileName",photoFileName);
        model.addAttribute("animals",animals);
        model.addAttribute("currentPage",currentPage*pageSupport.getPageSize());
        //model.addAttribute("animalTotalCount",animalService.getNumberOfAnimalsAtUntreated());
        model.addAttribute("list",list);
        return "patlist";
    }

    /**
     * @Description 处理领养动物请求
     * @param adoptAnimalId 想要领养的动物的ID
     * @param session 拿出当前用户的id，因为领养动物时要确定是谁在领养
     * @return 返回领养成功与否
     */
    @GetMapping(value = "adoptRequest")
    public String adoptRequest(@RequestParam("adoptAnimalId") Integer adoptAnimalId,
                               HttpSession session)
    {
        User loginUser = (User) session.getAttribute("loginUser");
        Integer userid = loginUser.getUserid();

        //先判断该用户有没有已经领养过该动物，即：同一个用户对用一个动物不能发起两次领养请求
        int i = adoptRelationshipService.insertAdoptRequest(userid, adoptAnimalId);
        if(i!=0)
        {
            return "adoptSuccess";
        }
        else {
            return "adoptFail";
        }
    }


    /**
     * @Description 处理用户查看 "我的领养" 请求
     * @param model 给前端传参的容器
     * @param session 信息回显，并拿出当前用户id，去他领养的动物
     * @return 我的领养页面
     */
    @GetMapping(value = "toMyApplicationPage")
    public String toMyApplicationPage(Model model,HttpSession session)
    {
        ControllerTools.informationEcho(session,model,0);
        User user = (User) session.getAttribute("loginUser");
        Map<Integer, AdoptRelationship> adoptRelationshipMap =
                adoptRelationshipService.getAdoptRelationship(user.getUserid());
        Collection<AdoptRelationship> relationships = adoptRelationshipMap.values();
        model.addAttribute("relationships",relationships);
        return "myApplication";
    }

    /**
     * @Description 处理用户发起的 "再次申请"
     * @param animalId 领养动物编号
     * @param session 信息回显
     * @param model 传参容器
     * @return 重定向到 我的申请页面
     */
    @GetMapping("againRequest")
    public String againRequest(@RequestParam("animalId") Integer animalId,
                               HttpSession session,Model model)
    {

        User user = (User) session.getAttribute("loginUser");
        Integer userid = user.getUserid();
        ControllerTools.informationEcho(session,model,0);

        int i = adoptRelationshipService.updateAdoptRelationshipByAgainRequest(userid, animalId);
        if(i!=0)
        {
            System.out.println("再次申请成功");
        }
        else
        {
            System.out.println("再次申请失败");
        }
        return "redirect:/toMyApplicationPage";

    }

    /**
     * @Description 撤销申请
     * @param animalId 想要领养的动物
     * @param session 信息回显
     * @param model 传参的容器
     * @return
     */
    @GetMapping("applicationCanceled")
    public String applicationCanceled(@RequestParam("animalId") Integer animalId,
                               HttpSession session,Model model)
    {

        User user = (User) session.getAttribute("loginUser");
        Integer userid = user.getUserid();
        ControllerTools.informationEcho(session,model,0);

        int i = adoptRelationshipService.deleteAdoptRelationshipByApplicationCanceled(userid, animalId);
        if(i!=0)
        {
            System.out.println("撤销成功");
        }
        else
        {
            System.out.println("撤销失败");
        }
        return "redirect:/toMyApplicationPage";

    }
}
