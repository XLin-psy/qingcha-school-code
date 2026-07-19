package com.pizza.View;

import com.pizza.MainFrame;
import com.pizza.util.SystemConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 普通用户登录后的界面
 */
public class UserView extends JPanel {
    private static JDesktopPane contentPanel = new JDesktopPane(); // 主面板，比如表格之类的都在这里
    private static UserView instance; // 单例实例，单例特点单例模式的关键点
                                               //私有化构造函数：防止外部通过 new 关键字创建实例。
                                               //静态实例变量：保存唯一的类实例。
                                               //静态方法获取实例：提供全局访问点来获取唯一实例。
    // 私有化构造函数
    UserView() {
        this.setBounds(0, 0, SystemConstants.FRAME_WIDTH, SystemConstants.FRAME_HEIGHT);
        this.setLayout(new BorderLayout());
        this.setVisible(true);

        JMenuBar menuBar = new JMenuBar(); // 菜单栏的容器
        menuBar.setBounds(0, 0, SystemConstants.FRAME_WIDTH, 50); // 菜单栏
        this.add(menuBar, BorderLayout.NORTH); // 上(北)

        contentPanel.removeAll();
        contentPanel.repaint();
        this.add(contentPanel, BorderLayout.CENTER); // 中间

        JMenu parentMenu = new JMenu("点菜"); // 一级菜单1
        JMenu payMenu = new JMenu("结账"); // 一级菜单1
        JMenu systemMenu = new JMenu("系统管理"); // 一级菜单2
        menuBar.add(parentMenu); // 将一级菜单放入容器
        menuBar.add(payMenu); // 将一级菜单放入容器
        menuBar.add(systemMenu);
        JMenuItem passwordMenu = new JMenuItem("修改密码"); // 二级菜单1
        JMenuItem logoutMenu = new JMenuItem("退出登录"); // 二级菜单2
        systemMenu.add(passwordMenu);
        systemMenu.add(logoutMenu);

        parentMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new UserRestaurantView());
            }
        });
        payMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new PaymentView());
            }
        });
        passwordMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new PasswordView());
            }
        });
        logoutMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                contentPanel.removeAll(); // 重新绘制窗口
                contentPanel.repaint();
                MainFrame.setContent(new LoginView());
            }
        });
    }

    // 提供静态方法获取实例
    public static UserView getInstance() {
        if (instance == null) {
            instance = new UserView();
        }
        return instance;
    }

    public static void setContent(JInternalFrame internalFrame) {
        internalFrame.setSize(SystemConstants.FRAME_WIDTH - 15, SystemConstants.FRAME_HEIGHT - 60);
        // 显示内部窗口
        internalFrame.setVisible(true);
        contentPanel.removeAll(); // 重新绘制窗口
        contentPanel.repaint();
        contentPanel.add(internalFrame);
    }
}
