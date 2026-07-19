package com.sjsq.view;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Vector;

import javax.swing.BorderFactory;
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

import com.sjsq.dao.BookTypeDao;
import com.sjsq.model.BookType;
import com.sjsq.util.DbUtil;
import com.sjsq.util.StringUtil;

public class BookTypeManagerFrm extends JInternalFrame {

    private JButton jButton1;
    private JButton jButton2;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JPanel jPanel1;
    private JScrollPane jScrollPane1;
    private JTextField typeIdText;
    private JTextField typeNameText;
    private JTextField typeRemarkText;
    private JTable typeTable;


    DbUtil dbUtil = new DbUtil();
    BookTypeDao bookTypeDao = new BookTypeDao();


    public BookTypeManagerFrm() {
        initComponents();
        fillTable();
        setTitle("ͼ������޸�");
        this.setLocation(200, 30);
    }

    private void fillTable() {
        DefaultTableModel model = (DefaultTableModel) typeTable.getModel();
        model.setRowCount(0);
        Connection con = null;
        try {
            con = dbUtil.getCon();
            ResultSet list = bookTypeDao.list(con, new BookType());
            while (list.next()) {
                Vector rowData = new Vector();
                rowData.add(list.getInt("id"));
                rowData.add(list.getString("type_name"));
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
        typeTable = new JTable();
        jPanel1 = new JPanel();
        jLabel1 = new JLabel();
        jLabel2 = new JLabel();
        jLabel3 = new JLabel();
        typeIdText = new JTextField();
        typeNameText = new JTextField();
        typeRemarkText = new JTextField();
        jButton1 = new JButton();
        jButton2 = new JButton();

        setClosable(true);

        typeTable.setModel(new DefaultTableModel(new Object[][]{

        }, new String[]{"���", "�������", "�������"}) {
            boolean[] canEdit = new boolean[]{false, false, false};

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        typeTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                typeTableMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(typeTable);

        jPanel1.setBorder(BorderFactory.createTitledBorder("������"));
        jPanel1.setToolTipText("");

        jLabel1.setText("��ţ�");

        jLabel2.setText("������ƣ�");

        jLabel3.setText("������");

        typeIdText.setEditable(false);

        jButton1.setText("�޸�");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("ɾ��");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup().addGroup(jPanel1Layout
                                .createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup().addGap(22, 22, 22).addGroup(jPanel1Layout
                                        .createParallelGroup(GroupLayout.Alignment.LEADING, false)
                                        .addGroup(jPanel1Layout.createSequentialGroup().addComponent(jLabel3).addGap(18, 18, 18)
                                                .addComponent(typeRemarkText))
                                        .addGroup(jPanel1Layout.createSequentialGroup().addComponent(jLabel1).addGap(18, 18, 18)
                                                .addComponent(typeIdText, GroupLayout.PREFERRED_SIZE, 123,
                                                        GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addGroup(jPanel1Layout
                                                        .createParallelGroup(GroupLayout.Alignment.LEADING)
                                                        .addComponent(jButton2)
                                                        .addGroup(jPanel1Layout.createSequentialGroup().addComponent(jLabel2)
                                                                .addGap(18, 18, 18).addComponent(typeNameText,
                                                                        GroupLayout.PREFERRED_SIZE, 133,
                                                                        GroupLayout.PREFERRED_SIZE))))))
                                .addGroup(jPanel1Layout.createSequentialGroup().addGap(41, 41, 41).addComponent(jButton1)))
                        .addContainerGap(43, Short.MAX_VALUE)));
        jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup().addGroup(jPanel1Layout
                                .createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1).addComponent(jLabel2).addComponent(typeNameText,
                                                GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
                                                GroupLayout.PREFERRED_SIZE))
                                .addComponent(typeIdText, GroupLayout.PREFERRED_SIZE,
                                        GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel3).addComponent(typeRemarkText,
                                        GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
                                        GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(jButton1).addComponent(jButton2))
                        .addContainerGap()));

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout
                .createSequentialGroup().addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel1, GroupLayout.Alignment.LEADING,
                                GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addComponent(jScrollPane1, GroupLayout.Alignment.LEADING,
                                GroupLayout.PREFERRED_SIZE, 452, GroupLayout.PREFERRED_SIZE))
                .addContainerGap(49, Short.MAX_VALUE)));
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addContainerGap()
                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 137,
                                GroupLayout.PREFERRED_SIZE)
                        .addGap(51, 51, 51)
                        .addComponent(jPanel1, GroupLayout.PREFERRED_SIZE,
                                GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(30, Short.MAX_VALUE)));

        pack();
    }


    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        String typeId = this.typeIdText.getText();
        if (StringUtil.isEmpty(typeId)) {
            JOptionPane.showMessageDialog(null, "��ѡ�������Ϣ");
            return;
        }
        Connection con = null;
        try {
            con = dbUtil.getCon();
            int i = bookTypeDao.delete(con, typeId);
            if (i == 1) {
                JOptionPane.showMessageDialog(null, "ɾ���ɹ�");
                fillTable();
            } else if (i == 2) {
                JOptionPane.showMessageDialog(null, "ɾ��ʧ��-������ٱ���һ��");
            } else if (i == 3) {
                JOptionPane.showMessageDialog(null, "ɾ��ʧ��-����������鼮");
            } else {
                JOptionPane.showMessageDialog(null, "ɾ��ʧ��");
            }
        } catch (Exception e) {

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "ɾ���쳣");
        } finally {
            try {
                dbUtil.closeCon(con);
            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        String typeId = this.typeIdText.getText();
        String typeName = this.typeNameText.getText();
        String typeRemark = this.typeRemarkText.getText();
        if (StringUtil.isEmpty(typeName) || StringUtil.isEmpty(typeRemark)) {
            JOptionPane.showMessageDialog(null, "�����������Ϣ");
            return;
        }
        BookType bookType = new BookType();
        bookType.setTypeId(Integer.parseInt(typeId));
        bookType.setTypeName(typeName);
        bookType.setRemark(typeRemark);
        Connection con = null;
        try {
            con = dbUtil.getCon();
            int i = bookTypeDao.update(con, bookType);
            if (i == 1) {
                JOptionPane.showMessageDialog(null, "�޸ĳɹ�");
                fillTable();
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
    }

    private void typeTableMousePressed(java.awt.event.MouseEvent evt) {
        int row = this.typeTable.getSelectedRow();
        this.typeIdText.setText(typeTable.getValueAt(row, 0).toString());
        this.typeNameText.setText(typeTable.getValueAt(row, 1).toString());
        this.typeRemarkText.setText(typeTable.getValueAt(row, 2).toString());
    }

}