package com.yang.service;

import com.yang.bean.Admin;
import com.yang.bean.Animal;
import com.yang.mapper.AdminMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2021/1/8-9:11
 */
@Service
public class AdminService {

    @Autowired
    private AdminMapper adminMapper;

    public Admin getAdminByAccountAndPassword(String account,String psw)
    {
        Admin admin = adminMapper.getAdminByAccountAndPassword(account, psw);
        //管理员登录一次 更新一次登录时间

        if(admin!=null)
        {
            int i = adminMapper.updateAdminLastLoginDate(admin.getAdminId(), new Date());
            if(i!=0)
            {
                System.out.println("时间更新成功");
            }
            else {
                System.out.println("时间更新失败");
            }
        }
        return admin;
    }

    public Admin getAdminById(Integer adminId)
    {
        return adminMapper.getAdminById(adminId);
    }

    public Map<Integer, Animal> getAllAnimalsBySeparate(Integer startNo, Integer pageSize)
    {
        Map<Integer, Animal> allAnimalsBySeparate = adminMapper.getAllAnimalsBySeparate(startNo, pageSize);
        return allAnimalsBySeparate;
    }


}
