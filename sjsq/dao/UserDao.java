package com.sjsq.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.sjsq.model.User;
import com.sjsq.util.StringUtil;

public class UserDao {

    public User login(Connection con, User user) throws Exception {
        User resultUser = null;
        String sql = "select * from users where username=? and password=? and role=?";
        PreparedStatement pstmt = (PreparedStatement) con.prepareStatement(sql);
        pstmt.setString(1, user.getUserName());
        pstmt.setString(2, user.getPassword());
        pstmt.setInt(3, user.getRole());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            resultUser = new User();
            resultUser.setUserId(rs.getInt("id"));
            resultUser.setUserName(rs.getString("username"));
        }
        return resultUser;
    }

    public int addUser(Connection con, User user) throws Exception {
        String sql = "select * from users where username=?";
        PreparedStatement pstmt = (PreparedStatement) con.prepareStatement(sql);
        pstmt.setString(1, user.getUserName());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            return 2;
        }

        sql = "insert into users (username, password, role) values (?, ?, ?)";
        PreparedStatement pstmt2 = (PreparedStatement) con.prepareStatement(sql);

        pstmt2.setString(1, user.getUserName());
        pstmt2.setString(2, user.getPassword());
        pstmt2.setInt(3, user.getRole());
        return pstmt2.executeUpdate();
    }

    public ResultSet list(Connection con, User user) throws Exception {
        StringBuffer sb = new StringBuffer("select * from users where role = 1");
        if (!StringUtil.isEmpty(user.getUserName())) {
            sb.append(" and username like '%" + user.getUserName() + "%'");
        }
        PreparedStatement pstmt = (PreparedStatement) con.prepareStatement(sb.toString());
        return pstmt.executeQuery();
    }

    public int update(Connection con, User user) throws Exception {
        String sql = "update users set username=?, password=? where id=?";
        PreparedStatement pstmt = (PreparedStatement) con.prepareStatement(sql);
        pstmt.setString(1, user.getUserName());
        pstmt.setString(2, user.getPassword());
        pstmt.setInt(3, user.getUserId());
        return pstmt.executeUpdate();
    }
}