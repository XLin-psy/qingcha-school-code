package com.sjsq.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbUtil {
    private String dbDriver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    private String dbUrl = "jdbc:sqlserver://localhost;DatabaseName=EDUC26;integratedSecurity=false;encrypt=true;trustServerCertificate=true;";
    private String dbUserName = "sa";
    private String dbPassword = "123456";

    /**
     * ��ȡ���ݿ�����
     *
     * @return
     * @throws Exception
     */
    public Connection getCon() throws Exception {
        Class.forName(dbDriver);
        Connection con = (Connection) DriverManager.getConnection(dbUrl, dbUserName, dbPassword);// �������ݿ�
        return con;

    }

    /**
     * �ر����ݿ�����
     *
     * @param con
     * @throws Exception
     */
    public void closeCon(java.sql.Connection con) throws Exception {
        if (con != null) {
            con.close();
        }
    }

    /**
     * �������ݿ�����
     *
     * @param args
     */
    public static void main(String[] args) {
        DbUtil dbUtil = new DbUtil();
        try {
            Connection con = dbUtil.getCon();
            if (con != null) {
                System.out.println("���ݿ����ӳɹ�");
                dbUtil.closeCon(con);
            } else {
                System.out.println("���ݿ�����ʧ��");
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("���ݿ������쳣");
        }
    }
}
