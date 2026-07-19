package com.pizza.Controller;

import java.util.ArrayList;
import java.util.List;

import com.pizza.util.CommonUtil;
import com.pizza.util.DbUtils;

/**
 * 菜品分类
 */
public class CategoryController {
    // 表头列名，用于JTable中展示的表头，有多少列就写多少个字段在这里
    public static final Object[] columnNames = {"ID", "分类"};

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
        String sql = "select id,name from pizza_category ";
        List param = new ArrayList();
        if (CommonUtil.isNotEmpty(text)) {
            if (col == 1) {
                sql += " where name like concat('%',?,'%') ";
                param.add(text);
            }
        }
        return CommonUtil.toArray(DbUtils.queryList(sql, param, 2));
    }

    /**
     * 根据主键查询
     *
     * @param id
     * @return
     */
    public static Object[] findById(Object id) {
        String sql = "select id,name from pizza_category where id=?";
        List param = new ArrayList();
        param.add(id);
        return DbUtils.queryObject(sql, param, 2);
    }

    /**
     * 添加数据
     *
     * @param obj
     */
    public static void add(Object[] obj) {
        String sql = "insert into pizza_category(name) values(?)";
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
        String sql = "update pizza_category set name=? where id=?";
        List param = new ArrayList();
        for (int i = 1; i < obj.length; i++) {
            param.add(obj[i]);
        }
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }

    /**
     * 删除数据
     *
     * @param id
     */
    public static void remove(Object id) {
        String sql = "delete from pizza_category where id=?";
        List param = new ArrayList();
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }
}
