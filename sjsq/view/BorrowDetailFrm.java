package com.sjsq.view;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Vector;

import javax.swing.GroupLayout;
import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.sjsq.dao.BorrowDetailDao;
import com.sjsq.model.BorrowDetail;
import com.sjsq.util.DbUtil;
import com.sjsq.util.TimeUtil;

public class BorrowDetailFrm extends JInternalFrame {

    private JTable detailTable;
    private JScrollPane jScrollPane1;


    DbUtil dbUtil = new DbUtil();
    BorrowDetailDao borrowDetailDao = new BorrowDetailDao();


    public BorrowDetailFrm() {
        initComponents();
        fillTable(new BorrowDetail());
        setTitle("�軹��Ϣ");
        this.setLocation(200, 50);
    }

    private void fillTable(BorrowDetail borrowDetail) {
        DefaultTableModel model = (DefaultTableModel) detailTable.getModel();
        model.setRowCount(0);
        Connection con = null;
        try {
            con = dbUtil.getCon();
            ResultSet list = borrowDetailDao.list(con, borrowDetail);
            while (list.next()) {
                Vector rowData = new Vector();
                rowData.add(list.getString("username"));
                rowData.add(list.getString("book_name"));
                int status = list.getInt("status");
                if (status == 1) {
                    rowData.add("�ڽ�");
                } else {
                    rowData.add("�ѻ�");
                }
                rowData.add(TimeUtil.getDateByTime(list.getLong("borrow_time")));
                if (status == 2) {
                    rowData.add(TimeUtil.getDateByTime(list.getLong("return_time")));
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

        jScrollPane1 = new JScrollPane();
        detailTable = new JTable();

        setClosable(true);

        detailTable.setModel(new DefaultTableModel(new Object[][]{

        }, new String[]{"������", "����", "״̬", "����ʱ��", "����ʱ��"}) {
            boolean[] canEdit = new boolean[]{false, false, false, false, false};

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        jScrollPane1.setViewportView(detailTable);

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addContainerGap()
                        .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
                        .addContainerGap()));
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout
                        .createSequentialGroup().addContainerGap().addComponent(jScrollPane1,
                                GroupLayout.PREFERRED_SIZE, 366, GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(25, Short.MAX_VALUE)));

        pack();
    }

}
