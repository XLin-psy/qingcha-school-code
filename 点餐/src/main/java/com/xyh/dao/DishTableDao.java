package com.xyh.dao;

import com.xyh.domain.DishTable;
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
public class DishTableDao extends BaseDao {

    /**
     * 查询所有
     *
     * @return List<DishTable>
     */
    public List<DishTable> list() {
        return list(null);
    }

    /**
     * 条件查询
     *
     * @return List<DishTable>
     */
    public List<DishTable> list(DishTable dishTableParams) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        List<DishTable> list = new ArrayList<>();
        try {
            c = getConnection();
            Where where = getWhere("select * from dish_table where 1 = 1 ",dishTableParams);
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
                DishTable dishTable = new DishTable();
                for (int i = 0; i < columnCount; i++) {
                    String columnName = rsmd.getColumnLabel(i + 1);
                    Object columnValue = rs.getObject(columnName);
                    PropertyUtils.setProperty(dishTable, columnName, columnValue);
                }
                list.add(dishTable);
            }
        } catch (SQLException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
        return list;
    }


    public Object[][] getData(DishTable dishTable) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            Where where = getWhere("select * from dish_table where 1 = 1 ",dishTable);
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
    public void insert(DishTable dishTable) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            String sql = "insert into dish_table (location,available,num)  values (?,?,?)";
            pst = c.prepareStatement(sql);
            pst.setString(1, dishTable.getLocation());
            pst.setString(2, dishTable.getAvailable());
            pst.setString(3, dishTable.getNum());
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
            String sql = "delete from dishTable where id=?";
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
    public void updateById(DishTable dishTable) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            String sql="UPDATE  dish_table  SET  location=? ,  available=? ,  num=?    where id=?";
            pst = c.prepareStatement(sql);
            pst.setString(1, dishTable.getLocation());
            pst.setString(2, dishTable.getAvailable());
            pst.setString(3, dishTable.getNum());
            pst.setLong(3+1, dishTable.getId());
            pst.execute();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }

    }

    public DishTable getOne(Long id) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        DishTable dishTable = new DishTable();
        try {
            c = getConnection();
            String sql = "select * from dish_table where id="+id;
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
                    PropertyUtils.setProperty(dishTable, columnName, columnValue);
                }
            }
        } catch (SQLException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
        return dishTable;
    }

    public Where getWhere(String sqlStr,DishTable dishTable){
        StringBuilder sql = new StringBuilder(sqlStr);
        List<Object> params = new ArrayList<>();
        if (dishTable != null){
            if (StringUtils.isNotNull(dishTable.getId())){
                sql.append(" and id = ? ");
                params.add(dishTable.getId());
            }
            if (StringUtils.isNotEmpty(dishTable.getLocation())){
                sql.append(" and location = ? ");
                params.add(dishTable.getLocation());
            }
            if (StringUtils.isNotEmpty(dishTable.getAvailable())){
                sql.append(" and available = ? ");
                params.add(dishTable.getAvailable());
            }
            if (StringUtils.isNotEmpty(dishTable.getNum())){
                sql.append(" and num = ? ");
                params.add(dishTable.getNum());
            }
        }
        return new Where(sql, params);
    }
}
