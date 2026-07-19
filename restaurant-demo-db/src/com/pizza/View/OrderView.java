package com.pizza.View;

import com.pizza.Controller.*;
import com.pizza.pojo.ComboItem;
import com.pizza.util.CommonUtil;
import com.pizza.util.SystemConstants;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 点菜页

 */
public class OrderView extends JInternalFrame {
    // 查询条件
    private JTextField field1 = new JTextField(8);// 菜名
    private JComboBox<ComboItem> field2 = new JComboBox();// 分类
    private BigDecimal totalAmount = BigDecimal.ZERO;// 总金额
    private JLabel countLabel = new JLabel("金额：￥0.0元");
    // 菜单表格
    private JTable table = new JTable() {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    // 已点菜列表
    private JTable dishTable = new JTable() {
        public boolean isCellEditable(int row, int column) {
            return column == 3;
        }

        @Override
        public void setValueAt(Object newValue, int row, int column) {
            // 除了数量，都是只读
            if (column != 3) {
                super.setValueAt(newValue, row, column);
                return;
            }
            Object oldValue = getValueAt(row, column);
            try {
                Integer num = Integer.parseInt(newValue.toString());
                super.setValueAt(num, row, column);
                int id = (int)getValueAt(row, 0);
                // 数量大于0就修改数量，小于等于0就移除
                if (num <= 0) {
                    CartController.remove(id);
                } else {
                    Object[] cart = CartController.findById(id);
                    cart[3] = num;
                    CartController.update(id, cart);
                }
                calculate();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this.getParent(), "数量必须是整数", "系统提示", JOptionPane.WARNING_MESSAGE);
                super.setValueAt(oldValue, row, column);
            }
        }
    };

