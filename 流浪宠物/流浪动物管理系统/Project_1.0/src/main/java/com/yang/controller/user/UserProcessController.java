package com.yang.controller.user;

import com.yang.bean.*;
import com.yang.controller.util.ControllerTools;
import com.yang.service.*;
import com.yang.util.PageSupport;
import com.yang.util.PaginationTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

/**
 * 作者：星河滚烫
 * 时间：2021/1/11 9:50
 * 用户的其他操作
 */
@Controller
public class UserProcessController {
    @Autowired
    private NoticeService noticeService;
    @Autowired
    private VarietiesService varietiesService;
    @Autowired
    private AnimalService animalService;
    @Autowired
    private AdoptRelationshipService adoptRelationshipService;
    @Autowired
    private UserService userService;

    /**
     * @Description 转到用户自己领养的动物页面，分页显示
     * @param session 信息回显
     * @param model 传参的容器
     * @param currentPage 当前页面号
     * @return 我的动物页面
     */
    @GetMapping("toMyPetsPage")
    public String toMyPetsPage(HttpSession session, Model model,
                               @RequestParam("currentPage") Integer currentPage)
    {
        //用于用户信息回显
        User user = (User) session.getAttribute("loginUser");
        ControllerTools.informationEcho(session,model,0);
        PageSupport pageSupport = new PageSupport();
        ArrayList<Integer> arrayList = PaginationTool.paginationTool(currentPage, adoptRelationshipService.getNumberOfAdoptPatsByUserId(user.getUserid()), pageSupport,2);
        List<AdoptRelationship> myPats =
                adoptRelationshipService.getAdoptRelationshipInfoByUserIdAndAnimalId(user.getUserid(),
                        currentPage * pageSupport.getPageSize(), pageSupport.getPageSize());
        model.addAttribute("myPats",myPats);
        HashMap<Integer, String> fileName = new HashMap<>();
        for(int i=0;i<myPats.size();i++)
        {
            if(myPats.get(i).getAnimal().getPhoto()!=null)
            {
                Integer animalID = myPats.get(i).getAnimal().getAnimalID();
                String patsPhotoFileName = "/asserts/animalphoto/"+animalID+".jpg";
                fileName.put(animalID,patsPhotoFileName);
            }
            else
            {
                Integer animalID = myPats.get(i).getAnimal().getAnimalID();
                String patsPhotoFileName = "/asserts/animalphoto/catDefault.jpg";
                fileName.put(animalID,patsPhotoFileName);
            }
        }

        model.addAttribute("patsPhotoFileName",fileName);
        model.addAttribute("arrayList",arrayList);
        return "myPatsPage";
    }


    /**
     * @Description 去添加动物页面
     * @param session 信息回显
     * @param model 传参容器
     * @return
     */
    @GetMapping("toReportAnimalsPage")
    public String toReportAnimalsPage(HttpSession session, Model model)
    {
        //用于用户信息回显
        ControllerTools.informationEcho(session,model,0);
        int maxAnimalId = animalService.findMaxAnimalId();
        model.addAttribute("maxAnimalId",maxAnimalId+1);
        //动物种类
        Collection<Varieties> varieties = varietiesService.getAllVarieties().values();
        model.addAttribute("varieties",varieties);
        return "reportAnimals";
    }

    /**
     * @Description 将用户上报的新的动物信息保存进数据库
     * @param file 动物照片
     * @param animal 动物信息
     * @param varietiesID 种类编号
     * @param session
     * @return
     */
    @PostMapping(value = "addNewAnimal")
    public String updateAnimalInfo(@RequestPart(value = "animalPhotos") MultipartFile file,
                                   Animal animal, @RequestParam("varietiesID") Integer varietiesID,
                                   HttpSession session)
            throws IOException {
        User user = (User) session.getAttribute("loginUser");
        String filename=null;
        if(!file.isEmpty())
        {
            //拿到文件名
            Integer animalID = animal.getAnimalID();
            //文件保存路径
            String fileSavePath = "E:\\JetBrainsWorkSpace\\IDEAWorkSpace\\SpringBoot_Project\\" +
                    "Project_1.0\\src\\main\\resources\\static\\asserts\\animalphoto\\";
            //完整文件名
            filename = fileSavePath+animalID+".jpg";

            file.transferTo(new File(filename));
        }

        //保存动物信息，即：向数据库animal表中新增一条数据
        animal.setUserID(user.getUserid());
        animal.setVarietiesID(varietiesID);
        animal.setState(0);
        animal.setFindDate(new Date());
        int insertNewAnimal = animalService.insertNewAnimal(animal);
        //保存动物信息成功之后，在更新图片
        if(filename!=null&&insertNewAnimal!=0)
        {
            FileInputStream fis = new FileInputStream(filename);
            int i = animalService.updateAnimalPhotos(animal.getAnimalID(), fis);
            if(i!=0)
            {
                System.out.println("更新动物照片成功");
            }
            else{
                System.out.println("更新动物照片失败");
            }
            if(fis!=null)
            {
                fis.close();
            }
        }
        return "successPage";
    }


