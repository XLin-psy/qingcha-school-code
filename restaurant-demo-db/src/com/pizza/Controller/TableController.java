package com.pizza.Controller;

import java.util.ArrayList;
import java.util.List;

import com.pizza.util.CommonUtil;
import com.pizza.util.DbUtils;


public class TableController {
    // 表头列名，用于JTable中展示的表头，有多少列就写多少个字段在这里
    public static final Object[] columnNames = {"餐厅号", "店面类型", "位置", "状态"};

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
        String sql = "select id,type,address,status from pizza_chain where 1=1 ";
        List param = new ArrayList();
        if (cols != null && cols.length > 0) {
            for (int i = 0; i < cols.length; i++) {
                if (CommonUtil.isEmpty(texts[i])) {
                    continue;
                }
                switch (cols[i]) {
                    case 0:
                        sql += " and id =?  ";
                        break;
                    case 1:
                        sql += " and type =?";
                        break;
                }
                param.add(texts[i]);
            }
        }
        return CommonUtil.toArray(DbUtils.queryList(sql, param, 4));
    }

    /**
     * 根据主键查询
     *
     * @param id
     * @return
     */
    public static Object[] findById(Object id) {
        String sql = "select id,type,address,status from pizza_chain where id=?";
        List param = new ArrayList();
        param.add(id);
        return DbUtils.queryObject(sql, param, 4);
    }

    /**
     * 添加数据
     *
     * @param obj
     */
    public static void add(Object[] obj) {
        String sql = "insert into pizza_chain(id,type,address,status) values(?,?,?,?)";
        List param = new ArrayList();
        for (int i = 0; i < obj.length; i++) {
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
        String sql = "update pizza_chain set type=?,address=?,status=? where id=?";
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
        String sql = "delete from pizza_chain where id=?";
        List param = new ArrayList();
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }
}