    public OrderView(String tableId) {
        super("点菜", true, true, true, true);
        // 显示内部窗口
        this.setVisible(true);
        // 清空购物车
        CartController.data.clear();
        // 左半部分
        JPanel left = new JPanel(new BorderLayout());
        // 右半部分
        JPanel right = new JPanel(new BorderLayout());

        this.add(left, BorderLayout.CENTER);
        this.add(right, BorderLayout.EAST);

        left.setBorder(BorderFactory.createTitledBorder("菜品"));

        // 顶部操作栏
        JPanel topPanel = new JPanel();
        left.add(topPanel, BorderLayout.NORTH);
        topPanel.add(new JLabel("类型："));
        topPanel.add(field2);
        topPanel.add(new JLabel("菜名："));
        topPanel.add(field1);

        // 菜品分类列表
        field2.addItem(new ComboItem(null, ""));
        Object[][] categories = CategoryController.search(1, "");
        for (Object[] category : categories) {
            field2.addItem(new ComboItem((Integer)category[0], (String)category[1]));
        }

        JButton searchBtn = new JButton("查询");
        topPanel.add(searchBtn);
        JButton orderBtn = new JButton("添加");
        topPanel.add(orderBtn);

        // 菜品表格面板
        JPanel panel = new JPanel(new BorderLayout());
        left.add(panel, BorderLayout.CENTER);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(table.getTableHeader(), BorderLayout.NORTH);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // 单选

        // 右边已点菜品（购物车）部分
        Box rightBox = Box.createVerticalBox();  //组合模式，使用Box构建复杂的UI布局。
                                                // 核心思想是将对象组合成树形结构以表示“部分-整体”的层次结构，使得客户端可以统一地处理单个对象和组合对象
                                               //Box 类是 JComponent 的子类，可以用来创建水平或垂直的容器。
                                               //通过 Box.createVerticalBox() 和 Box.createHorizontalBox() 创建垂直和水平的布局容器。
                                              //这些 Box 容器可以包含其他 Box 容器、按钮、标签等组件，形成一个树形结构。
        rightBox.add(Box.createVerticalStrut(5));
        right.add(rightBox, BorderLayout.NORTH);
        Box tableBox = Box.createHorizontalBox();
        rightBox.add(tableBox);
        tableBox.add(Box.createHorizontalStrut(90));
        tableBox.add(new JLabel("餐厅："));
        Object[] temp = TableController.findById(tableId);
        tableBox.add(new JLabel((String)temp[0]));
        tableBox.add(Box.createHorizontalStrut(5));
        JButton openBtn = new JButton("创建订单");
        tableBox.add(openBtn);
        tableBox.add(Box.createHorizontalStrut(5));
        JButton closeBtn = new JButton("订单完成");
        tableBox.add(closeBtn);
        tableBox.add(Box.createHorizontalStrut(90));
        rightBox.add(Box.createVerticalStrut(5));

        // 购物车表格面板
        JPanel dishPanel = new JPanel(new BorderLayout());//组合模式，使用JPanel构建复杂的UI布局。
        dishPanel.setPreferredSize(new Dimension(250, 250));
        dishPanel.add(dishTable.getTableHeader(), BorderLayout.NORTH);
        dishPanel.add(dishTable, BorderLayout.CENTER);
        dishTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // 单选
        rightBox.add(new JScrollPane(dishPanel));// 滚动秒模板

        Box box1 = Box.createHorizontalBox();
        JButton add = new JButton("数量+");
        JButton minus = new JButton("数量-");
        JButton remove = new JButton("移除");
        JButton clear = new JButton("清空");

        box1.add(Box.createHorizontalStrut(5));
        box1.add(add);
        box1.add(Box.createHorizontalStrut(5));
        box1.add(minus);
        box1.add(Box.createHorizontalStrut(5));
        box1.add(remove);
        box1.add(Box.createHorizontalStrut(5));
        box1.add(clear);
        box1.add(Box.createHorizontalStrut(5));
        rightBox.add(Box.createVerticalStrut(5));
        rightBox.add(box1);

        Box box2 = Box.createHorizontalBox();
        box2.setPreferredSize(new Dimension(250, 100));
        rightBox.add(box2);
        box2.setBorder(BorderFactory.createTitledBorder("自定义披萨和饮料样式"));
        JTextArea remark = new JTextArea();
        box2.add(remark);
        JButton submit = new JButton("下单");
        rightBox.add(Box.createVerticalStrut(5));
        Box box3 = Box.createHorizontalBox();
        rightBox.add(box3);
        countLabel.setFont(new Font("DIALOG", 0, 20));
        box3.add(countLabel);
        box3.add(Box.createHorizontalStrut(120));
        box3.add(submit);

        // 初始化数据
        search();
        calculate();
        // 点击查询按钮的事件
        searchBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                search();
            }
        });

        openBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                Object[][] orders =
                    OrderController.searchMulti(new int[] {1, 4}, new String[] {tableId, SystemConstants.ORDER_CREATED});
                if (orders.length > 0) {
                    JOptionPane.showMessageDialog(null, "订单未完成", "系统提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (SystemConstants.TABLE_BUSY.equals(temp[3])) {
                    JOptionPane.showMessageDialog(null, "订单已创建", "系统提示", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                temp[3] = SystemConstants.TABLE_BUSY;
                TableController.update(tableId, temp);
                JOptionPane.showMessageDialog(null, "订单创建成功", "系统提示", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        closeBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                Object[][] orders =
                    OrderController.searchMulti(new int[] {1, 4}, new String[] {tableId, SystemConstants.ORDER_CREATED});
                if (orders.length > 0) {
                    JOptionPane.showMessageDialog(null, "订单未结", "系统提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                temp[3] = SystemConstants.TABLE_EMPTY;
                TableController.update(tableId, temp);
                // 清空购物车(已点但未下单)
                CartController.data.clear();
                calculate();
                JOptionPane.showMessageDialog(null, "订单完成", "系统提示", JOptionPane.INFORMATION_MESSAGE);
                UserView.setContent(new UserRestaurantView());
            }
        });
        // 点击添加按钮
        orderBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = table.getSelectedRow();
                if (rowNum <= -1) {
                    return;
                }
                if (SystemConstants.TABLE_EMPTY.equals(temp[3])) {
                    JOptionPane.showMessageDialog(null, "请先创建订单", "系统提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (SystemConstants.DISH_SOLD_OUT.equals(table.getValueAt(rowNum, 6))) {
                    JOptionPane.showMessageDialog(null, "该菜品已售罄", "系统提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // 如果已经点了，就追加数量，否则加入购物车
                int id = (int)table.getValueAt(rowNum, 0);
                Object[] cart = CartController.findById(id);
                if (cart != null) {
                    cart[3] = (int)cart[3] + 1;
                    CartController.update(id, cart);
                } else {
                    Object[] dish = DishController.findById(id);
                    CartController.add(new Object[] {dish[0], dish[1], dish[2], 1});
                }
                calculate();
            }
        });
        // 数量+1
        add.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = dishTable.getSelectedRow();
                if (rowNum <= -1) {
                    return;
                }
                int id = (int)dishTable.getValueAt(rowNum, 0);
                Object[] cart = CartController.findById(id);
                cart[3] = (int)cart[3] + 1;
                CartController.update(id, cart);
                calculate();
                // 点按钮时表格失去焦点，重新设置选中状态
                dishTable.setRowSelectionInterval(rowNum, rowNum);
            }
        });
        // 数量-1
        minus.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = dishTable.getSelectedRow();
                if (rowNum <= -1) {
                    return;
                }
                int id = (int)dishTable.getValueAt(rowNum, 0);
                Object[] cart = CartController.findById(id);
                if ((int)cart[3] - 1 > 0) {
                    cart[3] = (int)cart[3] - 1;
                    CartController.update(id, cart);
                    calculate();
                    dishTable.setRowSelectionInterval(rowNum, rowNum);
                } else {// 数量<=0时从购物车移除
                    CartController.remove(id);
                    calculate();
                }
            }
        });
        // 移除
        remove.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = dishTable.getSelectedRow();
                if (rowNum <= -1) {
                    return;
                }
                int id = (int)dishTable.getValueAt(rowNum, 0);
                CartController.remove(id);
                calculate();
            }
        });
        // 清空
        clear.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                CartController.data.clear();
                calculate();
            }
        });
        // 下单
        submit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (CartController.data.size() <= 0) {
                    return;
                }
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                // 先查一下有没有未结算订单，如果有，代表本次是加菜
                Object[][] orders =
                    OrderController.searchMulti(new int[] {1, 4}, new String[] {tableId, SystemConstants.ORDER_CREATED});
                Object[] order = null;
                if (orders.length == 0) {// 初次下单
                    order = new Object[] {null, tableId, format.format(new Date()), totalAmount.doubleValue(),
                        SystemConstants.ORDER_CREATED, remark.getText(), 0.0, null};
                } else {// 加菜
                    order = orders[0];
                    // 加菜需要把本次点单金额追加到订单总金额中
                    order[3] = totalAmount.add(new BigDecimal(order[3].toString()))
                        .setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
                }
                // 计算每个菜的金额
                List<Object[]> items = new ArrayList<>();
                for (Object[] datum : CartController.data) {
                    double amount = new BigDecimal(datum[2].toString()).multiply(new BigDecimal(datum[3].toString()))
                        .setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
                    items.add(new Object[] {null, datum[1], datum[2], datum[3], amount, null});
                }
                // 下单
                OrderController.add(order, items);
                CartController.data.clear();
                UserView.setContent(new UserRestaurantView());
            }
        });
    }

    // 查询的方法
    private void search() {
        ComboItem item = (ComboItem)field2.getSelectedItem();
        // 查的是哪一列DAO.search的第一个参数就传对应的索引，索引和DAO的columnNames对应
        TableModel tableModel = new DefaultTableModel(
            DishController.searchMulti(new int[] {1, 3},
                new String[] {field1.getText(), item.getId() == null ? "" : item.getId().toString()}),
            DishController.columnNames);
        table.setModel(tableModel);
        // 隐藏列
        CommonUtil.hide(table, 0, 3);
    }

    // 计算价格
    public void calculate() {
        totalAmount = BigDecimal.ZERO;
        for (Object[] d : CartController.data) {
            totalAmount = totalAmount.add(new BigDecimal(d[2].toString()).multiply(new BigDecimal(d[3].toString()))
                .setScale(2, BigDecimal.ROUND_HALF_UP));
        }
        countLabel.setText("金额：￥" + totalAmount + "元");
        TableModel tableModel = new DefaultTableModel(CommonUtil.toArray(CartController.data), CartController.columnNames);
        dishTable.setModel(tableModel);
        CommonUtil.hide(dishTable, 0);
    }
}
