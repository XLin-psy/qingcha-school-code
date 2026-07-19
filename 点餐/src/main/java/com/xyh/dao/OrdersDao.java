package com.xyh.dao;

import com.xyh.domain.Orders;
import com.xyh.domain.model.Where;
import com.xyh.util.StringUtils;
import org.apache.commons.beanutils.PropertyUtils;

import java.lang.reflect.InvocationTargetException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 */
public class OrdersDao extends BaseDao {

    /**
     * 查询所有
     *
     * @return List<Orders>
     */
    public List<Orders> list() {
        return list(null);
    }

    /**
     * 条件查询
     *
     * @return List<Orders>
     */
    public List<Orders> list(Orders ordersParams) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        List<Orders> list = new ArrayList<>();
        try {
            c = getConnection();
            Where where = getWhere("select * from orders where 1 = 1 ",ordersParams);
            String sql = where.getSql();
            List<Object> params = where.getParams();
            pst = c.prepareStatement(sql);
            for (int i = 0; i < params.size(); i++) {
                pst.setString(i + 1, params.get(i).toString());
            }
            rs = pst.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            // 获取结果集的列数
            int columnCount = rsmd.getColumnCount();
            // 获取结果集中数据
            while (rs.next()) {
                Orders orders = new Orders();
                for (int i = 0; i < columnCount; i++) {
                    String columnName = rsmd.getColumnLabel(i + 1);
                    Object columnValue = rs.getObject(columnName);
                    PropertyUtils.setProperty(orders, columnName, columnValue);
                }
                list.add(orders);
            }
        } catch (SQLException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
        return list;
    }


    public Object[][] getData(Orders orders) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            Where where = getWhere("select * from orders where 1 = 1 ",orders);
            String sql = where.getSql();
            List<Object> params = where.getParams();
            pst = c.prepareStatement(sql);
            for (int i = 0; i < params.size(); i++) {
                pst.setString(i + 1, params.get(i).toString());
            }
            rs = pst.executeQuery();
            ArrayList<Object> arrayList = new ArrayList<>();
            while (rs.next()) {
                Object[] data = {
                    rs.getString(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getString(6),
                };
                arrayList.add(data);
            }
            return arrayList.toArray(new Object[0][]);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
        return null;
    }


    /**
    * 添加
    */
    public void insert(Orders orders) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            String sql = "insert into orders (dish_id,order_time)  values (?,?)";
            pst = c.prepareStatement(sql);
            pst.setLong(1, orders.getDishId());
//            pst.setDouble(2, orders.getTotal());
//            pst.setString(3, orders.getIsSettled());
            pst.setString(2, orders.getOrderTime());
//            pst.setString(4, orders.getPaymentTime());
            pst.execute();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
    }

    /**
    * 删除
    */
    public void delById(String id) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            String sql = "delete from orders where id=?";
            pst = c.prepareStatement(sql);
            pst.setString(1, id);
            pst.execute();
        } catch (SQLException | ClassNotFoundException throwables) {
            throwables.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
    }

    /**
    * 更新
    */
    public void updateById(Orders orders) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            String sql="UPDATE  orders  SET   is_settled=? ,  payment_time=?    where id=?";
            pst = c.prepareStatement(sql);
            pst.setString(1, orders.getIsSettled());
            pst.setString(2, orders.getPaymentTime());
            pst.setLong(3, orders.getId());
            pst.execute();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }

    }

    public Orders getOne(Long id) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        Orders orders = new Orders();
        try {
            c = getConnection();
            String sql = "select * from orders where id="+id;
            pst = c.prepareStatement(sql);
            rs = pst.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            // 获取结果集的列数
            int columnCount = rsmd.getColumnCount();
            // 获取结果集中数据
            while (rs.next()) {
                for (int i = 0; i < columnCount; i++) {
                    String columnName = rsmd.getColumnLabel(i + 1);
                    Object columnValue = rs.getObject(columnName);
                    PropertyUtils.setProperty(orders, columnName, columnValue);
                }
            }
        } catch (SQLException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
        return orders;
    }

    public Where getWhere(String sqlStr,Orders orders){
        StringBuilder sql = new StringBuilder(sqlStr);
        List<Object> params = new ArrayList<>();
        if (orders != null){
            if (StringUtils.isNotNull(orders.getId())){
                sql.append(" and id = ? ");
                params.add(orders.getId());
            }
            if (StringUtils.isNotNull(orders.getDishId())){
                sql.append(" and dish_id = ? ");
                params.add(orders.getDishId());
            }
            if (StringUtils.isNotNull(orders.getTotal())){
                sql.append(" and total = ? ");
                params.add(orders.getTotal());
            }
            if (StringUtils.isNotEmpty(orders.getIsSettled())){
                sql.append(" and is_settled = ? ");
                params.add(orders.getIsSettled());
            }
            if (StringUtils.isNotEmpty(orders.getPaymentTime())){
                sql.append(" and payment_time = ? ");
                params.add(orders.getPaymentTime());
            }
            if (StringUtils.isNotEmpty(orders.getOrderTime())){
                sql.append(" and order_time = ? ");
                params.add(orders.getOrderTime());
            }
        }
        return new Where(sql, params);
    }
}
