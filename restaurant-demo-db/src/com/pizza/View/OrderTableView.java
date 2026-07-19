package com.pizza.View;

import com.pizza.Controller.OrderController;
import com.pizza.Controller.TableController;
import com.pizza.util.CommonUtil;
import com.pizza.util.SystemConstants;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 订单列表页
 */
public class OrderTableView extends JInternalFrame {
    // 查询条件，要查哪一列，需要和DAO中的columnNames字段顺序对应
    private JComboBox<String> field1 = new JComboBox<>();
    private JComboBox<String> field2 = new JComboBox<>();// 状态
    private JTextField field3 = new JTextField(10);// 会员卡
    private JTextField dateField = new JTextField(10);// 日期
    private JLabel salesLabel = new JLabel("销售额：0.0元");

    // 订单
    private JTable orderTable = new JTable() {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    // 菜品
    private JTable itemTable = new JTable() {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public OrderTableView() {
        super("订单列表", true, true, true, true);
        // 显示内部窗口
        this.setVisible(true);

        field1.addItem("");
        Object[][] tables = TableController.searchMulti(new int[0], null);
        for (Object[] t : tables) {
            field1.addItem(t[0].toString());
        }
        field2.addItem("");
        field2.addItem(SystemConstants.ORDER_CREATED);
        field2.addItem(SystemConstants.ORDER_FINISHED);

        JPanel topPanel = new JPanel();
        this.add(topPanel, BorderLayout.NORTH);
        topPanel.add(new JLabel("餐厅号："));
        topPanel.add(field1);
        topPanel.add(new JLabel("状态："));
        topPanel.add(field2);
        topPanel.add(new JLabel("会员："));
        topPanel.add(field3);
        topPanel.add(new JLabel("日期："));
        topPanel.add(dateField);
        JButton searchBtn = new JButton("查询");
        topPanel.add(searchBtn);
        topPanel.add(salesLabel);

        // 订单表面板
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(SystemConstants.FRAME_WIDTH, 350));
        panel.add(orderTable.getTableHeader(), BorderLayout.NORTH);
        panel.add(orderTable, BorderLayout.CENTER);
        this.add(panel, BorderLayout.CENTER);
        // 菜品列表面板
        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.setPreferredSize(new Dimension(SystemConstants.FRAME_WIDTH, 250));
        panel2.add(itemTable.getTableHeader(), BorderLayout.NORTH);
        panel2.add(new JScrollPane(itemTable), BorderLayout.CENTER);
        this.add(panel2, BorderLayout.SOUTH);

        // 点击查询按钮的事件
        searchBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                search();
                calculateSales();
            }
        });

        orderTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                refresh();
            }
        });
    }

    // 查询的方法
    private void search() {
        Object[][] data = OrderController.searchMulti(new int[] {1, 4, 7},
                new String[] {(String)field1.getSelectedItem(), (String)field2.getSelectedItem(), field3.getText()});
        // 查询所有数据并显示到表格里
        TableModel tableModel = new DefaultTableModel(data, OrderController.columnNames);
        orderTable.setModel(tableModel);
        TableModel tableModel2 = new DefaultTableModel(new Object[0][], OrderController.itemNames);
        itemTable.setModel(tableModel2);
        CommonUtil.hide(itemTable, 0, 5);
    }

    // 刷新菜品列表
    private void refresh() {
        int rowNum = orderTable.getSelectedRow();
        if (rowNum < 0) {
            return;
        }
        Object[][] data2 = OrderController.findItems(orderTable.getValueAt(rowNum, 0));

        TableModel tableModel2 = new DefaultTableModel(data2, OrderController.itemNames);
        itemTable.setModel(tableModel2);
        CommonUtil.hide(itemTable, 0, 5);
    }

    // 计算销售额
    private void calculateSales() {
        String date = dateField.getText();
        if (CommonUtil.isNotEmpty(date)) {
            double sales = OrderController.getSalesByDate(date);
            salesLabel.setText("销售额：" + sales + "元");
        } else {
            salesLabel.setText("销售额：0.0元");
        }
    }
}
