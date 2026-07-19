package com.pizza.Controller;

import java.util.ArrayList;
import java.util.List;

import com.pizza.util.CommonUtil;
import com.pizza.util.DbUtils;

/**
 * 菜品
 */
public class DishController {
    // 表头列名，用于JTable中展示的表头，有多少列就写多少个字段在这里
    public static final Object[] columnNames = {"ID", "菜名", "价格", "分类id", "分类名", "介绍", "状态"};



    /**
     * 多条件查询，多个条件必须全命中才能查询出来
     *
     * @param cols
     *            要查询的列
     * @param texts
     *            要查询的条件
     * @return
     */
    public static Object[][] searchMulti(int[] cols, String[] texts) {
        String sql = "select id,name,price,category_id,category_name,info,status from pizza_dish where 1=1 ";
        List param = new ArrayList();
        if (cols != null && cols.length > 0) {
            for (int i = 0; i < cols.length; i++) {
                if (CommonUtil.isEmpty(texts[i])) {
                    continue;
                }
                switch (cols[i]) {
                    case 1:// 模糊匹配
                        sql += " and name like concat('%',?,'%')  ";
                        break;
                    case 3:// 完全匹配
                        sql += " and category_id =?";
                        break;
                }
                param.add(texts[i]);
            }
        }
        return CommonUtil.toArray(DbUtils.queryList(sql, param, 7));
    }

    /**
     * 根据主键查询
     *
     * @param id
     * @return
     */
    public static Object[] findById(Object id) {
        String sql = "select id,name,price,category_id,category_name,info,status from pizza_dish where id=?";
        List param = new ArrayList();
        param.add(id);
        return DbUtils.queryObject(sql, param, 7);
    }

    /**
     * 添加数据
     *
     * @param obj
     */
    public static void add(Object[] obj) {
        String sql = "insert into pizza_dish(name,price,category_id,category_name,info,status) values(?,?,?,?,?,?)";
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
        String sql = "update pizza_dish set name=?,price=?,category_id=?,category_name=?,info=?,status=? where id=?";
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
        String sql = "delete from pizza_dish where id=?";
        List param = new ArrayList();
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }
}
