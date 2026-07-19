package com.qst.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qst.pojo.BaseQuery;
import com.qst.pojo.Result;
import com.qst.pojo.User;
import com.qst.service.IUserService;
import com.qst.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/user")
public class UserController {
//    //@Autowired//依赖注入，除了这个外，还可以使用@Resource,两者区别：@Resource根据名称来寻找，@Autowired根据类型来寻找
//  //@Qualifier(value = "UserService")
//    //以上两个注解等价于直接使用@resource(name = "Userservice")按照名称来找
////    @Autowired
////    @Qualifier(value = "userService01")
//    @Resource(name = "userService01")
//    private IUserService userService;
    @Autowired
    private UserService userService;

    @RequestMapping("/getUserList")
public Result getUserList(){
    List<User> userList =userService.getUserList();
    return Result.ok("获取用户列表成功",userList);
    }
    @PostMapping("/login")//三种传参方法
//    public Result login(String uname,String pwd){
//        return UserService.Login(uname,pwd);

//    public Result login(@RequestBody User  user){
//      return UserService.Login(user.getUname(),user.getPwd());
//    }
    public Result login(@RequestBody Map<String,String> map){
        return userService.Login(map.get("uname"),map.get("pwd"));
    }
    /**
     * 分页查询用户列表
     * @param //PpageNum 当前页
     * @param //pageSize 每页显示记录数
     * @return
     */
//    @RequestMapping("/getUserForPage")
//    public Result getUserForPage(Integer PpageNum,Integer pageSize){
//        PageHelper.startPage(PpageNum,pageSize);//startPage()开启分页插件
//        List<User> userList =userService.getUserList();
//        PageInfo<User> pageInfo = new PageInfo<>(userList);
//        Map<String,Object> map = new HashMap<>();
//        map.put("list",pageInfo.getList());
//        map.put("total",pageInfo.getTotal());
//   return Result.ok("获取用户列表成功",map);
//    }
    @RequestMapping("/getUserForPage")//以下是使用了实体类的分页查询
    public Result getUserForPage(@RequestBody BaseQuery baseQuery){
        PageHelper.startPage(baseQuery.getPageNum(),baseQuery.getPageSize());//startPage()开启分页插件
        List<User> userList =userService.getUserList();
        PageInfo<User> pageInfo = new PageInfo<>(userList);
        Map<String,Object> map = new HashMap<>();
        map.put("list",pageInfo.getList());
        map.put("total",pageInfo.getTotal());
        return Result.ok("获取用户列表成功",map);
    }
    /**
     * 批量删除
     */
    @RequestMapping("/delBatch")
    public Result delBatch(Integer[] ids){

        return userService.delBatch(ids);
    }
}
