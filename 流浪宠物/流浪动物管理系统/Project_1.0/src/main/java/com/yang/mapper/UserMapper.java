package com.yang.mapper;
import com.yang.bean.AdoptRelationship;
import com.yang.bean.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.io.FileInputStream;
import java.util.List;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2020/12/31-20:33
 */
@Mapper
public interface UserMapper {

    /**
     * 根据用户前端输入的账号返回该用户
     * @param account 账号
     * @param password 密码
     * @return 用户对象
     */
    public User returnUserByAccount(@Param("account") String account, @Param("password") String password);

    /**
     * 将用户注册信息保存进数据库，保存成功则返回1，否则返回0
     * @param account 检测合法在账号
     * @param username 用户名
     * @param password 密码
     * @return 成功与否
     */
    public int UserRegister(String account, String username,
                            String password);

    /**
     * 检查数据库中有没有该账号的用户
     * @param account 用户想要注册的账号
     * @return
     */
    public Map<String,Object> getUserByAccount(String account);

    /**
     * 根据用户ID返回用户
     * @param userid 用户ID
     * @return 用户对象
     */
    public User getUserById(@Param("userid")Integer userid);


    /**
     * 更新用户头像
     * @param userid 用户ID
     * @param photoFis 图片流
     * @return 更新成功与否
     */
    public int updateHeadSculpture(@Param("userid") Integer userid,
                                   @Param("photoFis") FileInputStream photoFis);

    /**
     * 更新用户信息
     * @param map 存放用户要更新的信息，键值对
     * @return 更新成功与否
     */
    public int updateEditInfo(Map<String,Object> map);

    public List<User> getAllUser();

    public int deleteUserById(Integer userid);



}
