package com.pizza.View;

import com.pizza.Controller.AdminController;
import com.pizza.Model.AdminEditPanel;
import com.pizza.util.CommonUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 管理员列表页
 */
public class AdminTableView extends JInternalFrame {
    // 查询条件
    private JTextField field1 = new JTextField(10);
    private JTable table = new JTable() {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public AdminTableView() {
        super("管理员列表", true, true, true, true);
        // 显示内部窗口
        this.setVisible(true);

        // 顶部操作栏
        JPanel topPanel = new JPanel();
        this.add(topPanel, BorderLayout.NORTH);
        topPanel.add(new JLabel("用户名："));
        topPanel.add(field1);
        JButton searchBtn = new JButton("查询");
        topPanel.add(searchBtn);

        JButton addBtn = new JButton("添加");
        topPanel.add(addBtn);
        JButton delBtn = new JButton("删除");
        topPanel.add(delBtn);

        // 表格面板
        JPanel panel = new JPanel(new BorderLayout());
        this.add(panel, BorderLayout.CENTER);
        // 把 表头 添加到容器顶部（使用普通的中间容器添加表格时，表头 和 内容 需要分开添加）
        panel.add(table.getTableHeader(), BorderLayout.NORTH);
        panel.add(table, BorderLayout.CENTER);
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
                AdminView.setContent(new AdminEditPanel(null));
            }
        });
        // 点击删除按钮
        delBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = table.getSelectedRow();
                if (rowNum > -1) {
                    AdminController.remove((int)table.getValueAt(rowNum, 0));
                    search();
                }
            }
        });
    }

    // 查询的方法
    private void search() {
        // 查的是哪一列AdminDAO.search的第一个参数就传对应的索引，索引和AdminDAO的columnNames对应
        TableModel tableModel = new DefaultTableModel(AdminController.search(1, field1.getText()), AdminController.columnNames);
        table.setModel(tableModel);
        // 隐藏列
        CommonUtil.hide(table, 2);
    }
}
