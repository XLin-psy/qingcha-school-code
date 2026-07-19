package com.yang.controller.admin;

import com.yang.bean.*;
import com.yang.controller.util.ControllerTools;
import com.yang.service.AdminService;
import com.yang.service.AdoptRelationshipService;
import com.yang.service.AnimalService;
import com.yang.service.VarietiesService;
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
 * 时间：2021/1/8-17:36
 * 管理员管理动物的控制类
 */
@Controller
public class AdminManagePetsController {

    @Autowired
    private AdoptRelationshipService adoptRelationshipService;

    @Autowired
    private VarietiesService varietiesService;

    @Autowired
    private AnimalService animalService;
    @Autowired
    private AdminService adminService;

    /**
     * @Description 转到管理动物页面，分页展示系统中录入的所有动物
     * @param currentPage 当前页面号
     * @param model 给前端传参的容器
     * @param session 用来信息回显，拿出当前登陆者
     * @return 管理动物页面
     */
    @GetMapping(value = "toManagePetsPage")
    public String toManagePetsPage(@RequestParam("currentPage") Integer currentPage,
                                   Model model, HttpSession session)
    {
        //管理员信息回显
        ControllerTools.informationEcho(session,model,1);
        Integer numberOfAnimals = animalService.getNumberOfAnimals();
        PageSupport pageSupport = new PageSupport();
        ArrayList<Integer> integers = PaginationTool.paginationTool(currentPage, numberOfAnimals, pageSupport,3);
        //分页显示的动物信息
        Map<Integer, Animal> allAnimalsBySeparate =
                adminService.getAllAnimalsBySeparate(currentPage*pageSupport.getPageSize(), pageSupport.getPageSize());
        int size = allAnimalsBySeparate.size();
        //存储去页面展示的各动物的照片路径信息
        Map<Integer, String> fileName = new HashMap<>();
        int k=1;
        while (size!=0&&allAnimalsBySeparate.get(currentPage * pageSupport.getPageSize() + k)!=null)
        {
            Integer id = allAnimalsBySeparate.get(currentPage * pageSupport.getPageSize() + k).getAnimalID();
            if(allAnimalsBySeparate.get(currentPage * pageSupport.getPageSize() + k).getPhoto()!=null)
            {
                //动物照片的相对路径
                String filename = "/asserts/animalphoto/"+id+".jpg";
                fileName.put(id,filename);
            }
            size--;
            k++;
        }
        model.addAttribute("fileName",fileName);
        model.addAttribute("animals",allAnimalsBySeparate);
        //在页面中用于循环的变量
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i=pageSupport.getPageSize();
        int j=1;
        while (i!=0)
        {
            arrayList.add(j);
            i--;
            j++;
        }
        model.addAttribute("arrayList",arrayList);
        model.addAttribute("list",integers);
        //前端页面在Map中取值的Key值
        model.addAttribute("currentPage",currentPage*pageSupport.getPageSize());
        System.out.println(allAnimalsBySeparate);
        return "managePets";
     }

     /**
      * @Description 去编辑动物信息页面
      * @param animalID 要修改的动物的id，先查询出它的信息，去页面回显，再做修改
      * @param session 用来信息回显
      * @param model 给前端传参的容器
      * @return
      */
     @GetMapping(value = "toEditAnimalPage")
     public String toEditAnimalPage(@RequestParam(value = "animalId") Integer animalID,HttpSession session,Model model)
     {
         //管理员信息回显
         ControllerTools.informationEcho(session,model,1);
         //根据动物编号查询出动物
         Animal animalById = animalService.getAnimalById(animalID);
         //也页面回显
         model.addAttribute("EditAnimal",animalById);
         Collection<Varieties> varieties = varietiesService.getAllVarieties().values();
         //回显动物种类
         model.addAttribute("varieties",varieties);
         Varieties varietiesById = varietiesService.getVarietiesById(animalById.getVarieties().getVarietiesID());
         model.addAttribute("varietiesById",varietiesById);

         System.out.println("测试：：：：：："+animalById.getconditions());

         return "editAnimalPage";
     }

