package com.pizza.Model;

import com.pizza.Controller.IngredientController;
import com.pizza.View.AdminView;
import com.pizza.View.IngredientTableView;
import com.pizza.util.SystemVerifier;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 修改原材料页
 */
public class IngredientEditPanel extends JInternalFrame {
    public IngredientEditPanel(Object id) {
        super("编辑原材料", true, true, true, true);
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
        box2.add(new JLabel("数量："));
        JTextField field2 = new JTextField(10);
        field2.setInputVerifier(SystemVerifier.doubleVerify("数量", 0.1, null, "1"));
        box2.add(field2);
        box.add(box2);
        box.add(Box.createVerticalStrut(5));

        Box box3 = Box.createHorizontalBox();
        box3.add(new JLabel("单位："));
        JTextField field3 = new JTextField(10);
        field3.setInputVerifier(SystemVerifier.emptyVerify("单位", 2, null));
        box3.add(field3);
        box.add(box3);
        box.add(Box.createVerticalStrut(5));

        Box box4 = Box.createHorizontalBox();
        box4.add(new JLabel("供应商："));
        JTextField field4 = new JTextField(10);
        field4.setInputVerifier(SystemVerifier.emptyVerify("供应商", 2, null));
        box4.add(field4);
        box.add(box4);
        box.add(Box.createVerticalStrut(5));

        Box box5 = Box.createHorizontalBox();
        box5.add(new JLabel("状态："));
        JComboBox<String> field5 = new JComboBox<>();
        field5.addItem("可用");
        field5.addItem("不可用");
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
            Object[] data = IngredientController.findById(id);
            field1.setText(data[1].toString());
            field2.setText(data[2].toString());
            field3.setText(data[3].toString());
            field4.setText(data[4].toString());
            field5.setSelectedItem(data[5].toString());
        }

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!field1.getInputVerifier().verify(field1) || !field2.getInputVerifier().verify(field2) || !field3.getInputVerifier().verify(field3) || !field4.getInputVerifier().verify(field4)) {
                    return;
                }
                // 读取表单中的数据，封装对象，字段顺序必须和DAO中的columnNames对应
                Object[] data = new Object[] {id, field1.getText(), field2.getText(), field3.getText(), field4.getText(), field5.getSelectedItem()};

                if (id == null) {// 添加
                    IngredientController.add(data);
                } else {// 修改
                    IngredientController.update(id, data);
                }
                // 回到列表页
                AdminView.setContent(new IngredientTableView());
            }
        });

    }
}
