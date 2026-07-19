package com.pizza.Controller;

import java.util.ArrayList;
import java.util.List;

import com.pizza.pojo.User;
import com.pizza.util.CommonUtil;
import com.pizza.util.DbUtils;

/**
 * 登录的用户
 */
public class UserController {
    public static final Object[] columnNames = {"ID", "用户名", "密码", "姓名", "性别"};

    /**
     * 根据用户名查询
     *
     * @param username
     * @return
     */
    public static User getUser(String username) {
        String sql = "select id,username,password from pizza_user where username=?";
        List param = new ArrayList();
        param.add(username);
        Object[] obj = DbUtils.queryObject(sql, param, 3);
        if (obj == null) {
            return null;
        }
        User user = new User();
        user.setId((int)obj[0]);
        user.setUsername((String)obj[1]);
        user.setPassword((String)obj[2]);
        user.setType(2);
        return user;
    }

    /**
     * 修改密码
     *
     * @param password
     */
    public static void updatePassword(Integer id, String password) {
        String sql = "update pizza_user set password=? where id=?";
        List param = new ArrayList();
        param.add(password);
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }

    /**
     * 单条件查询
     *
     * @param col
     *            要查询的列
     * @param text
     *            查询的内容
     * @return
     */
    public static Object[][] search(int col, String text) {
        String sql = "select id,username,password,name,gender from pizza_user ";
        List param = new ArrayList();
        if (col == 3) {
            sql += " where name like concat('%',?,'%') ";
            param.add(text);
        }
        return CommonUtil.toArray(DbUtils.queryList(sql, param, 5));
    }

    /**
     * 根据主键查询
     *
     * @param id
     */
    public static Object[] findById(Object id) {
        String sql = "select id,username,password,name,gender from pizza_user where id=?";
        List param = new ArrayList();
        param.add(id);
        return DbUtils.queryObject(sql, param, 5);
    }

    /**
     * 添加数据
     *
     * @param obj
     */
    public static void add(Object[] obj) {
        String sql = "insert into pizza_user(username,password,name,gender) values(?,?,?,?)";
        List param = new ArrayList();
        for (int i = 1; i < obj.length; i++) {
            param.add(obj[i]);
        }
        DbUtils.executeUpdate(sql, param);
    }

    /**
     * 修改数据
     *
     * @param id
     * @param obj
     */
    public static void update(Object id, Object[] obj) {
        String sql = "update pizza_user set name=?,gender=? where id=?";
        List param = new ArrayList();
        param.add(obj[3]);
        param.add(obj[4]);
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }

    /**
     * 删除数据
     *
     * @param id
     */
    public static void remove(Object id) {
        String sql = "delete from pizza_user where id=?";
        List param = new ArrayList();
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }
}
