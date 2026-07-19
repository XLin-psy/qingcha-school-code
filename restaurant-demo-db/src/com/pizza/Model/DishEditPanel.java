package com.pizza.Model;

import com.pizza.Controller.CategoryController;
import com.pizza.Controller.DishController;
import com.pizza.View.AdminView;
import com.pizza.View.DishTableView;
import com.pizza.pojo.ComboItem;
import com.pizza.util.SystemConstants;
import com.pizza.util.SystemVerifier;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 添加和修改菜品表单页

 */
public class DishEditPanel extends JInternalFrame {

    public DishEditPanel(Object id) {
        super("编辑菜品", true, true, true, true);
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
        box1.add(new JLabel("名称："));
        JTextField field1 = new JTextField(10);
        field1.setInputVerifier(SystemVerifier.emptyVerify("名称", 2, null));
        box1.add(field1);
        box.add(box1);
        box.add(Box.createVerticalStrut(5));

        Box box2 = Box.createHorizontalBox();
        box2.add(new JLabel("价格："));
        JTextField field2 = new JTextField(10);
        field2.setInputVerifier(SystemVerifier.doubleVerify("价格", 0.1, null, "1"));
        box2.add(field2);
        box.add(box2);
        box.add(Box.createVerticalStrut(5));

        Box box3 = Box.createHorizontalBox();
        box3.add(new JLabel("分类："));
        JComboBox<ComboItem> field3 = new JComboBox();
        Object[][] categories = CategoryController.search(1, "");
        for (Object[] category : categories) {
            field3.addItem(new ComboItem((Integer)category[0], (String)category[1]));
        }
        box3.add(field3);
        box.add(box3);
        box.add(Box.createVerticalStrut(5));

        Box box4 = Box.createHorizontalBox();
        box4.add(new JLabel("介绍："));
        JTextField field4 = new JTextField();
        box4.add(field4);
        box.add(box4);
        box.add(Box.createVerticalStrut(5));

        Box box5 = Box.createHorizontalBox();
        box5.add(new JLabel("状态："));
        JComboBox<String> field5 = new JComboBox<>();
        field5.addItem(SystemConstants.DISH_SELL);
        field5.addItem(SystemConstants.DISH_SOLD_OUT);
        box5.add(field5);
        box.add(box5);

        JButton btn = new JButton("提交");
        Box boxBtn = Box.createHorizontalBox();
        boxBtn.add(Box.createHorizontalStrut(40));
        boxBtn.add(btn);
        box.add(boxBtn);

        // 获取选中的id，当前页面是从列表页过来的，如果id是空的代表点的添加按钮，否则是修改按钮
        // 如果是修改功能，需要把原数据的内容回填到表单中
        if (id != null) {
            Object[] data = DishController.findById(id);
            field1.setText(data[1].toString());
            field2.setText(data[2].toString());
            field3.setSelectedItem(new ComboItem((Integer)data[3], (String)data[4]));
            field4.setText(data[5].toString());
            field5.setSelectedItem(data[6].toString());
        }

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!field1.getInputVerifier().verify(field1) || !field2.getInputVerifier().verify(field2)) {
                    return;
                }
                ComboItem item = (ComboItem)field3.getSelectedItem();
                // 读取表单中的数据，封装对象，字段顺序必须和DAO中的columnNames对应
                Object[] data = new Object[] {id, field1.getText(), field2.getText(), item.getId(), item.getName(),
                    field4.getText(), field5.getSelectedItem()};

                if (id == null) {// 添加
                    DishController.add(data);
                } else {// 修改
                    DishController.update(id, data);
                }
                // 回到列表页
                AdminView.setContent(new DishTableView());
            }
        });

    }
}
