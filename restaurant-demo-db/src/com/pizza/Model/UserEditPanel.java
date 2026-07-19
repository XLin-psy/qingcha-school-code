package com.pizza.Model;

import com.pizza.Controller.UserController;
import com.pizza.View.AdminView;
import com.pizza.View.UserTableView;
import com.pizza.util.SystemVerifier;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 修改用户信息页

 */
public class UserEditPanel extends JInternalFrame {
    public UserEditPanel(Object id) {
        super("用户信息", true, true, true, true);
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
        field1.setInputVerifier(SystemVerifier.emptyVerify("用户名", 4, null));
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

        Box box3 = Box.createHorizontalBox();
        box3.add(new JLabel("性    别："));
        box3.add(Box.createHorizontalStrut(20));

        JRadioButton maleRadio = new JRadioButton("男", true);// 只传了两个参数
        JRadioButton femaleRadio = new JRadioButton("女");
        box3.add(maleRadio);
        box3.add(femaleRadio);
        box3.add(Box.createHorizontalStrut(20));
        box.add(box3);

        maleRadio.setOpaque(false);
        maleRadio.setFocusPainted(false);
        femaleRadio.setOpaque(false);
        femaleRadio.setFocusPainted(false);

        ButtonGroup group = new ButtonGroup();// 创建一个按钮组
        group.add(maleRadio);
        group.add(femaleRadio);
        box.add(Box.createVerticalStrut(15));

        JButton btn = new JButton("提交");
        Box boxBtn = Box.createHorizontalBox();
        boxBtn.add(Box.createHorizontalStrut(40));
        boxBtn.add(btn);
        box.add(boxBtn);
        // 修改
        if (id != null) {
            Object[] user = UserController.findById(id);
            field1.setText((String)user[1]);
            field1.setEnabled(false);
            field2.setText((String)user[3]);
            if ("男".equals(user[4])) {
                maleRadio.setSelected(true);
            } else {
                femaleRadio.setSelected(true);
            }
        }

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!field1.getInputVerifier().verify(field1) || !field2.getInputVerifier().verify(field2)) {
                    return;
                }
                // 读取表单中的数据，封装对象，字段顺序必须和DAO中的columnNames对应
                Object[] data =
                    new Object[] {id, field1.getText(), "000000", field2.getText(), maleRadio.isSelected() ? "男" : "女"};
                if (id == null) {
                    if (UserController.getUser(field1.getText()) != null) {
                        JOptionPane.showMessageDialog(btn.getParent(), "用户名已存在", "系统提示", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    UserController.add(data);
                } else {
                    UserController.update(id, data);
                }
                AdminView.setContent(new UserTableView());
            }
        });

    }
}
