package com.sjsq.view;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;

import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;

import com.sjsq.dao.BookDao;
import com.sjsq.dao.BookTypeDao;
import com.sjsq.model.Book;
import com.sjsq.model.BookType;
import com.sjsq.util.DbUtil;
import com.sjsq.util.StringUtil;

public class BookAddFrm extends JInternalFrame {

    private JButton add;
    private JTextField authorText;
    private JTextField bookNameText;
    private JTextArea bookRemarkTest;
    private JButton jButton2;
    private JComboBox jCB_bookType;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JLabel jLabel4;
    private JLabel jLabel5;
    private JLabel jLabel6;
    private JLabel jLabel7;
    private JScrollPane jScrollPane1;
    private JTextField numberText;
    private JTextField priceText;
    private JTextField publishText;


    DbUtil dbUtil = new DbUtil();
    BookTypeDao bookTypeDao = new BookTypeDao();
    BookDao bookDao = new BookDao();

    public BookAddFrm() {
        initComponents();
        fillBookType();
        this.setLocation(200, 50);
    }

    private void fillBookType() {
        Connection con = null;
        try {
            con = dbUtil.getCon();
            ResultSet list = bookTypeDao.list(con, new BookType());
            while (list.next()) {
                BookType bookType = new BookType();
                bookType.setTypeId(list.getInt("id"));
                bookType.setTypeName(list.getString("type_name"));
                this.jCB_bookType.addItem(bookType);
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


    private void initComponents() {

        jLabel1 = new JLabel();
        jLabel2 = new JLabel();
        bookNameText = new JTextField();
        jLabel3 = new JLabel();
        authorText = new JTextField();
        publishText = new JTextField();
        jLabel4 = new JLabel();
        priceText = new JTextField();
        jLabel5 = new JLabel();
        jLabel6 = new JLabel();
        jLabel7 = new JLabel();
        jScrollPane1 = new JScrollPane();
        bookRemarkTest = new JTextArea();
        numberText = new JTextField();
        jCB_bookType = new JComboBox();
        add = new JButton();
        jButton2 = new JButton();

        setClosable(true);
        setTitle("�鼮���");
        setToolTipText("");

        jLabel1.setText("������");

        jLabel2.setText("�����磺");

        jLabel3.setText("���ߣ�");

        jLabel4.setText("�۸�");

        jLabel5.setText("��棺");

        jLabel6.setText("���");

        jLabel7.setText("������");

        bookRemarkTest.setColumns(20);
        bookRemarkTest.setRows(5);
        jScrollPane1.setViewportView(bookRemarkTest);

        add.setText("���");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });

        jButton2.setText("����");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout
                .createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup().addGap(25, 25, 25).addGroup(layout
                                .createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup().addComponent(jLabel7).addGap(18, 18, 18)
                                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 275,
                                                GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup().addGroup(layout
                                                .createParallelGroup(GroupLayout.Alignment.TRAILING, false)
                                                .addGroup(GroupLayout.Alignment.LEADING, layout
                                                        .createSequentialGroup()
                                                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                                        .addComponent(jLabel5).addGap(18, 18, 18).addComponent(numberText))
                                                .addGroup(GroupLayout.Alignment.LEADING,
                                                        layout.createSequentialGroup().addComponent(jLabel2)
                                                                .addPreferredGap(
                                                                        LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(publishText))
                                                .addGroup(GroupLayout.Alignment.LEADING,
                                                        layout.createSequentialGroup().addComponent(jLabel1).addGap(18, 18, 18)
                                                                .addComponent(bookNameText,
                                                                        GroupLayout.PREFERRED_SIZE, 131,
                                                                        GroupLayout.PREFERRED_SIZE)))
                                        .addGap(52, 52, 52)
                                        .addGroup(layout
                                                .createParallelGroup(GroupLayout.Alignment.LEADING, false)
                                                .addGroup(layout.createSequentialGroup().addComponent(jLabel6)
                                                        .addGap(32, 32, 32).addComponent(jCB_bookType, 0,
                                                                GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                .addGroup(layout.createSequentialGroup().addComponent(jLabel3)
                                                        .addGap(32, 32, 32).addComponent(authorText,
                                                                GroupLayout.PREFERRED_SIZE, 134,
                                                                GroupLayout.PREFERRED_SIZE))
                                                .addGroup(layout.createSequentialGroup().addComponent(jLabel4)
                                                        .addGap(32, 32, 32).addComponent(priceText))))))
                        .addGroup(layout.createSequentialGroup().addGap(43, 43, 43).addComponent(add).addGap(79, 79, 79)
                                .addComponent(jButton2)))
                .addContainerGap(85, Short.MAX_VALUE)));
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addContainerGap()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel1).addComponent(jLabel3)
                                .addComponent(bookNameText, GroupLayout.PREFERRED_SIZE,
                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                .addComponent(authorText, GroupLayout.PREFERRED_SIZE,
                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel2)
                                .addComponent(publishText, GroupLayout.PREFERRED_SIZE,
                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel4).addComponent(priceText, GroupLayout.PREFERRED_SIZE,
                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel5)
                                .addComponent(numberText, GroupLayout.PREFERRED_SIZE,
                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel6)
                                .addComponent(jCB_bookType, GroupLayout.PREFERRED_SIZE,
                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel7).addComponent(jScrollPane1,
                                        GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
                                        GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(add).addComponent(jButton2))
                        .addGap(36, 36, 36)));

        pack();
    }


    // add
    private void addActionPerformed(java.awt.event.ActionEvent evt) {
        String bookName = this.bookNameText.getText();
        String author = this.authorText.getText();
        String publish = this.publishText.getText();
        String priceStr = this.priceText.getText();
        String numberStr = this.numberText.getText();
        String remark = this.bookRemarkTest.getText();
        if (StringUtil.isEmpty(bookName) || StringUtil.isEmpty(author) || StringUtil.isEmpty(publish)
                || StringUtil.isEmpty(priceStr) || StringUtil.isEmpty(numberStr) || StringUtil.isEmpty(remark)) {
            JOptionPane.showMessageDialog(null, "�������������");
            return;
        }
        BookType selectedItem = (BookType) jCB_bookType.getSelectedItem();
        Integer typeId = selectedItem.getTypeId();
        int number;
        double price;
        try {
            number = Integer.parseInt(numberStr);
            price = new BigDecimal(priceStr).setScale(2, BigDecimal.ROUND_DOWN).doubleValue();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "��������");
            return;
        }
        Book book = new Book();
        book.setBookName(bookName);
        book.setAuthor(author);
        book.setBookTypeId(typeId);
        book.setNumber(number);
        book.setPrice(price);
        book.setPublish(publish);
        book.setRemark(remark);
        book.setStatus(1);
        Connection con = null;
        try {
            con = dbUtil.getCon();
            int i = bookDao.add(con, book);
            if (i == 1) {
                JOptionPane.showMessageDialog(null, "��ӳɹ�");
            } else {
                JOptionPane.showMessageDialog(null, "���ʧ��");
            }
        } catch (Exception e) {

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "����쳣");
        }

    }

    private void reset() {
        this.bookNameText.setText("");
        this.authorText.setText("");
        this.publishText.setText("");
        this.priceText.setText("");
        this.jCB_bookType.setSelectedIndex(0);
        this.numberText.setText("");
        this.bookRemarkTest.setText("");
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        reset();
    }


}