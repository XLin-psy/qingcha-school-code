package com.pizza.Controller;

import com.pizza.pojo.User;
import com.pizza.util.CommonUtil;
import com.pizza.util.DbUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 登录的用户，管理员

 */
public class AdminController {
    // 属性
    public static final Object[] columnNames = {"ID", "用户名", "密码"};
    public static DbUtils dbUtils;

    /**
     * 根据用户名查询
     *
     * @param username
     * @return
     */
    public static User getUser(String username) {
        String sql = "select id,username,password from pizza_admin where username=?";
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
        user.setType(1);
        return user;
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
        String sql = "select id,username,password from pizza_admin ";
        List param = new ArrayList();
        if (col == 1) {
            sql += " where username like concat('%',?,'%') ";
            param.add(text);
        }
        return CommonUtil.toArray(DbUtils.queryList(sql, param, 3));
    }

    /**
     * 修改密码
     *
     * @param password
     */
    public static void updatePassword(Integer id, String password) {
        String sql = "update pizza_admin set password=? where id=?";
        List param = new ArrayList();
        param.add(password);
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }

    /**
     * 添加数据
     *
     * @param obj
     */
    public static void add(Object[] obj) {
        String sql = "insert into pizza_admin(username,password) values(?,?)";
        List param = new ArrayList();
        for (int i = 1; i < obj.length; i++) {
            param.add(obj[i]);
        }
        DbUtils.executeUpdate(sql, param);
    }

    /**
     * 删除数据
     *
     * @param id
     */
    public static void remove(Object id) {
        String sql = "delete from pizza_admin where id=?";
        List param = new ArrayList();
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }

}
