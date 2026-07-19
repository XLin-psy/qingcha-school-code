package com.sjsq.view;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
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
import com.sjsq.dao.BookTypeDao;
import com.sjsq.model.Book;
import com.sjsq.model.BookType;
import com.sjsq.util.DbUtil;
import com.sjsq.util.StringUtil;

public class BookManagerFrm extends JInternalFrame {

    private JTextField authorText;
    private JTextField bookId;
    private JTextField bookName;
    private JTextField bookNameText;
    private JTable bookTable;
    private JButton jButton1;
    private JButton jButton2;
    private JComboBox jCB_status;
    private JComboBox jCB_type2;
    private JLabel jLabel1;
    private JLabel jLabel10;
    private JLabel jLabel11;
    private JLabel jLabel3;
    private JLabel jLabel4;
    private JLabel jLabel5;
    private JLabel jLabel6;
    private JLabel jLabel7;
    private JLabel jLabel8;
    private JLabel jLabel9;
    private JPanel jPanel1;
    private JPanel jPanel2;
    private JScrollPane jScrollPane1;
    private JTextField numberText;
    private JTextField priceText;
    private JTextField publishText;
    private JTextField remarkText;


    DbUtil dbUtil = new DbUtil();
    BookTypeDao bookTypeDao = new BookTypeDao();
    BookDao bookDao = new BookDao();


    public BookManagerFrm() {
        initComponents();
        this.jCB_status.addItem("�ϼ�");
        this.jCB_status.addItem("�¼�");
        fillBookTable(new Book());
        fillBookType();
        setTitle("�鼮�޸�");
        this.setLocation(125, 10);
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
                this.jCB_type2.addItem(bookType);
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

    private void fillBookTable(Book book) {
        DefaultTableModel model = (DefaultTableModel) bookTable.getModel();
        model.setRowCount(0);
        Connection con = null;
        try {
            con = dbUtil.getCon();
            ResultSet resultSet = bookDao.list(con, book);
            while (resultSet.next()) {
                Vector rowData = new Vector();
                rowData.add(resultSet.getInt("id"));
                rowData.add(resultSet.getString("book_name"));
                rowData.add(resultSet.getString("type_name"));
                rowData.add(resultSet.getString("author"));
                rowData.add(resultSet.getDouble("price"));
                rowData.add(resultSet.getInt("number"));
                if (resultSet.getInt("status") == 1) {
                    rowData.add("�ϼ�");
                } else {
                    rowData.add("�¼�");
                }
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

        jPanel1 = new JPanel();
        jLabel1 = new JLabel();
        bookNameText = new JTextField();
        jButton1 = new JButton();
        jScrollPane1 = new JScrollPane();
        bookTable = new JTable();
        jPanel2 = new JPanel();
        jLabel3 = new JLabel();
        bookId = new JTextField();
        jLabel4 = new JLabel();
        bookName = new JTextField();
        jLabel5 = new JLabel();
        authorText = new JTextField();
        jLabel6 = new JLabel();
        publishText = new JTextField();
        jLabel7 = new JLabel();
        priceText = new JTextField();
        jLabel8 = new JLabel();
        numberText = new JTextField();
        jLabel9 = new JLabel();
        jLabel10 = new JLabel();
        jCB_type2 = new JComboBox();
        jLabel11 = new JLabel();
        remarkText = new JTextField();
        jButton2 = new JButton();
        jCB_status = new JComboBox();

        setClosable(true);

        jPanel1.setBorder(BorderFactory.createTitledBorder("��ѯ����"));

        jLabel1.setText("������");

        jButton1.setText("��ѯ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup().addGap(25, 25, 25).addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(bookNameText, GroupLayout.PREFERRED_SIZE, 171,
                                GroupLayout.PREFERRED_SIZE)
                        .addGap(62, 62, 62).addComponent(jButton1).addContainerGap(299, Short.MAX_VALUE)));
        jPanel1Layout
                .setVerticalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup().addGroup(jPanel1Layout
                                .createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel1)
                                .addComponent(bookNameText, GroupLayout.PREFERRED_SIZE,
                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                .addComponent(jButton1)).addContainerGap(22, Short.MAX_VALUE)));

