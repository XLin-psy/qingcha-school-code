package com.pizza.View;

import com.pizza.Controller.TableController;
import com.pizza.util.SystemConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 餐厅页
 *
 *
 */
public class UserRestaurantView extends JInternalFrame {

    public UserRestaurantView() {
        super("餐厅", true, true, true, true);
        this.setSize(SystemConstants.FRAME_WIDTH, SystemConstants.FRAME_HEIGHT);
        // 设置网格布局行数和列数时，行数或者列数可以有一个为零。
        // 若rows为0，cols为3，则列数固定为3，行数不限，每行只能放3个控件或容器。
        // 若cols为0，rows为3，则行数固定为3，列数不限，且每行必定有控件，若组件个数不能整除行数，
        // 则除去最后一行外的所有行组件个数为：Math.ceil(组件个数/rows)。
        // 若组件数超过网格设定的个数，则布局管理器会自动增加网格个数，原则是保持行数不变。
        JPanel panel = new JPanel(new GridLayout(3, 4));
        panel.setSize(SystemConstants.FRAME_WIDTH, SystemConstants.FRAME_HEIGHT);

        Object[][] tables = TableController.searchMulti(new int[0], null);
        for (Object[] t : tables) {
            JButton button =
                new JButton("<html>餐厅号：" + t[0] + "<br>" + t[1] + " / " + t[2] + "<br>" + "状态：(" + t[3] + ")</html>");
            Font font = new Font("Arial", Font.BOLD, 20);
            button.setFont(font);
            button.setName(t[0].toString());
            // 不同状态设置不同背景色
            switch (t[3].toString()) {
                case SystemConstants.TABLE_BUSY:
                    button.setBackground(Color.GREEN);
                    break;
                case SystemConstants.TABLE_EMPTY:
                    button.setBackground(Color.GREEN);
                    break;
            }

            panel.add(button);
            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    UserView.setContent(new OrderView(button.getName()));
                }
            });
            panel.repaint();
            panel.revalidate();
        }

        this.add(panel, BorderLayout.CENTER);
        // 显示内部窗口
        this.setVisible(true);
    }
}
