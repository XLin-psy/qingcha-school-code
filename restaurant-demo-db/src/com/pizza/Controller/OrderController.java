package com.pizza.Controller;

import com.pizza.util.CommonUtil;
import com.pizza.util.DbUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 订单
 */
public class OrderController {
    // 表头列名，用于JTable中展示的表头，有多少列就写多少个字段在这里
    public static final Object[] columnNames = {"ID", "餐厅号", "时间", "金额", "状态", "备注", "优惠", "会员信息"};
    // 订单详情
    public static final Object[] itemNames = {"ID", "菜品", "单价", "数量", "总价", "订单"};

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
        String sql =
            "select id,chain_id,created_time,amount,status,remark,coupon,customer from pizza_order where 1=1 ";
        List param = new ArrayList();
        if (cols != null && cols.length > 0) {
            for (int i = 0; i < cols.length; i++) {
                if (CommonUtil.isEmpty(texts[i])) {
                    continue;
                }
                switch (cols[i]) {
                    case 1:
                        sql += " and chain_id =?  ";
                        break;
                    case 4:
                        sql += " and status =?";
                        break;
                    case 7:
                        sql += " and customer =?";
                        break;
                }
                param.add(texts[i]);
            }
        }
        return CommonUtil.toArray(DbUtils.queryList(sql, param, 8));
    }

    /**
     * 根据主键查询
     *
     * @param id
     * @return
     */
    public static Object[] findById(Object id) {
        String sql =
            "select id,chain_id,created_time,amount,status,remark,coupon,customer from pizza_order where id=?";
        List param = new ArrayList();
        param.add(id);
        return DbUtils.queryObject(sql, param, 8);
    }

    /**
     * 根据查询订单详情
     *
     * @return
     */
    public static Object[][] findItems(Object orderId) {
        String sql = "select id,dish,price,num,amount,order_id from pizza_item where order_id=? ";
        List param = new ArrayList();
        param.add(orderId);
        return CommonUtil.toArray(DbUtils.queryList(sql, param, 6));
    }

    /**
     * 添加数据
     *
     * @param obj
     */
    public static void add(Object[] obj, List<Object[]> items) {
        Object id = obj[0];
        if (obj[0] == null) {// 初次下单
            String sql =
                "insert into pizza_order(id,chain_id,created_time,amount,status,remark,coupon,customer) values(?,?,?,?,?,?,?,?)";
            List param = new ArrayList();
            for (int i = 0; i < obj.length; i++) {
                param.add(obj[i]);
            }
            id = DbUtils.executeInsert(sql, param);
        } else {// 加菜更新金额
            update(obj[0], obj);
        }
        String sql = "insert into pizza_item(dish,price,num,amount,order_id) values(?,?,?,?,?)";
        for (Object[] item : items) {
            item[5] = id;
            List param = new ArrayList();
            for (int i = 1; i < item.length; i++) {
                param.add(item[i]);
            }
            DbUtils.executeUpdate(sql, param);
        }
    }

    /**
     * 修改数据
     *
     * @param id
     * @param obj
     */
    public static void update(Object id, Object[] obj) {
        String sql = "update pizza_order set amount=?,status=?,remark=?,coupon=?,customer=? where id=?";
        List param = new ArrayList();
        for (int i = 3; i < obj.length; i++) {
            param.add(obj[i]);
        }
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }

    /**
     * 根据主键查询订单详情
     *
     * @param id
     * @return
     */
    public static Object[] findItemById(Object id) {
        String sql = "select id,dish,price,num,amount,order_id from pizza_item where id=?";
        List param = new ArrayList();
        param.add(id);
        return DbUtils.queryObject(sql, param, 6);
    }

    /**
     * 修改详情
     *
     * @param id
     * @param obj
     */
    public static void updateItem(Object id, Object[] obj) {
        String sql = "update pizza_item set num=?,amount=? where id=?";
        List param = new ArrayList();
        param.add(obj[3]);
        param.add(obj[4]);
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }

    /**
     * 删除详情
     *
     * @param id
     */
    public static void removeItem(Object id) {
        String sql = "delete from pizza_item where id=?";
        List param = new ArrayList();
        param.add(id);
        DbUtils.executeUpdate(sql, param);
    }
    /**
     * 按日期统计销售额
     *
     * @param date 查询的日期
     * @return 该日期的销售额
     */
        public static double getSalesByDate(String date) {
            AbstractSalesQuery query = new SalesByDateQuery(date);
            return query.execute();
        }
    }
