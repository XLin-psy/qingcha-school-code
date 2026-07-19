package com.yang.mapper;

import com.yang.bean.Admin;
import com.yang.bean.Animal;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2021/1/8-9:05
 */
@Mapper
public interface AdminMapper {

    /**
     * @Description 根据管理员的账号和密码查询管理员
     * @param account 管理员账号
     * @param password 管理员密码
     * @return 管理员对象
     */
    public Admin getAdminByAccountAndPassword(@Param("account") String account,
                                              @Param("password") String password);

    /**
     * @Description 更新管理员登录时间
     * @param adminId 管理员ID
     * @param date 当前登录时间
     * @return 更新成功与否
     */
    public int updateAdminLastLoginDate(@Param("adminId") Integer adminId,
                                        @Param("date") Date date);

    /**
     * @Description 根据管理员ID返回管理员对象
     * @param adminId 管理员ID
     * @return 管理员对象
     */
    public Admin getAdminById(@Param("adminId") Integer adminId);

    /**
     * @Description 管理员管理动物的分页查询，这里要查询出所有动物，所有跟Animal类的分页分开来写
     * @param startNo 起始下标
     * @param pageSize 页面大小
     * @return 一个分页结果
     */
    @MapKey("animalID")
    public Map<Integer, Animal> getAllAnimalsBySeparate(@Param("startNo") Integer startNo,
                                                     @Param("pageSize") Integer pageSize);
}
