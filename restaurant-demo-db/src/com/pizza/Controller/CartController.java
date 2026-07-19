package com.pizza.Controller;

import java.util.ArrayList;
import java.util.List;

/**
 * 购物车
 */
public class CartController {
    public static Object[] columnNames = new Object[] {"ID", "菜名", "单价", "数量"};
    // 存储数据，用于模拟数据库中的表
    public static List<Object[]> data = new ArrayList<>();

    /**
     * 根据主键查询
     *
     * @param id
     * @return
     */
    public static Object[] findById(int id) {
        for (Object[] d : data) {
            if ((int)d[0] == id) {
                return d;
            }
        }
        return null;
    }

    /**
     * 添加数据
     *
     * @param obj
     */
    public static void add(Object[] obj) {
        data.add(obj);
    }

    /**
     * 修改数据
     *
     * @param id
     * @param obj
     */
    public static void update(int id, Object[] obj) {
        for (int i = 0; i < data.size(); i++) {
            if ((int)data.get(i)[0] == id) {
                // 数量大于0就更新，否则就删除
                if ((int)obj[3] > 0) {
                    data.set(i, obj);
                } else {
                    data.remove(i);
                }
                break;
            }
        }
    }

    /**
     * 删除数据
     *
     * @param id
     */
    public static void remove(int id) {
        for (int i = 0; i < data.size(); i++) {
            if ((int)data.get(i)[0] == id) {
                data.remove(i);
                break;
            }
        }
    }

}
