package com.xyh.dao;

import com.xyh.domain.Dish;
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
public class DishDao extends BaseDao {

    /**
     * 查询所有
     *
     * @return List<Dish>
     */
    public List<Dish> list() {
        return list(null);
    }

    /**
     * 条件查询
     *
     * @return List<Dish>
     */
    public List<Dish> list(Dish dishParams) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        List<Dish> list = new ArrayList<>();
        try {
            c = getConnection();
            Where where = getWhere("select * from dish where 1 = 1 ",dishParams);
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
                Dish dish = new Dish();
                for (int i = 0; i < columnCount; i++) {
                    String columnName = rsmd.getColumnLabel(i + 1);
                    Object columnValue = rs.getObject(columnName);
                    PropertyUtils.setProperty(dish, columnName, columnValue);
                }
                list.add(dish);
            }
        } catch (SQLException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
        return list;
    }


    public Object[][] getData(Dish dish) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            Where where = getWhere("select * from dish where 1 = 1 ",dish);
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
    public void insert(Dish dish) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            String sql = "insert into dish (name,price,flavor)  values (?,?,?)";
            pst = c.prepareStatement(sql);
            pst.setString(1, dish.getName());
            pst.setDouble(2, dish.getPrice());
            pst.setString(3, dish.getFlavor());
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
            String sql = "delete from dish where id=?";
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
    public void updateById(Dish dish) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            String sql="UPDATE  dish  SET  name=? ,  price=? ,  flavor=?    where id=?";
            pst = c.prepareStatement(sql);
            pst.setString(1, dish.getName());
            pst.setDouble(2, dish.getPrice());
            pst.setString(3, dish.getFlavor());
            pst.setLong(3+1, dish.getId());
            pst.execute();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }

    }

    public Dish getOne(Long id) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        Dish dish = new Dish();
        try {
            c = getConnection();
            String sql = "select * from dish where id="+id;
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
                    PropertyUtils.setProperty(dish, columnName, columnValue);
                }
            }
        } catch (SQLException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
        return dish;
    }

    public Where getWhere(String sqlStr,Dish dish){
        StringBuilder sql = new StringBuilder(sqlStr);
        List<Object> params = new ArrayList<>();
        if (dish != null){
            if (StringUtils.isNotNull(dish.getId())){
                sql.append(" and id = ? ");
                params.add(dish.getId());
            }
            if (StringUtils.isNotEmpty(dish.getName())){
                sql.append(" and name = ? ");
                params.add(dish.getName());
            }
            if (StringUtils.isNotNull(dish.getPrice())){
                sql.append(" and price = ? ");
                params.add(dish.getPrice());
            }
            if (StringUtils.isNotEmpty(dish.getFlavor())){
                sql.append(" and flavor = ? ");
                params.add(dish.getFlavor());
            }
        }
        return new Where(sql, params);
    }
}
