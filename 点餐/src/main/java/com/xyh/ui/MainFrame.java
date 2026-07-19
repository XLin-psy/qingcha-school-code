package com.xyh.ui;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainFrame extends JFrame {

	Map<String, List<MenuData>> menusMap = new HashMap<>();

	/**
	 * 仅供调试时使用
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			MainFrame frame = new MainFrame();
			frame.setVisible(true);
		});
	}

	public void initMenuDatas(){
		List<MenuData> list1 = new ArrayList<>();
		list1.add(new MenuData("用户信息" , new UserManager()));
		menusMap.put("用户管理", list1);

		List<MenuData> list2 = new ArrayList<>();
		list2.add(new MenuData("菜品信息" , new DishManager()));
		list2.add(new MenuData("订单信息" , new OrdersManager()));
		menusMap.put("餐馆管理", list2);
	}

	/**
	 * 构造方法，初始化界面
	 */
	public MainFrame() {
		initMenuDatas();
		//窗口标题
		setTitle("管理系统");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//最大化窗口
		setExtendedState(JFrame.MAXIMIZED_BOTH);

		JMenuBar menuBar = new JMenuBar();
		Font font = new Font("Microsoft YaHei UI" , Font.PLAIN, 18);
		menuBar.setFont(font);
		setJMenuBar(menuBar);

		for (String menuStr : menusMap.keySet()) {
			JMenu menu = new JMenu(menuStr);
			menu.setFont(font);
			menuBar.add(menu);

			List<MenuData> menuDatas = menusMap.get(menuStr);
			for (MenuData menuData : menuDatas) {
				JMenuItem menuItem = new JMenuItem(menuData.name);
				//单击编辑用户菜单事件响应
				menuItem.addActionListener(e -> visible(menuData));
				menuItem.setFont(font);
				menu.add(menuItem);
			}

		}

		JPanel contentPane = new JPanel();
		contentPane.setToolTipText("");
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);


		for (String s : menusMap.keySet()) {
			List<MenuData> menuDatas = menusMap.get(s);
			for (MenuData data : menuDatas) {
				JPanel panel = data.panel;
				contentPane.add(panel);
				panel.setVisible(false);
			}
		}
	}

	private void visible(MenuData menuData) {
		for (String s : menusMap.keySet()) {
			List<MenuData> menuDatas = menusMap.get(s);
			for (MenuData data : menuDatas) {
				JPanel panel = data.panel;
				panel.setVisible(data.equals(menuData));
			}
		}
	}

	static class MenuData{
		String name;
		JPanel panel;

		public MenuData(String name, JPanel panel) {
			this.name = name;
			this.panel = panel;
		}
	}

}
