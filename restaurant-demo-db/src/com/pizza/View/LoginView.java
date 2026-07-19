package com.pizza.View;

import com.pizza.Controller.AdminController;
import com.pizza.Controller.UserController;
import com.pizza.MainFrame;
import com.pizza.pojo.User;
import com.pizza.util.SystemConstants;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 登录面板

 */
public class LoginView extends JPanel {

    public LoginView() {
        this.setBounds(0, 0, SystemConstants.FRAME_WIDTH, SystemConstants.FRAME_HEIGHT);
        this.setLayout(null);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D)g;
                g2.drawImage(new ImageIcon(this.getClass().getResource("/images/arg.png")).getImage(), 0, 0, getWidth(),
                    getHeight(), null);
            }
        };
        panel.setBounds(200, 100, 500, 300);
        this.add(panel);

        Box box = Box.createVerticalBox();
        panel.add(box);
        box.add(Box.createVerticalStrut(15));

        Box box0 = Box.createHorizontalBox();
        JLabel title = new JLabel("披萨点餐系统");
        title.setFont(new Font("微软雅黑", Font.BOLD, 30));
        box0.add(title);
        box.add(box0);
        box.add(Box.createVerticalStrut(20));

        Font font = new Font("微软雅黑", Font.BOLD, 20);
        Border border = BorderFactory.createLoweredBevelBorder();

        Box box1 = Box.createHorizontalBox();
        JLabel nameLabel = new JLabel("账  号：");
        nameLabel.setFont(font);
        box1.add(nameLabel);
        JTextField nameField = new JTextField(15);
        nameField.setBorder(border);
        box1.add(nameField);
        box.add(box1);

        box.add(Box.createVerticalStrut(15));

        Box box2 = Box.createHorizontalBox();
        JLabel pwdLabel = new JLabel("密  码：");
        pwdLabel.setFont(font);
        box2.add(pwdLabel);
        JPasswordField pwdField = new JPasswordField(15);
        pwdField.setBorder(border);
        box2.add(pwdField);
        box.add(box2);

        box.add(Box.createVerticalStrut(15));

        // 如果做权限划分就加这个身份按钮
        // -------权限按钮开始--------
        JRadioButton adminRadio = new JRadioButton("管理员", true);// 只传了两个参数
        JRadioButton commonRadio = new JRadioButton("用户");
        adminRadio.setFont(font);// 字体
        adminRadio.setOpaque(false);
        adminRadio.setFocusPainted(false);
        commonRadio.setFont(font);
        commonRadio.setOpaque(false);
        commonRadio.setFocusPainted(false);

        ButtonGroup group = new ButtonGroup();// 创建一个按钮组
        group.add(adminRadio);
        group.add(commonRadio);
        Box box3 = Box.createHorizontalBox();
        box3.add(adminRadio);
        box3.add(commonRadio);
        box.add(box3);
        box.add(Box.createVerticalStrut(15));

        // -------权限按钮结束--------

        JButton loginBtn = new JButton();
        Image login = new ImageIcon(this.getClass().getResource("/images/log_btn.png")).getImage()
            .getScaledInstance(110, 60, Image.SCALE_DEFAULT);
        loginBtn.setIcon(new ImageIcon(login));
        loginBtn.setBorderPainted(false);
        loginBtn.setOpaque(false);
        loginBtn.setContentAreaFilled(false);
        loginBtn.setBorder(null);

        Box box4 = Box.createHorizontalBox();
        box4.add(loginBtn);
        box.add(box4);

        loginBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String username = nameField.getText();
                String password = new String(pwdField.getPassword());
                User user = null;
                JPanel panel = null;
                if (adminRadio.isSelected()) {
                    user = AdminController.getUser(username);
                    panel = new AdminView();
                } else if (commonRadio.isSelected()) {
                    user = UserController.getUser(username);
                    panel = new UserView();
                }
                if (user == null || !user.getPassword().equals(password)) {
                    JOptionPane.showMessageDialog(loginBtn.getParent(), "用户名或密码错误", "系统提示",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    MainFrame.setContent(panel);
                    MainFrame.user = user;
                }
            }
        });
    }

    // 不要背景就把这个方法注释掉
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D)g;
        g2.drawImage(new ImageIcon(this.getClass().getResource("/images/bg.png")).getImage(), 0, 0, getWidth(),
            getHeight(), null);
    }
}