    /**
     * @Description 去 发布信息 页面
     * @param session 信息回显
     * @param model
     * @return 发布信息页面
     */
    @GetMapping("toLookingForAnimals")
    public String toLookingForAnimalsPage(HttpSession session, Model model)
    {
        //用于用户信息回显
        ControllerTools.informationEcho(session,model,0);
        Collection<Varieties> varieties = varietiesService.getAllVarieties().values();
        model.addAttribute("varieties",varieties);
        return "animalLost";
    }

    /**
     * @Description 向数据库 Notice 表中新增一条记录
     * @param file 动物照片
     * @param notice Notice对象
     * @param varietiesID 种类编号
     * @param session 拿出用户，谁发布的信息
     * @param model
     * @return
     */
    @PostMapping("addNewNotice")
    public String insertNewNotice(@RequestPart(value = "animalPhotos") MultipartFile file,
                                  Notice notice, @RequestParam("varietiesId") Integer varietiesID,
                                  HttpSession session,Model model) throws IOException {
        User user = (User) session.getAttribute("loginUser");
        Integer maxNoticeId = noticeService.findMaxNoticeId();
        notice.setNoticeId(maxNoticeId+1);
        notice.setUserId(user.getUserid());
        notice.setReleaseDate(new Date());
        String filename=null;
        FileInputStream fis=null;
        if(!file.isEmpty())
        {
            //拿到文件名
            Integer noticeId = notice.getNoticeId();
            //文件保存路径
            String fileSavePath = "E:\\JetBrainsWorkSpace\\IDEAWorkSpace\\SpringBoot_Project\\" +
                    "Project_1.0\\src\\main\\resources\\static\\asserts\\lostanimal\\";
            //完整文件名
            filename = fileSavePath+noticeId+".jpg";

            file.transferTo(new File(filename));

            fis = new FileInputStream(filename);
        }

        int i = noticeService.insertNewNotice(notice, fis);
        if(i!=0)
        {
            System.out.println("失物招领发布");
        }
        else
        {
            System.out.println("失物招领发布失败");
        }
        if(fis!=null)
        {
            fis.close();
        }
        model.addAttribute("msg","您丢失的动物信息已成功发布，请按下等待结果");
        return "successPage";
    }

    /**
     * @Description 转到 “广场”
     * @param session 信息回显
     * @param model
     * @param currentPage 当前页面
     * @return 广场页面
     */
    @GetMapping("toSquarePage")
    public String toSquarePage(HttpSession session, Model model,
                               @RequestParam("currentPage") Integer currentPage)

    {
        ControllerTools.informationEcho(session,model,0);
        User user = (User) session.getAttribute("loginUser");
        PageSupport pageSupport = new PageSupport();
        model.addAttribute("currentUser",user);
        ArrayList<Integer> arrayList = PaginationTool.paginationTool(currentPage, noticeService.getNumOfNoticeId(), pageSupport,3);
        //分页显示
        List<Notice> allNotice =
                noticeService.getAllNotice(
                        currentPage * pageSupport.getPageSize(), pageSupport.getPageSize());
        model.addAttribute("allNotice",allNotice);
        HashMap<Integer, String> fileName = new HashMap<>();
        for(int i=0;i<allNotice.size();i++)
        {
            if(allNotice.get(i).getPhoto()!=null)
            {
                Integer noticeId = allNotice.get(i).getNoticeId();
                String patsPhotoFileName = "/asserts/animalphoto/"+noticeId+".jpg";
                fileName.put(noticeId,patsPhotoFileName);
            }
            else
            {
                Integer noticeId = allNotice.get(i).getNoticeId();
                String patsPhotoFileName = "/asserts/animalphoto/catDefault.jpg";
                fileName.put(noticeId,patsPhotoFileName);
            }
        }

        model.addAttribute("patsPhotoFileName",fileName);
        model.addAttribute("arrayList",arrayList);
        return "square";
    }

    /**
     * @Description 用户本人撤销自己发布的请求
     * @param info Notice的编号
     * @param session
     * @return
     */
    @GetMapping("deletePost")
    public String deleteInfo(@RequestParam("info") Integer info,
                             HttpSession session)
    {
        User user = (User) session.getAttribute("loginUser");
        Integer userid = user.getUserid();
        int i = noticeService.deleteInfo(userid, info, new Date());
        if(i!=0)
        {
            System.out.println("动物找回");
        }
        else{
            System.out.println("动物撤销失败");
        }
        return "redirect:/user/index";
    }




}
