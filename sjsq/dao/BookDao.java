package com.sjsq.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.sjsq.model.Book;
import com.sjsq.util.StringUtil;

public class BookDao {

    // ͼ�����
    public int add(Connection con, Book book) throws Exception {
        String sql = "insert into book (book_name,type_id,author,publish,price,number,status,remark) values(?,?,?,?,?,?,?,?)";
        PreparedStatement pstmt = (PreparedStatement) con.prepareStatement(sql);
        pstmt.setString(1, book.getBookName());
        pstmt.setInt(2, book.getBookTypeId());
        pstmt.setString(3, book.getAuthor());
        pstmt.setString(4, book.getPublish());
        pstmt.setDouble(5, book.getPrice());
        pstmt.setInt(6, book.getNumber());
        pstmt.setInt(7, book.getStatus());
        pstmt.setString(8, book.getRemark());
        return pstmt.executeUpdate();
    }

    // ͼ����Ϣ��ѯ(����Ա)
    public ResultSet list(Connection con, Book book) throws Exception {
        StringBuffer sb = new StringBuffer("select b.*,bt.type_name from book b,book_type bt where b.type_id=bt.id");
        if (!StringUtil.isEmpty(book.getBookName())) {
            sb.append(" and b.book_name like '%" + book.getBookName() + "%'");
        }
        // if(!StringUtil.isEmpty(book.getAuthor())){
        // sb.append(" and b.author like '%"+book.getAuthor()+"%'");
        // }
        if (book.getBookTypeId() != null && book.getBookTypeId() != 0) {
            sb.append(" and b.type_id=" + book.getBookTypeId());
        }
        if (book.getStatus() != null) {
            sb.append(" and b.status=" + book.getStatus());
        }
        if (book.getBookId() != null) {
            sb.append(" and b.id=" + book.getBookId());
        }
        sb.append(" ORDER BY b.status");
        PreparedStatement pstmt = (PreparedStatement) con.prepareStatement(sb.toString());
        return pstmt.executeQuery();
    }

    // ͼ����Ϣ��ѯ(ѧ��)
    public ResultSet listCan(Connection con, Book book) throws Exception {
        StringBuffer sb = new StringBuffer(
                "select b.*,bt.type_name from book b,book_type bt where type_id=bt.id and b.status = 1");
        if (!StringUtil.isEmpty(book.getBookName())) {
            sb.append(" and b.book_name like '%" + book.getBookName() + "%'");
        }
        if (book.getBookId() != null) {
            sb.append(" and b.id=" + book.getBookId());
        }
        PreparedStatement pstmt = (PreparedStatement) con.prepareStatement(sb.toString());
        return pstmt.executeQuery();
    }

    // ͼ����Ϣɾ��
    public int delete(Connection con, String id) throws Exception {
        String sql = "delete from book where id=?";
        PreparedStatement pstmt = (PreparedStatement) con.prepareStatement(sql);
        pstmt.setString(1, id);
        return pstmt.executeUpdate();
    }

    // ͼ����Ϣ�޸�
    public int update(Connection con, Book book) throws Exception {
        String sql = "update book set book_name=?,type_id=?,author=?,publish=?,price=?,number=?,status=?,remark=? where id=?";
        PreparedStatement pstmt = (PreparedStatement) con.prepareStatement(sql);
        pstmt.setString(1, book.getBookName());
        pstmt.setInt(2, book.getBookTypeId());
        pstmt.setString(3, book.getAuthor());
        pstmt.setString(4, book.getPublish());
        pstmt.setDouble(5, book.getPrice());
        pstmt.setInt(6, book.getNumber());
        pstmt.setInt(7, book.getStatus());
        pstmt.setString(8, book.getRemark());
        pstmt.setInt(9, book.getBookId());
        return pstmt.executeUpdate();
    }

}
