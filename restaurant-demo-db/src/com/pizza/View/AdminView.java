package com.pizza.View;

import com.pizza.MainFrame;
import com.pizza.util.SystemConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 管理员登录后的界面
 */
public class AdminView extends JPanel {
    private static JDesktopPane contentPanel = new JDesktopPane();// 主面板，比如表格之类的都在这里

    public AdminView() {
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

        // 添加原材料管理菜单
        JMenu ingredientMenu = new JMenu("原材料管理");// 一级菜单
        menuBar.add(paymentMenu);// 将一级菜单放入容器
        menuBar.add(tableMenu);
        menuBar.add(categoryMenu);
        menuBar.add(dishMenu);
        menuBar.add(orderMenu);
        menuBar.add(customerMenu);
        menuBar.add(userMenu);
        menuBar.add(adminMenu);
        menuBar.add(ingredientMenu); // 添加原材料管理菜单
        menuBar.add(systemMenu);

        JMenuItem passwordMenu = new JMenuItem("修改密码");// 二级菜单1
        JMenuItem logoutMenu = new JMenuItem("退出登录");// 二级菜单2
        systemMenu.add(passwordMenu);
        systemMenu.add(logoutMenu);

        paymentMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new PaymentView());
            }
        });
        tableMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new TableView());
            }
        });
        adminMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new AdminTableView());
            }
        });
        categoryMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new CategoryTableView());
            }
        });
        dishMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new DishTableView());
            }
        });
        orderMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new OrderTableView());
            }
        });
        customerMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new CustomerTableView());
            }
        });
        userMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new UserTableView());
            }
        });

        // 添加原材料管理菜单的事件处理
        ingredientMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setContent(new IngredientTableView());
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
                contentPanel.removeAll();// 重新绘制窗口
                contentPanel.repaint();
                MainFrame.setContent(new LoginView());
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
