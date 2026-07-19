package com.pizza.Model;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;

import com.pizza.Controller.CustomerController;
import com.pizza.View.AdminView;
import com.pizza.View.CustomerTableView;
import com.pizza.util.SystemVerifier;

/**
 * 修改会员信息页

 */
public class CustomerEditPanel extends JInternalFrame {
    public CustomerEditPanel(Object id) {
        super("编辑会员", true, true, true, true);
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
        box1.add(new JLabel("手机号："));
        JTextField field1 = new JTextField(10);
        field1.setInputVerifier(SystemVerifier.emptyVerify("手机号", 11, 11));
        box1.add(field1);
        box.add(box1);
        box.add(Box.createVerticalStrut(5));

        Box box2 = Box.createHorizontalBox();
        box2.add(new JLabel("姓    名："));
        JTextField field2 = new JTextField(10);
        field2.setInputVerifier(SystemVerifier.emptyVerify("姓名", 2, null));
        box2.add(field2);
        box.add(box2);
        box.add(Box.createVerticalStrut(5));

        JButton btn = new JButton("提交");
        Box boxBtn = Box.createHorizontalBox();
        boxBtn.add(Box.createHorizontalStrut(40));
        boxBtn.add(btn);
        box.add(boxBtn);
        // 修改
        if (id != null) {
            Object[] user = CustomerController.findById(id);
            field1.setText((String)user[1]);
            field1.setEnabled(false);
            field2.setText((String)user[2]);
        }

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!field1.getInputVerifier().verify(field1) || !field2.getInputVerifier().verify(field2)) {
                    return;
                }
                // 读取表单中的数据，封装对象，字段顺序必须和DAO中的columnNames对应
                Object[] data = new Object[] {id, field1.getText(), field2.getText(), 0.0};
                if (id == null) {
                    Object[][] d = CustomerController.search(1, field1.getText());
                    if (d != null && d.length > 0) {
                        JOptionPane.showMessageDialog(btn.getParent(), "手机号已存在", "系统提示", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    CustomerController.add(data);
                } else {
                    Object[] d = CustomerController.findById(id);
                    data[3] = d[3];
                    CustomerController.update(id, data);
                }
                AdminView.setContent(new CustomerTableView());
            }
        });

    }
}
