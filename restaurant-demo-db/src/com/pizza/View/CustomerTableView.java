package com.pizza.View;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import com.pizza.Controller.CustomerController;
import com.pizza.Controller.RecordController;
import com.pizza.Model.CustomerEditPanel;
import com.pizza.util.CommonUtil;
import com.pizza.util.SystemConstants;

/**
 * 会员列表页

 */
public class CustomerTableView extends JInternalFrame {
    // 查询条件，要查哪一列，需要和DAO中的columnNames字段顺序对应
    private JTextField phoneField = new JTextField(20);
    // 会员信息表
    private JTable customerTable = new JTable() {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    // 消费记录表
    private JTable recordTable = new JTable() {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public CustomerTableView() {
        super("会员列表", true, true, true, true);
        // 显示内部窗口
        this.setVisible(true);

        // 顶部操作栏
        JPanel topPanel = new JPanel();
        this.add(topPanel, BorderLayout.NORTH);

        topPanel.add(new JLabel("手机号："));
        topPanel.add(phoneField);
        JButton searchBtn = new JButton("查询");
        topPanel.add(searchBtn);
        JButton addBtn = new JButton("添加");
        topPanel.add(addBtn);
        JButton editBtn = new JButton("编辑");
        topPanel.add(editBtn);
        JButton payBtn = new JButton("充值");
        topPanel.add(payBtn);
        // 会员表面板
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(SystemConstants.FRAME_WIDTH, 350));
        panel.add(customerTable.getTableHeader(), BorderLayout.NORTH);
        panel.add(customerTable, BorderLayout.CENTER);
        this.add(new JScrollPane(panel), BorderLayout.CENTER);
        // 记录列表面板
        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.setPreferredSize(new Dimension(SystemConstants.FRAME_WIDTH, 250));
        panel2.add(recordTable.getTableHeader(), BorderLayout.NORTH);
        panel2.add(new JScrollPane(recordTable), BorderLayout.CENTER);
        this.add(panel2, BorderLayout.SOUTH);
        search();

        // 点击查询按钮的事件
        searchBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                search();
            }
        });
        // 点击添加按钮
        addBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                AdminView.setContent(new CustomerEditPanel(null));

            }
        });
        // 点击修改按钮
        editBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = customerTable.getSelectedRow();
                if (rowNum <= -1) {
                    return;
                }
                // 打开编辑页面，必须把当前选中行的id传给新页面，新页面要回填数据
                AdminView.setContent(new CustomerEditPanel(customerTable.getValueAt(rowNum, 0)));
            }
        });
        // 点击充值按钮
        payBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = customerTable.getSelectedRow();
                if (rowNum <= -1) {
                    return;
                }
                String input = JOptionPane.showInputDialog(null, "请输入充值金额", "会员充值", JOptionPane.QUESTION_MESSAGE);

                try {
                    Double amount = Double.parseDouble(input);
                    if (amount <= 0) {
                        JOptionPane.showMessageDialog(null, "金额必须大于0", "系统提示", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    // 查询会员信息，修改余额
                    int id = (int)customerTable.getValueAt(rowNum, 0);
                    Object[] customer = CustomerController.findById(id);
                    customer[3] = new BigDecimal(amount).add(new BigDecimal(customer[3].toString())).setScale(2,
                        BigDecimal.ROUND_HALF_UP);
                    CustomerController.update(id, customer);
                    // 添加消费记录
                    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    RecordController.add(
                        new Object[] {null, customer[1], format.format(new Date()), amount, customer[3], "充值", ""});
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "必须输入正确数字", "系统提示", JOptionPane.WARNING_MESSAGE);
                }
                search();
            }
        });
        customerTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                refresh();
            }
        });
    }

    // 查询的方法
    private void search() {
        // 查的是哪一列DAO.search的第一个参数就传对应的索引，索引和DAO的columnNames对应
        TableModel tableModel = new DefaultTableModel(
            CustomerController.search(1, CommonUtil.isEmpty(phoneField.getText()) ? null : phoneField.getText()),
            CustomerController.columnNames);
        customerTable.setModel(tableModel);
        TableModel tableModel2 = new DefaultTableModel(new Object[0][], RecordController.columnNames);
        recordTable.setModel(tableModel2);
        CommonUtil.hide(recordTable, 0, 5);
    }

    // 刷新记录列表
    private void refresh() {
        int rowNum = customerTable.getSelectedRow();
        if (rowNum < 0) {
            return;
        }
        Object[][] data2 = RecordController.search(1, (String)customerTable.getValueAt(rowNum, 1));

        TableModel tableModel2 = new DefaultTableModel(data2, RecordController.columnNames);
        recordTable.setModel(tableModel2);
        CommonUtil.hide(recordTable, 0);
    }
}