        bookTable.setModel(new DefaultTableModel(new Object[][]{

        }, new String[]{"���", "����", "���", "����", "�۸�", "���", "״̬"}) {
            boolean[] canEdit = new boolean[]{false, false, false, false, false, false, false};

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

        jPanel2.setBorder(BorderFactory.createTitledBorder("�鼮����"));

        jLabel3.setText("��ţ�");

        bookId.setEditable(false);

        jLabel4.setText("������");

        jLabel5.setText("���ߣ�");

        jLabel6.setText("���棺");

        jLabel7.setText("�۸�");

        jLabel8.setText("��棺");

        jLabel9.setText("״̬��");

        jLabel10.setText("���");

        jLabel11.setText("������");

        jButton2.setText("�޸�");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        GroupLayout jPanel2Layout = new GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(
                                        jPanel2Layout.createSequentialGroup().addGap(26, 26, 26).addGroup(jPanel2Layout
                                                        .createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(
                                                                jPanel2Layout.createSequentialGroup().addComponent(jLabel9)
                                                                        .addPreferredGap(
                                                                                LayoutStyle.ComponentPlacement.RELATED)
                                                                        .addComponent(jCB_status, 0, 117, Short.MAX_VALUE))
                                                        .addGroup(GroupLayout.Alignment.TRAILING,
                                                                jPanel2Layout
                                                                        .createSequentialGroup().addGroup(jPanel2Layout
                                                                                .createParallelGroup(
                                                                                        GroupLayout.Alignment.LEADING)
                                                                                .addComponent(jLabel3).addComponent(jLabel6))
                                                                        .addPreferredGap(
                                                                                LayoutStyle.ComponentPlacement.RELATED,
                                                                                GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                        .addGroup(jPanel2Layout
                                                                                .createParallelGroup(
                                                                                        GroupLayout.Alignment.TRAILING,
                                                                                        false)
                                                                                .addComponent(publishText,
                                                                                        GroupLayout.Alignment.LEADING)
                                                                                .addComponent(bookId,
                                                                                        GroupLayout.Alignment.LEADING,
                                                                                        GroupLayout.DEFAULT_SIZE, 117,
                                                                                        Short.MAX_VALUE))))
                                                .addGap(39, 39, 39)
                                                .addGroup(jPanel2Layout.createParallelGroup(
                                                                GroupLayout.Alignment.LEADING, false)
                                                        .addGroup(jPanel2Layout.createSequentialGroup().addComponent(jLabel10)
                                                                .addGap(27, 27,
                                                                        27)
                                                                .addComponent(jCB_type2, 0,
                                                                        GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                        .addGroup(GroupLayout.Alignment.TRAILING,
                                                                jPanel2Layout.createSequentialGroup().addComponent(jLabel7)
                                                                        .addGap(27, 27, 27).addComponent(priceText))
                                                        .addGroup(jPanel2Layout.createSequentialGroup().addComponent(jLabel4)
                                                                .addGap(27, 27, 27).addComponent(
                                                                        bookName, GroupLayout.PREFERRED_SIZE, 108,
                                                                        GroupLayout.PREFERRED_SIZE)))
                                                .addGap(18, 18, 18)
                                                .addGroup(jPanel2Layout
                                                        .createParallelGroup(GroupLayout.Alignment.LEADING)
                                                        .addGroup(jPanel2Layout.createSequentialGroup().addComponent(jLabel11)
                                                                .addGap(18, 18, 18).addComponent(remarkText,
                                                                        GroupLayout.PREFERRED_SIZE, 172,
                                                                        GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(jPanel2Layout
                                                                .createParallelGroup(GroupLayout.Alignment.TRAILING,
                                                                        false)
                                                                .addGroup(GroupLayout.Alignment.LEADING,
                                                                        jPanel2Layout.createSequentialGroup()
                                                                                .addComponent(jLabel8).addGap(18, 18, 18)
                                                                                .addComponent(numberText))
                                                                .addGroup(GroupLayout.Alignment.LEADING,
                                                                        jPanel2Layout.createSequentialGroup()
                                                                                .addComponent(jLabel5).addGap(20, 20, 20)
                                                                                .addComponent(authorText,
                                                                                        GroupLayout.PREFERRED_SIZE,
                                                                                        106,
                                                                                        GroupLayout.PREFERRED_SIZE))))
                                                .addGap(97, 97, 97))
                                .addGroup(jPanel2Layout.createSequentialGroup().addGap(108, 108, 108)
                                        .addComponent(jButton2)))
                        .addContainerGap()));
        jPanel2Layout.setVerticalGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup().addGroup(jPanel2Layout
                                .createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel2Layout.createSequentialGroup().addGroup(jPanel2Layout
                                                .createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel3)
                                                .addComponent(bookId, GroupLayout.PREFERRED_SIZE,
                                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel6)
                                                .addComponent(publishText, GroupLayout.PREFERRED_SIZE,
                                                        GroupLayout.DEFAULT_SIZE,
                                                        GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel7)
                                                .addComponent(priceText, GroupLayout.PREFERRED_SIZE,
                                                        GroupLayout.DEFAULT_SIZE,
                                                        GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel8).addComponent(numberText,
                                                        GroupLayout.PREFERRED_SIZE,
                                                        GroupLayout.DEFAULT_SIZE,
                                                        GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel9)
                                                .addComponent(jCB_status, GroupLayout.PREFERRED_SIZE,
                                                        GroupLayout.DEFAULT_SIZE,
                                                        GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel10)
                                                .addComponent(jCB_type2, GroupLayout.PREFERRED_SIZE,
                                                        GroupLayout.DEFAULT_SIZE,
                                                        GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel11).addComponent(remarkText,
                                                        GroupLayout.PREFERRED_SIZE,
                                                        GroupLayout.DEFAULT_SIZE,
                                                        GroupLayout.PREFERRED_SIZE)))
                                .addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel4)
                                        .addComponent(bookName, GroupLayout.PREFERRED_SIZE,
                                                GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(authorText, GroupLayout.PREFERRED_SIZE,
                                                GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel5)))
                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                        .addComponent(jButton2).addGap(28, 28, 28)));

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout
                .createSequentialGroup().addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jPanel1, GroupLayout.Alignment.LEADING,
                                GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addComponent(jScrollPane1, GroupLayout.Alignment.LEADING).addComponent(jPanel2,
                                GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 668,
                                Short.MAX_VALUE))
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, GroupLayout.PREFERRED_SIZE,
                                GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 186,
                                GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18).addComponent(jPanel2, GroupLayout.DEFAULT_SIZE,
                                GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap()));

        pack();
    }


    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        String bookName = this.bookNameText.getText();
        Book book = new Book();
        book.setBookName(bookName);
        fillBookTable(book);
    }

    private void bookTableMousePressed(java.awt.event.MouseEvent evt) {
        int row = bookTable.getSelectedRow();
        Integer bookId = (Integer) bookTable.getValueAt(row, 0);
        Book book = new Book();
        book.setBookId(bookId);
        Connection con = null;
        try {
            con = dbUtil.getCon();
            ResultSet list = bookDao.list(con, book);
            if (list.next()) {
                this.bookId.setText(list.getString("id"));
                this.bookName.setText(list.getString("book_name"));
                this.authorText.setText(list.getString("author"));
                this.publishText.setText(list.getString("publish"));
                this.priceText.setText(list.getString("price"));
                this.numberText.setText(list.getString("number"));
                this.remarkText.setText(list.getString("remark"));
                int status = list.getInt("status");
                if (status == 1) {
                    this.jCB_status.setSelectedIndex(0);
                } else {
                    this.jCB_status.setSelectedIndex(1);
                }
                int typeId = list.getInt("type_id");
                int count = this.jCB_type2.getItemCount();
                for (int i = 0; i < count; i++) {
                    BookType bookType = (BookType) this.jCB_type2.getItemAt(i);
                    if (bookType.getTypeId() == typeId) {
                        this.jCB_type2.setSelectedIndex(i);
                    }
                }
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

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        String bookName = this.bookName.getText();
        String author = this.authorText.getText();
        String publish = this.publishText.getText();
        String priceStr = this.priceText.getText();
        String numberStr = this.numberText.getText();
        String remark = this.remarkText.getText();
        String bookId = this.bookId.getText();
        if (StringUtil.isEmpty(bookId) || StringUtil.isEmpty(bookName) || StringUtil.isEmpty(author)
                || StringUtil.isEmpty(publish) || StringUtil.isEmpty(priceStr) || StringUtil.isEmpty(numberStr)
                || StringUtil.isEmpty(remark)) {
            JOptionPane.showMessageDialog(null, "�������������");
            return;
        }
        BookType selectedItem = (BookType) jCB_type2.getSelectedItem();
        Integer typeId = selectedItem.getTypeId();
        int index = jCB_status.getSelectedIndex();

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
        book.setBookId(Integer.parseInt(bookId));
        book.setBookName(bookName);
        book.setAuthor(author);
        book.setBookTypeId(typeId);
        book.setNumber(number);
        book.setPrice(price);
        book.setPublish(publish);
        book.setRemark(remark);
        book.setStatus(1);
        if (index == 0) {
            book.setStatus(1);
        } else if (index == 1) {
            book.setStatus(2);
        }
        Connection con = null;
        try {
            con = dbUtil.getCon();
            int i = bookDao.update(con, book);
            if (i == 1) {
                JOptionPane.showMessageDialog(null, "�޸ĳɹ�");
            } else {
                JOptionPane.showMessageDialog(null, "�޸�ʧ��");
            }
        } catch (Exception e) {

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "�޸��쳣");
        } finally {
            try {
                dbUtil.closeCon(con);
            } catch (Exception e) {

                e.printStackTrace();
            }
        }

        fillBookTable(new Book());
    }

}