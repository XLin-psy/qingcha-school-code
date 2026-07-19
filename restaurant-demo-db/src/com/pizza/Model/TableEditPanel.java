package com.pizza.Model;

import com.pizza.Controller.TableController;
import com.pizza.View.AdminView;
import com.pizza.View.TableView;
import com.pizza.util.SystemConstants;
import com.pizza.util.SystemVerifier;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class TableEditPanel extends JInternalFrame {

    public TableEditPanel(Object id) {
        super("编辑餐厅", true, true, true, true);
        this.setVisible(true);
        // 创建内容面板
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        // 设置内部窗口的内容面板
        this.add(panel);

        Box box = Box.createVerticalBox();
        panel.add(box);
        box.add(Box.createVerticalStrut(55));

        Box box1 = Box.createHorizontalBox();
        box1.add(new JLabel("餐厅号："));
        JTextField field1 = new JTextField(10);
        field1.setInputVerifier(SystemVerifier.emptyVerify("餐厅号", 2, null));
        box1.add(field1);
        box.add(box1);
        box.add(Box.createVerticalStrut(5));

        Box box2 = Box.createHorizontalBox();
        box2.add(new JLabel("店面类型："));
        JComboBox<String> field2 = new JComboBox();
        field2.addItem("连锁店");
        field2.addItem("总店");

        box2.add(field2);
        box.add(box2);
        box.add(Box.createVerticalStrut(5));

        Box box3 = Box.createHorizontalBox();
        box3.add(new JLabel("位置："));
        JTextField field3 = new JTextField(10);
        box3.add(field3);
        box.add(box3);
        box.add(Box.createVerticalStrut(5));

        Box box4 = Box.createHorizontalBox();
        box4.add(new JLabel("状态："));
        JTextField field4 = new JTextField(10);
        field4.setEditable(false);
        field4.setText(SystemConstants.TABLE_EMPTY);
        box4.add(field4);
        box.add(box4);
        box.add(Box.createVerticalStrut(5));

        JButton btn = new JButton("提交");
        Box boxBtn = Box.createHorizontalBox();
        boxBtn.add(Box.createHorizontalStrut(40));
        boxBtn.add(btn);
        box.add(boxBtn);

        // 获取选中的id，当前页面是从列表页过来的，如果id是空的代表点的添加按钮，否则是修改按钮
        // 如果是修改功能，需要把原数据的内容回填到表单中
        if (id != null) {
            Object[] data = TableController.findById(id);
            field1.setText(data[0].toString());
            field2.setSelectedItem(data[1].toString());
            field3.setText(data[2].toString());
            field4.setText(data[3].toString());
        }

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!field1.getInputVerifier().verify(field1)) {
                    return;
                }

                // 读取表单中的数据，封装对象，字段顺序必须和DAO中的columnNames对应
                Object[] data =
                    new Object[] {field1.getText(), field2.getSelectedItem(), field3.getText(), field4.getText()};

                if (id == null) {// 添加
                    if (TableController.findById(field1.getText()) != null) {
                        JOptionPane.showMessageDialog(btn.getParent(), "餐厅号已存在", "系统提示", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    TableController.add(data);
                } else {// 修改
                    TableController.update(id, data);
                }
                // 回到列表页
                AdminView.setContent(new TableView());
            }
        });
    }
}
