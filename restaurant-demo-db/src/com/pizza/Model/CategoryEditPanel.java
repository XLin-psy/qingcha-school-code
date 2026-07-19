package com.pizza.Model;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;

import com.pizza.Controller.CategoryController;
import com.pizza.View.AdminView;
import com.pizza.View.CategoryTableView;
import com.pizza.util.SystemVerifier;

/**
 * 修改菜品分类页
 */
public class CategoryEditPanel extends JInternalFrame {
    public CategoryEditPanel(Object id) {
        super("编辑分类", true, true, true, true);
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
        box1.add(new JLabel("菜品分类："));
        JTextField field1 = new JTextField(10);
        field1.setInputVerifier(SystemVerifier.emptyVerify("菜品分类", 2, null));
        box1.add(field1);
        box.add(box1);
        box.add(Box.createVerticalStrut(5));

        JButton btn = new JButton("提交");
        Box boxBtn = Box.createHorizontalBox();
        boxBtn.add(Box.createHorizontalStrut(40));
        boxBtn.add(btn);
        box.add(boxBtn);
        // 修改
        if (id != null) {
            Object[] data = CategoryController.findById(id);
            field1.setText((String)data[1]);
        }

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!field1.getInputVerifier().verify(field1)) {
                    return;
                }
                // 读取表单中的数据，封装对象，字段顺序必须和DAO中的columnNames对应
                Object[] data = new Object[] {id, field1.getText()};
                if (id == null) {
                    CategoryController.add(data);
                } else {
                    CategoryController.update(id, data);
                }
                AdminView.setContent(new CategoryTableView());
            }
        });

    }
}
