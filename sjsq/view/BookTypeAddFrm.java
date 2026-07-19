package com.sjsq.view;

import java.sql.Connection;

import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import com.sjsq.dao.BookTypeDao;
import com.sjsq.model.BookType;
import com.sjsq.util.DbUtil;
import com.sjsq.util.StringUtil;

public class BookTypeAddFrm extends JInternalFrame {

    private JButton jButton1;
    private JButton jButton2;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JScrollPane jScrollPane1;
    private JTextField typeNameText;
    private JTextArea typeRemarkTtext;

    DbUtil dbUtil = new DbUtil();
    BookTypeDao bookTypeDao = new BookTypeDao();


    public BookTypeAddFrm() {
        initComponents();
        setTitle("ͼ��������");
        this.setLocation(200, 50);
    }


    private void initComponents() {

        jLabel1 = new JLabel();
        jLabel2 = new JLabel();
        jButton1 = new JButton();
        typeNameText = new JTextField();
        jScrollPane1 = new JScrollPane();
        typeRemarkTtext = new JTextArea();
        jButton2 = new JButton();

        setClosable(true);

        jLabel1.setText("ͼ��������ƣ�");

        jLabel2.setText("���˵����");

        jButton1.setText("���");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        typeRemarkTtext.setColumns(20);
        typeRemarkTtext.setRows(5);
        jScrollPane1.setViewportView(typeRemarkTtext);

        jButton2.setText("����");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(49, 49, 49)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup().addComponent(jLabel2).addGap(18, 18, 18)
                                        .addComponent(jScrollPane1))
                                .addGroup(layout.createSequentialGroup().addComponent(jLabel1).addGap(18, 18, 18)
                                        .addComponent(typeNameText, GroupLayout.PREFERRED_SIZE, 241,
                                                GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup().addComponent(jButton1).addGap(53, 53, 53)
                                        .addComponent(jButton2)))
                        .addGap(179, 179, 179)));
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout
                .createSequentialGroup().addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel1)
                        .addComponent(typeNameText, GroupLayout.PREFERRED_SIZE,
                                GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel2)
                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 134,
                                GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton1).addComponent(jButton2))
                .addContainerGap(62, Short.MAX_VALUE)));

        pack();
    }


    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        String typeName = this.typeNameText.getText();
        String typeRemark = this.typeRemarkTtext.getText();
        if (StringUtil.isEmpty(typeName) || StringUtil.isEmpty(typeRemark)) {
            JOptionPane.showMessageDialog(null, "�����������Ϣ");
            return;
        }
        BookType bookType = new BookType();
        bookType.setTypeName(typeName);
        bookType.setRemark(typeRemark);
        Connection con = null;
        try {
            con = dbUtil.getCon();
            int i = bookTypeDao.add(con, bookType);
            if (i == 1) {
                JOptionPane.showMessageDialog(null, "��ӳɹ�");
                reset();
            } else if (i == 2) {
                JOptionPane.showMessageDialog(null, "���ʧ��,����Ѵ���");
            } else {
                JOptionPane.showMessageDialog(null, "���ʧ��");
            }
        } catch (Exception e) {

            e.printStackTrace();
        } finally {
            try {
                dbUtil.closeCon(con);
            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }

    private void reset() {
        this.typeNameText.setText("");
        this.typeRemarkTtext.setText("");
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        reset();
    }

}