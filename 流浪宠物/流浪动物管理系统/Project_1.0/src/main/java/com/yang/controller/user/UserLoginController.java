package com.yang.controller.user;

import com.yang.bean.User;
import com.yang.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2020/12/31-10:21
 * 用户登录
 */
@Controller
public class UserLoginController {

    @Autowired
    private UserService userService;

    /**
     * @Description 处理用户登录请求
     * @param account 账号
     * @param password 密码
     * @param map 传给用户页面的 map
     * @param session 项目的session域
     * @return 登录成功则转到用户页面，失败则转到首页
     */
    @PostMapping(value = "user/login")
    public String UserLogin(String account, String password,
                            Map<String,Object> map, HttpSession session)
    {
        User user = userService.returnUserByAccount(account, password);
        if(user!=null)
        {
            session.setAttribute("loginUser",user);
            map.put("loginUser",user);
            System.out.println("要登录的用户为："+user);
            //用户头像存在
            if(user.getPhoto()!=null)
            {
                //从数据库中读出头像 保存在本地，
                String fileSavePath = "E:\\JetBrainsWorkSpace\\IDEAWorkSpace\\SpringBoot_Project\\" +
                        "Project_1.0\\src\\main\\resources\\static\\asserts\\userphoto\\";
                //头像的绝对路径，加后缀
                String fileSaveName=fileSavePath+user.getUserid()+".jpg";
                //前端显示图片时的相对路径
                String src="/asserts/userphoto/";
                String filename=src+user.getUserid()+".jpg";
                session.setAttribute("filename",filename);

                FileOutputStream fos = null;
                byte[] photo = user.getPhoto();
                try {
                    fos = new FileOutputStream(fileSaveName);
                    fos.write(photo);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                } finally {
                    if(fos!=null)
                    {
                        try {
                            fos.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }

                }
                //将路径传给 ”用户页面“ 去显示
                map.put("fileName",filename);
            }
            else{
                //头像头像为空。显示一个默认头像
                map.put("fileName","/asserts/img/catDefault.jpg");
                session.setAttribute("filename","/asserts/img/catDefault.jpg");
            }
            return "userPage";
        }
        else {
            map.put("msg","密码错误或账号不对，导致登录失败");
            System.out.println("登录失败");
            return "index";
        }
    }

    /**
     * @Description
     * @param map
     * @param session
     * @return
     */
    @GetMapping("/user/index")
    public String toUserIndex(Map<String,Object> map, HttpSession session)
    {
        User user = (User) session.getAttribute("loginUser");
        User userById = userService.getUserById(user.getUserid());
        map.put("loginUser",userById);

        //用户头像已存在
        if(user.getPhoto()!=null)
        {
            //从数据库中读出头像 保存在本地，
            String fileSavePath = "E:\\JetBrainsWorkSpace\\IDEAWorkSpace\\SpringBoot_Project\\" +
                    "Project_1.0\\src\\main\\resources\\static\\asserts\\userphoto\\";
            //头像的绝对路径，加后缀
            String fileSaveName=fileSavePath+user.getUserid()+".jpg";

            //传给
            String src="/asserts/userphoto/";
            String filename=src+user.getUserid()+".jpg";
            session.setAttribute("filename",filename);

            FileOutputStream fos = null;
            byte[] photo = user.getPhoto();
            try {
                fos = new FileOutputStream(fileSaveName);
                fos.write(photo);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                if(fos!=null)
                {
                    try {
                        fos.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            System.out.println("传输给前端的用户头像的名为："+filename);
            //将路径传给 ”用户页面“ 去显示
            map.put("fileName",filename);
        }
        else{
            //头像头像为空。显示一个默认头像
            map.put("fileName","/asserts/img/catDefault.jpg");
            session.setAttribute("filename","/asserts/img/catDefault.jpg");
        }
        return "userPage";
    }

    /**
     * 用于用户信息回显（更新之后使用）
     * @param map
     * @param session
     * @return
     */
    @RequestMapping(value = "EchoUserInfo")
    public String EchoUserInfo(Map<String,Object> map,HttpSession session)
    {
        User loginUser = (User) session.getAttribute("loginUser");
        Integer userid = loginUser.getUserid();
        User user = userService.getUserById(userid);
        if(user.getPhoto()!=null)
        {
            String src="/asserts/userphoto/";
            String filename=src+userid+".jpg";
            System.out.println("传输给前端的用户头像的名为："+filename);
            session.setAttribute("filename",filename);
            map.put("fileName",filename);
        }
        else{
            map.put("fileName","/asserts/img/catDefault.jpg");
        }
        map.put("loginUser",user);
        System.out.println("当前用户ID："+userid);
        return "userPage";
    }

    /**
     * @Description 转到用户更新头像页面
     * @return
     */
    @GetMapping(value = "toReplaceHeadSculpturePage")
    public String toReplaceHeadSculpturePage()
    {
        System.out.println("去修改头像页面");
        return "ReplaceHeadSculpturePage";
    }

    /**
     * @Description 上传头像到服务器，也就是本地。
     * @param file 上传的照片
     * @param request 请求域
     * @param session session域，用来拿到当前用户的ID，给照片命名
     * @return 转发到 “更新头像请求”，将照片写入进数据库
     */
    @PostMapping(value = "uploadHeadSculpture")
    public String uploadHeadSculpture(@RequestPart(value = "photo") MultipartFile file,
                                      HttpServletRequest request,HttpSession session) throws IOException
    {
        if(!file.isEmpty())
        {
            //拿到文件名
            User user = (User) session.getAttribute("loginUser");
            Integer userid = user.getUserid();
            //文件保存路径
            String fileSavePath = "E:\\JetBrainsWorkSpace\\IDEAWorkSpace\\SpringBoot_Project\\" +
                    "Project_1.0\\src\\main\\resources\\static\\asserts\\userphoto\\";
            //完整文件名
            String filename = fileSavePath+userid+".jpg";
            request.setAttribute("filename",filename);
            //将文件传输到一个地方，
            file.transferTo(new File(filename));
        }
        return "forward:/updateHeadSculpture";
    }

    /**
     * @Description 更新头像操作，将用户头像写进数据库
     * @param request 拿出用户的头像路径
     * @param session 拿出用户
     * @return 重定向到用户信息更新回显
     */
    @RequestMapping(value = "updateHeadSculpture")
    public String updateHeadSculpture(HttpServletRequest request,
                                      HttpSession session) throws FileNotFoundException {
        System.out.println("文件名为："+request.getAttribute("filename"));
        User loginUser = (User) session.getAttribute("loginUser");
        String src=(String) request.getAttribute("filename");
        //创建输入流，将文件读进来，传参给更新数据库操作
        FileInputStream fis = new FileInputStream(src);
        int i = userService.updateHeadSculpture(loginUser.getUserid(), fis);
        if(i!=0)
        {
            System.out.println("用户头像更新成功");
        }
        else {
            System.out.println("用户头像更新失败");
        }

        if(fis!=null)
        {
            try {
                fis.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return "redirect:/EchoUserInfo";
    }


    /**
     * @Description 查出当前用户信息，并转到用户信息修改页面回显修改
     * @param session
     * @param map
     * @return
     */
    @GetMapping(value = "toEditPage")
    public String toEditPage(HttpSession session,Map<String,Object> map)
    {
        User loginUser = (User) session.getAttribute("loginUser");
        map.put("loginUser",userService.getUserById(loginUser.getUserid()));
        return "userEditPage";
    }

    /**
     * @Description
     * @param user
     * @param session
     * @return 重定向到用户信息回显页面
     */
    @PostMapping(value = "saveEditInfo")
    public String saveEditInfo(User user,HttpSession session)
    {
        User loginUser = (User) session.getAttribute("loginUser");
        Integer userid = loginUser.getUserid();
        Map<String,Object> map = new HashMap<>();
        map.put("userid",userid);
        map.put("nickname",user.getNickname());
        map.put("address",user.getAddress());
        map.put("birthday",user.getBirthday());
        map.put("telephone",user.getTelephone());
        map.put("sex",user.getSex());
        map.put("experience",user.getExperience());

        //更新session域中的对象的信息，因为该对象的信息更新过了
        session.setAttribute("loinUser",userService.getUserById(userid));
        int i = userService.updateEditInfo(map);
        if(i!=0)
        {
            System.out.println("更新用户信息成功");
        }
        else {
            System.out.println("更新用户信息失败");
        }
        return "redirect:/EchoUserInfo";
    }




}
