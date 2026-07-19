package com.aaa.frame.admin;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;

import com.aaa.frame.LoginPanel;
import com.aaa.frame.MainFrame;
import com.aaa.frame.PasswordPanel;
import com.aaa.util.SystemConstants;

/**
 * 管理员登录后的界面
 */
public class AdminPanel extends JPanel {
    private static JDesktopPane contentPanel = new JDesktopPane();// 主面板，比如表格之类的都在这里

    public AdminPanel() {
        this.setBounds(0, 0, SystemConstants.FRAME_WIDTH, SystemConstants.FRAME_HEIGHT);
        this.setLayout(new BorderLayout());
        this.setVisible(true);

        JMenuBar menuBar = new JMenuBar();// 菜单栏的容器
        menuBar.setBounds(0, 0, SystemConstants.FRAME_WIDTH, 50);// 菜单栏
        this.add(menuBar, BorderLayout.NORTH);// 上(北)

        contentPanel.removeAll();
        contentPanel.repaint();
        this.add(contentPanel, BorderLayout.CENTER);// 中间

        JMenu paymentMenu = new JMenu("结账");// 一级菜单
        JMenu tableMenu = new JMenu("餐厅管理");// 一级菜单
        JMenu categoryMenu = new JMenu("菜品分类");// 一级菜单
        JMenu dishMenu = new JMenu("菜品管理");// 一级菜单
        JMenu orderMenu = new JMenu("订单中心");// 一级菜单
        JMenu customerMenu = new JMenu("会员管理");// 一级菜单
        JMenu userMenu = new JMenu("用户管理");// 一级菜单
        JMenu adminMenu = new JMenu("管理员管理");// 一级菜单
        JMenu systemMenu = new JMenu("系统管理");// 一级菜单
        menuBar.add(paymentMenu);// 将一级菜单放入容器
        menuBar.add(tableMenu);
        menuBar.add(categoryMenu);
        menuBar.add(dishMenu);
        menuBar.add(orderMenu);
        menuBar.add(customerMenu);
        menuBar.add(userMenu);
        menuBar.add(adminMenu);
        menuBar.add(systemMenu);
        JMenuItem passwordMenu = new JMenuItem("修改密码");// 二级菜单1
        JMenuItem logoutMenu = new JMenuItem("退出登录");// 二级菜单2
        systemMenu.add(passwordMenu);
        systemMenu.add(logoutMenu);

        paymentMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new PaymentPanel());
            }
        });
        tableMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new TablePanel());
            }
        });
        adminMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new AdminTablePanel());
            }
        });
        categoryMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new CategoryTablePanel());
            }
        });
        dishMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new DishTablePanel());
            }
        });
        orderMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new OrderTablePanel());
            }
        });
        customerMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new CustomerTablePanel());
            }
        });
        userMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new UserTablePanel());
            }
        });
        passwordMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new PasswordPanel());
            }
        });
        logoutMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                contentPanel.removeAll();// 重新绘制窗口
                contentPanel.repaint();
                MainFrame.setContent(new LoginPanel());
            }
        });

    }

    public static void setContent(JInternalFrame internalFrame) {
        internalFrame.setSize(SystemConstants.FRAME_WIDTH - 15, SystemConstants.FRAME_HEIGHT - 60);
        // 显示内部窗口
        internalFrame.setVisible(true);
        contentPanel.removeAll();// 重新绘制窗口
        contentPanel.repaint();
        contentPanel.add(internalFrame);
    }
}
