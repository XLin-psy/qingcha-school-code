package com.yang.service;

import com.yang.bean.User;
import com.yang.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.util.List;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2020/12/31-20:41
 */
@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    public User returnUserByAccount(String account,String password)
    {
        User user = userMapper.returnUserByAccount(account,password);
        return user;
    }

    public int UserRegister(String account, String username,
                            String password)
    {
        int i = userMapper.UserRegister(account, username, password);
        return i;
    }

    /**
     *
     * @param account 用户想要注册的账号
     * @return 0表示此账号没有注册
     */
    public int getUserByAccount(String account)
    {
        if(userMapper.getUserByAccount(account)==null)
            return 0;
        else
            return 1;

    }

    /**
     * 根据用户ID返回用户，因为这里是用户信息回显，所以该用户一定存在于数据库，
     * 就不需要做不存于数据库的判断
     * @param userid 用户ID
     * @return 用户对象
     */
    public User getUserById(Integer userid)
    {
        return userMapper.getUserById(userid);
    }

    public int updateHeadSculpture(Integer userid, FileInputStream photoFis)
    {
        int i=userMapper.updateHeadSculpture(userid, photoFis);
        return i;

    }

    /**
     * 更新用户信息
     * @param map
     * @return
     */
    public int updateEditInfo(Map<String,Object> map)
    {
        int i = userMapper.updateEditInfo(map);
        return i;
    }

    public List<User> getAllUser()
    {
        return userMapper.getAllUser();
    }

    public int deleteUserById(Integer userid)
    {
        return userMapper.deleteUserById(userid);
    }


}
