package com.pizza.View;

import com.pizza.Controller.AdminController;
import com.pizza.Controller.UserController;
import com.pizza.MainFrame;
import com.pizza.util.SystemVerifier;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 修改密码页

 */
public class PasswordView extends JInternalFrame {
    public PasswordView() {
        super("修改密码", true, true, true, true);
        // 显示内部窗口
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
        box1.add(new JLabel("原始密码："));
        JPasswordField pwdField = new JPasswordField(15);
        pwdField.setInputVerifier(SystemVerifier.emptyVerify("原始密码", 6, 20));
        box1.add(pwdField);
        box.add(box1);
        box.add(Box.createVerticalStrut(15));

        Box box2 = Box.createHorizontalBox();
        box2.add(new JLabel("新  密  码："));
        JPasswordField newField = new JPasswordField(15);
        newField.setInputVerifier(SystemVerifier.emptyVerify("密码", 6, 20));
        box2.add(newField);
        box.add(box2);
        box.add(Box.createVerticalStrut(15));

        Box box3 = Box.createHorizontalBox();
        box3.add(new JLabel("确认密码："));
        JPasswordField repwdField = new JPasswordField(15);
        repwdField.setInputVerifier(SystemVerifier.emptyVerify("确认密码", 6, 20));
        box3.add(repwdField);
        box.add(box3);
        box.add(Box.createVerticalStrut(15));

        Box box4 = Box.createHorizontalBox();
        box4.add(Box.createHorizontalStrut(30));
        JButton btn = new JButton("提交");
        box4.add(btn);
        box.add(box4);

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // 校验输入
                if (!pwdField.getInputVerifier().verify(pwdField) || !newField.getInputVerifier().verify(newField)
                    || !repwdField.getInputVerifier().verify(repwdField)) {
                    return;
                }
                String password = new String(pwdField.getPassword());// 原始密码
                String newpwd = new String(newField.getPassword());// 新密码
                String repwd = new String(repwdField.getPassword());// 确认密码

                if (!newpwd.equals(repwd)) {
                    JOptionPane.showMessageDialog(btn.getParent(), "两次输入密码不一致", "系统提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (!password.equals(MainFrame.user.getPassword())) {
                    JOptionPane.showMessageDialog(btn.getParent(), "原始密码错误", "系统提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                switch (MainFrame.user.getType()) {
                    case 1:// 管理员
                        AdminController.updatePassword(MainFrame.user.getId(), newpwd);
                        break;
                    case 2:// 服务员
                        UserController.updatePassword(MainFrame.user.getId(), newpwd);
                        break;
                }
                JOptionPane.showMessageDialog(btn.getParent(), "修改成功，请重新登录", "系统提示", JOptionPane.INFORMATION_MESSAGE);
                MainFrame.frame.setContentPane(new LoginView());
            }
        });
    }
}