     /**
      * @Description 修改完动物信息之后，来到此方法保存更新
      * @param file 动物照片
      * @param animal 修改信息后的动物对象
      * @param varietiesID 动物的种类编号
      * @return 重定向到动物管理页面
      */
     @PostMapping(value = "updateAnimalInfo")
     public String updateAnimalInfo(@RequestPart(value = "animalPhotos") MultipartFile file,
                                    Animal animal,@RequestParam("varietiesID") Integer varietiesID)
             throws IOException
     {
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
             //将文件传输到一个地方，先将文件保存在本地，再写入到数据库
             file.transferTo(new File(filename));

             FileInputStream fis = new FileInputStream(filename);
             //更新动物照片
             int i = animalService.updateAnimalPhotos(animal.getAnimalID(), fis);
             if(i!=0)
             {
                 System.out.println("更新动物照片成功");
             }
             else{
                 System.out.println("更新动物照片失败");
             }
             fis.close();
         }
         //更新动物信息
         int i = animalService.updateAnimalInfo(animal, varietiesID);
        if(i!=0)
        {
            System.out.println("更新动物信息成功");
        }
        else {
            System.out.println("更新动物信息失败");
        }
         return "redirect:/toManagePetsPage?currentPage=0";
     }


    /**
     * @Description 去 审核申请信息页面，也是分页展示请求信息
     * @param currentPage 当前页面号
     * @param session 用来信息回显
     * @param model 给前端传参的容器
     * @return 审核信息页面
     */
     @GetMapping(value = "toReviewApplicationPage")
     public String toReviewApplicationPage(@RequestParam("currentPage") Integer currentPage,
                                           HttpSession session,Model model)
     {
         ControllerTools.informationEcho(session,model,1);
         PageSupport pageSupport = new PageSupport();
         //所有未处理的申请的数量
         int numberOfAdoptRelationship = adoptRelationshipService.getNumberOfAdoptRelationshipAtUntreated();
         ArrayList<Integer> integerArrayList = PaginationTool.paginationTool(currentPage, numberOfAdoptRelationship, pageSupport,3);

         model.addAttribute("integerArrayList",integerArrayList);

         List<AdoptRelationship> adoptRelationshipList = adoptRelationshipService.getAdoptRelationshipAtUntreated(currentPage*pageSupport.getPageSize(),pageSupport.getPageSize());
         HashMap<Integer, String> fileName = new HashMap<>();
         for(int i=0;i<adoptRelationshipList.size();i++)
        {
            Integer animalID = adoptRelationshipList.get(i).getAnimal().getAnimalID();
            String filename = "/asserts/animalphoto/"+animalID+".jpg";
            fileName.put(animalID,filename);
        }
         model.addAttribute("fileName",fileName);
         model.addAttribute("adoptRelationshipList",adoptRelationshipList);
         return "ReviewApplicationPage";
     }

     /**
      * @Description 同意申请
      * @param session 拿出当前管理员对象
      * @param userId 申请者id
      * @param animalId 申请领养动物编号
      * @return 重定向到 审核申请页面
      */
     @GetMapping(value = "agreeToAdopt")
     public String agreeToAdopt(HttpSession session,
                                @RequestParam("userId") Integer userId,
                                @RequestParam("animalId") Integer animalId)
     {

         Admin loginAdmin= (Admin) session.getAttribute("loginAdmin");
         Integer adminId = loginAdmin.getAdminId();
         Date date = new Date();
         //更新 用户的领养申请的状态
         int i = adoptRelationshipService.updateAdoptRelationshipByAgreeToAdopt(userId,
                 animalId, adminId, date);
         if(i!=0)
         {
             //更新动物状态，更新为已被领养
             int j = animalService.updateAnimalStateByAgreeToAdopt(animalId);
             if(j!=0)
             {
                 System.out.println("===更新动物状态成功");
             }
             else {
                 System.out.println("更新动物状态失败");
             }
         }
         else {
             System.out.println("===更新失败");
         }
         return "redirect:/toReviewApplicationPage?currentPage=0";
     }

    /**
     * @Description 拒绝申请
     * @param session 拿出当前管理员对象
     * @param userId 申请者id
     * @param animalId 申请领养动物编号
     * @return 重定向到 审核申请页面
     */
     @GetMapping(value = "refuseToAdopt")
     public String refuseToAdopt(HttpSession session,
                                @RequestParam("userId") Integer userId,
                                @RequestParam("animalId") Integer animalId)
     {

         Admin loginAdmin= (Admin) session.getAttribute("loginAdmin");
         Integer adminId = loginAdmin.getAdminId();
         int i = adoptRelationshipService.updateAdoptRelationshipByRefuseToAdopt(userId, animalId, adminId);
         if(i!=0)
         {
             System.out.println("===更新成功");
         }
         else {
             System.out.println("===更新失败");
         }
         return "redirect:/toReviewApplicationPage?currentPage=0";
     }
}
