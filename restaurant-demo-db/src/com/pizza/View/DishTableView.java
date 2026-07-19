package com.pizza.View;

import com.pizza.Controller.CategoryController;
import com.pizza.Controller.DishController;
import com.pizza.Model.DishEditPanel;
import com.pizza.pojo.ComboItem;
import com.pizza.util.CommonUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 菜品列表页

 */
public class DishTableView extends JInternalFrame {
    // 查询条件
    private JTextField field1 = new JTextField(10);
    private JComboBox<ComboItem> field2 = new JComboBox();
    private JTable table = new JTable() {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public DishTableView() {
        super("菜品列表", true, true, true, true);
        // 显示内部窗口
        this.setVisible(true);

        // 顶部操作栏
        JPanel topPanel = new JPanel();
        this.add(topPanel, BorderLayout.NORTH);
        topPanel.add(new JLabel("类型："));
        topPanel.add(field2);
        topPanel.add(new JLabel("菜名："));
        topPanel.add(field1);

        field2.addItem(new ComboItem(null, ""));
        Object[][] categories = CategoryController.search(1, "");
        for (Object[] category : categories) {
            field2.addItem(new ComboItem((Integer)category[0], (String)category[1]));
        }
        JButton searchBtn = new JButton("查询");
        topPanel.add(searchBtn);
        JButton addBtn = new JButton("添加");
        topPanel.add(addBtn);
        JButton editBtn = new JButton("编辑");
        topPanel.add(editBtn);
        JButton delBtn = new JButton("删除");
        topPanel.add(delBtn);
        // 表格面板
        JPanel panel = new JPanel(new BorderLayout());
        this.add(panel, BorderLayout.CENTER);
        panel.add(table, BorderLayout.CENTER);
        panel.add(table.getTableHeader(), BorderLayout.NORTH);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // 单选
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
                AdminView.setContent(new DishEditPanel(null));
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
                AdminView.setContent(new DishEditPanel(table.getValueAt(rowNum, 0)));

            }
        });
        // 点击删除按钮
        delBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = table.getSelectedRow();
                if (rowNum <= -1) {
                    return;
                }
                int res =
                    JOptionPane.showConfirmDialog(delBtn.getParent(), "提示信息", "确定要删除吗？", JOptionPane.YES_NO_OPTION);
                if (res == 0) {
                    DishController.remove((int)table.getValueAt(rowNum, 0));
                    search();
                }
            }
        });
    }

    // 查询的方法
    private void search() {
        ComboItem item = (ComboItem)field2.getSelectedItem();
        // 查的是哪一列DAO.search的第一个参数就传对应的索引，索引和DAO的columnNames对应
        TableModel tableModel = new DefaultTableModel(
            DishController.searchMulti(new int[] {1, 3},
                new String[] {field1.getText(), item.getId() == null ? "" : item.getId().toString()}),
            DishController.columnNames);
        table.setModel(tableModel);
        // 隐藏列
        CommonUtil.hide(table, 3);
    }
}
