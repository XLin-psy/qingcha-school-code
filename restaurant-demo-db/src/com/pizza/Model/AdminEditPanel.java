package com.pizza.Model;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;

import com.pizza.Controller.AdminController;
import com.pizza.View.AdminView;
import com.pizza.View.AdminTableView;
import com.pizza.util.SystemVerifier;

/**
 * 添加和修改数据的表单页
 */
public class AdminEditPanel extends JInternalFrame {

    public AdminEditPanel(Object id) {
        super("添加管理员", true, true, true, true);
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
        box1.add(new JLabel("用户名："));
        JTextField field1 = new JTextField(10);
        field1.setInputVerifier(SystemVerifier.emptyVerify("用户名", 2, null));
        box1.add(field1);
        box.add(box1);
        box.add(Box.createVerticalStrut(5));

        JButton btn = new JButton("提交");
        Box boxBtn = Box.createHorizontalBox();
        boxBtn.add(Box.createHorizontalStrut(40));
        boxBtn.add(btn);
        box.add(boxBtn);

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!field1.getInputVerifier().verify(field1)) {
                    return;
                }
                if (AdminController.getUser(field1.getText()) != null) {
                    JOptionPane.showMessageDialog(btn.getParent(), "用户名已存在", "系统提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // 读取表单中的数据，封装对象，字段顺序必须和DAO中的columnNames对应
                Object[] data = new Object[] {id, field1.getText(), "000000"};
                AdminController.add(data);
                // 回到列表页
                AdminView.setContent(new AdminTableView());
            }
        });

    }
}
