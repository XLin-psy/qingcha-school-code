package com.pizza;

import com.pizza.View.LoginView;
import com.pizza.pojo.User;
import com.pizza.util.SystemConstants;

import javax.swing.*;

/**
 * 主面板，启动它
 */
public class MainFrame {
	public static final JFrame frame = new JFrame("披萨连锁店点单");
	public static User user;// 当前登录的用户

	public static void main(String[] args) {
		frame.setSize(SystemConstants.FRAME_WIDTH, SystemConstants.FRAME_HEIGHT);
		frame.setLayout(null);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.setContentPane(new LoginView());
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public static void setContent(JPanel panel) {
		frame.setContentPane(panel);
	}
}
