package com.xyh.dao;

import com.xyh.domain.User;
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
public class UserDao extends BaseDao {

    /**
     * 查询所有
     *
     * @return List<User>
     */
    public List<User> list() {
        return list(null);
    }

    /**
     * 条件查询
     *
     * @return List<User>
     */
    public List<User> list(User userParams) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        List<User> list = new ArrayList<>();
        try {
            c = getConnection();
            Where where = getWhere("select * from user where 1 = 1 ",userParams);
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
                User user = new User();
                for (int i = 0; i < columnCount; i++) {
                    String columnName = rsmd.getColumnLabel(i + 1);
                    Object columnValue = rs.getObject(columnName);
                    PropertyUtils.setProperty(user, columnName, columnValue);
                }
                list.add(user);
            }
        } catch (SQLException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
        return list;
    }


    public Object[][] getData(User user) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            Where where = getWhere("select * from user where 1 = 1 ",user);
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
    public void insert(User user) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            String sql = "insert into user (name,password)  values (?,?)";
            pst = c.prepareStatement(sql);
            pst.setString(1, user.getName());
            pst.setString(2, user.getPassword());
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
            String sql = "delete from user where id=?";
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
    public void updateById(User user) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c = getConnection();
            String sql="UPDATE  user  SET  name=? ,  password=?    where id=?";
            pst = c.prepareStatement(sql);
            pst.setString(1, user.getName());
            pst.setString(2, user.getPassword());
            pst.setLong(2+1, user.getId());
            pst.execute();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }

    }

    public User getOne(Long id) {
        Connection c = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        User user = new User();
        try {
            c = getConnection();
            String sql = "select * from user where id="+id;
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
                    PropertyUtils.setProperty(user, columnName, columnValue);
                }
            }
        } catch (SQLException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close(rs, pst, c);
        }
        return user;
    }

    public Where getWhere(String sqlStr,User user){
        StringBuilder sql = new StringBuilder(sqlStr);
        List<Object> params = new ArrayList<>();
        if (user != null){
            if (StringUtils.isNotNull(user.getId())){
                sql.append(" and id = ? ");
                params.add(user.getId());
            }
            if (StringUtils.isNotEmpty(user.getName())){
                sql.append(" and name = ? ");
                params.add(user.getName());
            }
            if (StringUtils.isNotEmpty(user.getPassword())){
                sql.append(" and password = ? ");
                params.add(user.getPassword());
            }
        }
        return new Where(sql, params);
    }
}
