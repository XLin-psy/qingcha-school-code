package com.sjsq.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.sjsq.model.BorrowDetail;

public class BorrowDetailDao {

    public ResultSet list(Connection con, BorrowDetail borrowDetail) throws Exception {
        StringBuffer sb = new StringBuffer(
                "SELECT bd.*, u.username, b.book_name FROM borrowdetail bd, users u, book b WHERE u.id = bd.user_id AND b.id = bd.book_id");
        if (borrowDetail.getUserId() != null) {
            sb.append(" AND u.id = ?");
        }
        if (borrowDetail.getStatus() != null) {
            sb.append(" AND bd.status = ?");
        }
        if (borrowDetail.getBookId() != null) {
            sb.append(" AND bd.book_id = ?");
        }

        sb.append(" ORDER BY bd.id");
        PreparedStatement pstmt = con.prepareStatement(sb.toString());
        int parameterIndex = 1;
        if (borrowDetail.getUserId() != null) {
            pstmt.setInt(parameterIndex++, borrowDetail.getUserId());
        }
        if (borrowDetail.getStatus() != null) {
            pstmt.setInt(parameterIndex++, borrowDetail.getStatus());
        }
        if (borrowDetail.getBookId() != null) {
            pstmt.setInt(parameterIndex++, borrowDetail.getBookId());
        }

        return pstmt.executeQuery();
    }

    public int add(Connection con, BorrowDetail borrowDetail) throws Exception {
        String sql = "INSERT INTO borrowdetail (user_id, book_id, status, borrow_time) VALUES (?, ?, ?, ?)";
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setInt(1, borrowDetail.getUserId());
        pstmt.setInt(2, borrowDetail.getBookId());
        pstmt.setInt(3, borrowDetail.getStatus());
        pstmt.setLong(4, borrowDetail.getBorrowTime());
        return pstmt.executeUpdate();
    }

    public int returnBook(Connection con, BorrowDetail detail) throws Exception {
        String sql = "UPDATE borrowdetail SET status = ?, return_time = ? WHERE id = ?";
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setInt(1, detail.getStatus());
        pstmt.setLong(2, detail.getReturnTime());
        pstmt.setInt(3, detail.getBorrowId());
        return pstmt.executeUpdate();
    }
}