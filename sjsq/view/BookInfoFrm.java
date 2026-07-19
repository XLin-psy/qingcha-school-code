package com.sjsq.view;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Vector;

import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.table.DefaultTableModel;

import com.sjsq.dao.BookDao;
import com.sjsq.dao.BorrowDetailDao;
import com.sjsq.model.Book;
import com.sjsq.model.BorrowDetail;
import com.sjsq.util.DbUtil;
import com.sjsq.util.StringUtil;
import com.sjsq.util.TimeUtil;

public class BookInfoFrm extends JInternalFrame {

    private JTextField bookIdText;
    private JTextField bookName;
    private JTextField bookNameText;
    private JTable bookTable;
    private JButton jB_borrow;
    private JButton jButton1;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JPanel jPanel1;
    private JScrollPane jScrollPane1;

    DbUtil dbUtil = new DbUtil();
    BookDao bookDao = new BookDao();
    BorrowDetailDao borrowDetailDao = new BorrowDetailDao();


    public BookInfoFrm() {
        initComponents();
        fillTable(new Book());
        setTitle("�鼮��Ϣ");
        this.setLocation(200, 50);
    }

    private void fillTable(Book book) {
        DefaultTableModel model = (DefaultTableModel) bookTable.getModel();
        model.setRowCount(0);
        Connection con = null;
        try {
            con = dbUtil.getCon();
            book.setStatus(1);
            ResultSet list = bookDao.list(con, book);
            while (list.next()) {
                Vector rowData = new Vector();
                rowData.add(list.getInt("id"));
                rowData.add(list.getString("book_name"));
                rowData.add(list.getString("type_name"));
                rowData.add(list.getString("author"));
                rowData.add(list.getString("remark"));
                model.addRow(rowData);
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

        jScrollPane1 = new JScrollPane();
        bookTable = new JTable();
        jPanel1 = new JPanel();
        jLabel1 = new JLabel();
        bookNameText = new JTextField();
        jButton1 = new JButton();
        jB_borrow = new JButton();
        jLabel2 = new JLabel();
        bookIdText = new JTextField();
        jLabel3 = new JLabel();
        bookName = new JTextField();

        setClosable(true);

        bookTable.setModel(new DefaultTableModel(new Object[][]{

        }, new String[]{"���", "����", "����", "����", "����"}) {
            boolean[] canEdit = new boolean[]{false, false, false, false, false};

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        bookTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                bookTableMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(bookTable);

        jLabel1.setText("�鼮���ƣ�");

        bookNameText.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookNameTextActionPerformed(evt);
            }
        });

        jButton1.setText("��ѯ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(42, 42, 42).addComponent(jLabel1).addGap(36, 36, 36)
                        .addComponent(bookNameText, GroupLayout.PREFERRED_SIZE, 130,
                                GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 149, Short.MAX_VALUE)
                        .addComponent(jButton1).addGap(45, 45, 45)));
        jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup().addGap(23, 23, 23)
                        .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jButton1).addComponent(jLabel1).addComponent(bookNameText,
                                        GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
                                        GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(30, Short.MAX_VALUE)));

        jB_borrow.setText("����");
        jB_borrow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jB_borrowActionPerformed(evt);
            }
        });

        jLabel2.setText("��ţ�");

        bookIdText.setEditable(false);

        jLabel3.setText("������");

        bookName.setEditable(false);

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout
                .createSequentialGroup().addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout
                                .createSequentialGroup().addComponent(jLabel2)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(bookIdText, GroupLayout.PREFERRED_SIZE, 95,
                                        GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(bookName, GroupLayout.PREFERRED_SIZE, 127,
                                        GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 102, Short.MAX_VALUE)
                                .addComponent(jB_borrow).addGap(88, 88, 88))
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jPanel1, GroupLayout.Alignment.TRAILING,
                                                GroupLayout.DEFAULT_SIZE,
                                                GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jScrollPane1, GroupLayout.Alignment.TRAILING,
                                                GroupLayout.DEFAULT_SIZE, 507, Short.MAX_VALUE))
                                .addContainerGap(38, Short.MAX_VALUE)))));
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, GroupLayout.PREFERRED_SIZE,
                                GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 225,
                                GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel2).addComponent(jLabel3)
                                .addComponent(bookIdText, GroupLayout.PREFERRED_SIZE,
                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                .addComponent(bookName, GroupLayout.PREFERRED_SIZE,
                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                .addComponent(jB_borrow))
                        .addGap(27, 27, 27)));

        pack();
    }


    private void jB_borrowActionPerformed(java.awt.event.ActionEvent evt) {
        String bookId = this.bookIdText.getText();
        String bookName = this.bookName.getText();
        if (StringUtil.isEmpty(bookId) || StringUtil.isEmpty(bookName)) {
            JOptionPane.showMessageDialog(null, "��ѡ������鼮");
            return;
        }
        BorrowDetail borrowDetail = new BorrowDetail();
        borrowDetail.setUserId(LoginFrm.currentUser.getUserId());
        borrowDetail.setBookId(Integer.parseInt(bookId));
        borrowDetail.setStatus(1);
        borrowDetail.setBorrowTime(TimeUtil.getTime());
        Connection con = null;
        try {
            con = dbUtil.getCon();

            // �Ȳ�ѯ�Ƿ��и����ڽ�
            ResultSet list = borrowDetailDao.list(con, borrowDetail);
            while (list.next()) {
                JOptionPane.showMessageDialog(null, "�������ڽ�,���Ȼ��ٽ�");
                return;
            }
            int i = borrowDetailDao.add(con, borrowDetail);
            if (i == 1) {
                JOptionPane.showMessageDialog(null, "����ɹ�");
            } else {
                JOptionPane.showMessageDialog(null, "����ʧ��");
            }
        } catch (Exception e) {

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "�����쳣");
        } finally {
            try {
                dbUtil.closeCon(con);
            } catch (Exception e) {

                e.printStackTrace();
            }
        }

    }

    private void bookTableMousePressed(java.awt.event.MouseEvent evt) {
        int row = this.bookTable.getSelectedRow();
        Object bookId = this.bookTable.getValueAt(row, 0);
        Object bookName = this.bookTable.getValueAt(row, 1);
        this.bookIdText.setText(bookId.toString());
        this.bookName.setText(bookName.toString());
    }

    private void bookNameTextActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        String bookName = this.bookNameText.getText();
        Book book = new Book();
        book.setBookName(bookName);
        fillTable(book);
    }

}