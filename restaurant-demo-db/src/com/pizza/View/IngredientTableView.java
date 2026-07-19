package com.pizza.View;

import com.pizza.Controller.IngredientController;
import com.pizza.Model.IngredientEditPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 原材料表页

 */
public class IngredientTableView extends JInternalFrame {
    // 查询条件，要查哪一列，需要和DAO中的columnNames字段顺序对应
    private JTextField nameField = new JTextField(20);
    private JTextField supplierField = new JTextField(20);
    private JTable table = new JTable() {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public IngredientTableView() {
        super("原材料", true, true, true, true);
        // 显示内部窗口
        this.setVisible(true);

        // 顶部操作栏
        JPanel topPanel = new JPanel();
        this.add(topPanel, BorderLayout.NORTH);
        // 表格面板
        JPanel panel = new JPanel(new BorderLayout());
        this.add(panel, BorderLayout.CENTER);
        panel.add(table, BorderLayout.CENTER);
        panel.add(table.getTableHeader(), BorderLayout.NORTH);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // 单选
        search();

        topPanel.add(new JLabel("名称："));
        topPanel.add(nameField);
        topPanel.add(new JLabel("供应商："));
        topPanel.add(supplierField);
        JButton searchBtn = new JButton("查询");
        topPanel.add(searchBtn);
        JButton addBtn = new JButton("添加");
        topPanel.add(addBtn);
        JButton editBtn = new JButton("编辑");
        topPanel.add(editBtn);
        JButton delBtn = new JButton("删除");
        topPanel.add(delBtn);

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
                AdminView.setContent(new IngredientEditPanel(null));
            }
        });
        // 点击修改按钮
        editBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = table.getSelectedRow();
                if (rowNum <= -1) {
                    return;
                }
                // 打开编辑页面，必须把当前选中行的id传给新页面，新页面要回填数据
                AdminView.setContent(new IngredientEditPanel(table.getValueAt(rowNum, 0)));
            }
        });
        // 点击删除按钮
        delBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = table.getSelectedRow();
                if (rowNum > -1) {
                    IngredientController.remove((int)table.getValueAt(rowNum, 0));
                    search();
                }
            }
        });
    }

    // 查询的方法
    private void search() {
        // 查的是哪一列DAO.search的第一个参数就传对应的索引，索引和DAO的columnNames对应
        TableModel tableModel = new DefaultTableModel(IngredientController.searchMulti(new int[] {1, 4}, new String[] {nameField.getText(), supplierField.getText()}), IngredientController.columnNames);
        table.setModel(tableModel);
    }
}

