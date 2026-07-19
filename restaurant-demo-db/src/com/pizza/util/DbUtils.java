package com.pizza.util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbUtils {
    private static final String url =
            "jdbc:mysql://localhost:3306/test?useSSL=false&characterEncoding=UTF-8&serverTimezone=GMT%2b8&allowPublicKeyRetrieval=true";
    private static final String username = "root";
    private static final String password = "123456";
    public static Object queryObject;

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * 打开连接
     * @return
     */
    public static Connection open() {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            return connection;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 预编译语句
     * @param sql
     * @param param
     * @param connection
     * @return
     */
    public static PreparedStatement preparedStatement(String sql, List param, Connection connection) {
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            if (param != null) {
                for (int i = 0; i < param.size(); i++) {
                    statement.setObject(i + 1, param.get(i));
                }
            }
            return statement;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 关闭资源
     * @param connection
     * @param statement
     * @param resultSet
     */
    public static void closeAll(Connection connection, PreparedStatement statement, ResultSet resultSet) {
        try {
            if (resultSet != null)
                resultSet.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (statement != null)
                statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (connection != null)
                connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * 执行添加(不返回主键)，修改，删除
     * @param sql
     * @param param
     * @return
     */
    public static int executeUpdate(String sql, List param) {
        PreparedStatement statement = null;
        Connection connection = null;
        try {
            connection = open();
            statement = preparedStatement(sql, param, connection);
            return statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeAll(connection, statement, null);
        }
        return 0;
    }

    /**
     * 执行添加并返回自增主键
     * @param sql
     * @param param
     * @return
     */
    public static int executeInsert(String sql, List param) {
        PreparedStatement statement = null;
        Connection connection = null;
        ResultSet rs = null;
        try {
            connection = DbUtils.open();
            statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            if (param != null) {
                for (int i = 0; i < param.size(); i++) {
                    statement.setObject(i + 1, param.get(i));
                }
            }
            statement.executeUpdate();
            // 获取主键
            rs = statement.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeAll(connection, statement, rs);
        }
        return 0;
    }

    /**
     * 查询单条数据
     * @param sql
     * @param param
     * @param col 结果集有几列
     * @return
     */
    public static Object[] queryObject(String sql, List param, int col) {
        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            connection = open();
            ps = preparedStatement(sql, param, connection);
            rs = ps.executeQuery();
            if (rs.next()) {
                Object[] obj = new Object[col];
                for (int i = 0; i < col; i++) {
                    obj[i] = rs.getObject(i + 1);
                }
                return obj;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeAll(connection, ps, rs);
        }
        return null;
    }

    /**
     * 查询列表数据
     * @param sql
     * @param param
     * @param col 结果集有几列
     * @return
     */
    public static List<Object[]> queryList(String sql, List param, int col) {
        List<Object[]> result = new ArrayList<>();
        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            connection = open();
            ps = preparedStatement(sql, param, connection);
            rs = ps.executeQuery();
            while (rs.next()) {
                Object[] obj = new Object[col];
                for (int i = 0; i < col; i++) {
                    obj[i] = rs.getObject(i + 1);
                }
                result.add(obj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeAll(connection, ps, rs);
        }
        return result;
    }

    /**
     * 查询单个值
     * @param sql
     * @param param
     * @return
     */
    public static Object querySingleValue(String sql, List param) {
        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            connection = open();
            ps = preparedStatement(sql, param, connection);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getObject(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeAll(connection, ps, rs);
        }
        return null;
    }
}
