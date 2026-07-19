package com.xyh.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;

import com.xyh.dao.UserDao;
import com.xyh.domain.User;
import com.xyh.util.StringUtils;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.util.List;

public class Login extends JFrame {

	private JFrame frame;
	private JPasswordField passwordField;
	private JTextField textField;
	private UserDao userDao = new UserDao();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login window = new Login();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Login() {
		frame = new JFrame();
		frame.getContentPane().setBackground(new Color(240, 240, 240));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JButton btnLogin = new JButton("登录");
		//单击登录按钮事件响应
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//获取账号和密码
				String name =textField.getText();
				String pwd=new String(passwordField.getPassword());

				if (name.equals("")) {
					JOptionPane.showMessageDialog(null,"账号不能为空！","账号错误",2);
					return;
				}
				//根据账号和密码查找记录
				List<User> list = userDao.list(new User(null, name, pwd));
				//没有找到相关记录，提示登录有误
				if(StringUtils.isEmpty(list)){
			  		JOptionPane.showMessageDialog(null,"账号或密码不正确!","登录错误",2);
			  		return;
			  	}
			  	//找到记录，进入主界面，参数为登录用户
			  	MainFrame mainframe = new MainFrame();
			  	mainframe.setVisible(true);
			  	dispose();
			}
		});
		btnLogin.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		btnLogin.setBounds(69, 174, 120, 50);
		frame.getContentPane().add(btnLogin);

		JButton btnCancel = new JButton("取消");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnCancel.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		btnCancel.setBounds(255, 170, 120, 50);
		frame.getContentPane().add(btnCancel);

		passwordField = new JPasswordField();
		passwordField.setBounds(160, 112, 153, 30);
		frame.getContentPane().add(passwordField);

		textField = new JTextField();
		textField.setBounds(160, 75, 153, 30);
		frame.getContentPane().add(textField);
		textField.setColumns(10);

		JLabel lblNewLabel = new JLabel("餐馆管理系统");
		lblNewLabel.setFont(new Font("微软雅黑", Font.PLAIN, 22));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setToolTipText("");
		lblNewLabel.setBounds(112, 10, 199, 61);
		frame.getContentPane().add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("账号：");
		lblNewLabel_1.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		lblNewLabel_1.setBounds(100, 75, 49, 29);
		frame.getContentPane().add(lblNewLabel_1);

		JLabel label = new JLabel("密码：");
		label.setFont(new Font("微软雅黑", Font.PLAIN, 16));
		label.setBounds(100, 112, 54, 30);
		frame.getContentPane().add(label);
	}
}
