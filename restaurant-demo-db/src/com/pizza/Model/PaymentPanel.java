package com.pizza.Model;

import com.pizza.Controller.CustomerController;
import com.pizza.Controller.OrderController;
import com.pizza.Controller.RecordController;
import com.pizza.Controller.TableController;
import com.pizza.util.CommonUtil;
import com.pizza.util.SystemConstants;
import com.pizza.util.SystemVerifier;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 结账
 */
public class PaymentPanel extends JInternalFrame {
    // 查询条件，要查哪一列，需要和DAO中的columnNames字段顺序对应
    private JComboBox<String> field1 = new JComboBox();
    private JTextField field2 = new JTextField("0");// 会员卡支付金额
    private JTextField field3 = new JTextField("0");// 现金支付金额
    private JTextField field4 = new JTextField("0");// 优惠金额
    private PaymentConfig paymentConfig = new PaymentConfig(BigDecimal.ZERO, null, BigDecimal.ZERO);// 支付配置
    private BigDecimal totalAmount = BigDecimal.ZERO;// 订单总金额
    private JTable orderTable = new JTable() {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };// 订单
    private JTable itemTable = new JTable() {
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
                if (num <= 0) {// 小于等于0移除
                    OrderController.removeItem(id);
                } else {
                    // 更新菜品数量和总价
                    Object[] item = OrderController.findItemById(id);
                    item[3] = num;
                    item[4] = new BigDecimal(item[2].toString()).multiply(new BigDecimal(item[3].toString()))
                            .setScale(2, BigDecimal.ROUND_HALF_UP);
                    OrderController.updateItem(id, item);
                }
                refresh();
                calculate();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this.getParent(), "数量必须是整数", "系统提示", JOptionPane.WARNING_MESSAGE);
                super.setValueAt(oldValue, row, column);
            }
        }
    };// 详情

    public PaymentPanel() {
        super("结账", true, true, true, true);
        this.setVisible(true);
        JPanel left = new JPanel(new BorderLayout());
        JPanel right = new JPanel(new BorderLayout());

        this.add(left, BorderLayout.CENTER);
        this.add(right, BorderLayout.EAST);

        left.setBorder(BorderFactory.createTitledBorder("账单"));
        // 桌台列表
        Object[][] tables = TableController.searchMulti(new int[0], null);
        for (Object[] t : tables) {
            field1.addItem(t[0].toString());
        }

        JPanel topPanel = new JPanel();
        left.add(topPanel, BorderLayout.NORTH);
        topPanel.add(field1);
        JButton searchBtn = new JButton("查询");
        topPanel.add(searchBtn);
        // 订单表面板
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(SystemConstants.FRAME_WIDTH, 350));
        panel.add(orderTable.getTableHeader(), BorderLayout.NORTH);
        panel.add(orderTable, BorderLayout.CENTER);
        left.add(panel, BorderLayout.CENTER);
        // 菜品列表面板
        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.setPreferredSize(new Dimension(SystemConstants.FRAME_WIDTH, 250));
        panel2.add(itemTable.getTableHeader(), BorderLayout.NORTH);
        panel2.add(new JScrollPane(itemTable), BorderLayout.CENTER);
        left.add(panel2, BorderLayout.SOUTH);

        Box rightBox = Box.createVerticalBox();
        right.add(rightBox, BorderLayout.NORTH);
        rightBox.add(Box.createHorizontalStrut(300));

        Box box0 = Box.createVerticalBox();
        box0.setBorder(BorderFactory.createTitledBorder("会员信息"));
        box0.add(Box.createVerticalStrut(5));
        rightBox.add(box0);

        Box box1 = Box.createHorizontalBox();
        box0.add(box1);
        box1.add(Box.createHorizontalStrut(5));
        box1.add(new JLabel("会员卡："));
        JTextField field1 = new JTextField(10);
        box1.add(field1);
        box1.add(Box.createHorizontalStrut(5));
        JButton btn1 = new JButton("查询");
        box1.add(btn1);
        box1.add(Box.createHorizontalStrut(5));
        rightBox.add(Box.createVerticalStrut(5));

        Box box2 = Box.createHorizontalBox();
        box0.add(box2);
        box2.add(new JLabel("会员信息："));
        JLabel label = new JLabel("--");
        box2.add(label);
        rightBox.add(Box.createVerticalStrut(5));

        Box box3 = Box.createHorizontalBox();
        rightBox.add(box3);
        box3.add(Box.createHorizontalStrut(5));
        box3.add(new JLabel("会员卡支付："));
        box3.add(field2);
        field2.setInputVerifier(SystemVerifier.doubleVerify("会员支付金额", 0.0, null, "0"));
        box3.add(Box.createHorizontalStrut(5));
        box3.add(new JLabel("元"));
        box3.add(Box.createHorizontalStrut(100));
        rightBox.add(Box.createVerticalStrut(5));

        Box box6 = Box.createHorizontalBox();
        rightBox.add(box6);
        box6.add(Box.createHorizontalStrut(5));
        box6.add(new JLabel("优 惠 金 额 ： "));
        box6.add(field4);
        field4.setInputVerifier(SystemVerifier.doubleVerify("优惠金额", 0.0, null, "0"));
        box6.add(Box.createHorizontalStrut(5));
        box6.add(new JLabel("元"));
        box6.add(Box.createHorizontalStrut(100));
        rightBox.add(Box.createVerticalStrut(5));

        Box box4 = Box.createHorizontalBox();
        rightBox.add(box4);
        box4.add(Box.createHorizontalStrut(5));
        box4.add(new JLabel("剩 余 应 付 ： "));
        box4.add(field3);
        field3.setInputVerifier(SystemVerifier.doubleVerify("现金支付金额", 0.0, null, "0"));
        field3.setEditable(false);
        box4.add(Box.createHorizontalStrut(5));
        box4.add(new JLabel("元"));
        box4.add(Box.createHorizontalStrut(100));
        rightBox.add(Box.createVerticalStrut(5));

        Box box5 = Box.createHorizontalBox();
        rightBox.add(box5);
        JButton pay = new JButton("结账");
        box5.add(pay);

        // 单选
        orderTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        itemTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        searchBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                search();
            }
        });
        btn1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (CommonUtil.isEmpty(field1.getText())) {
                    label.setText("--");
                    paymentConfig.setPayer(null);
                    return;
                }
                // 查询会员信息
                Object[][] customer = CustomerController.search(1, field1.getText());
                if (customer == null || customer.length <= 0) {
                    label.setText("--");
                    paymentConfig.setPayer(null);
                    JOptionPane.showMessageDialog(null, "会员信息不存在", "系统提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                paymentConfig.setPayer(customer[0]);
                paymentConfig.setBalance(new BigDecimal(paymentConfig.getPayer()[3].toString()));
                label.setText(paymentConfig.getPayer()[2] + " 余额：" + paymentConfig.getPayer()[3]);
                int rowNum = orderTable.getSelectedRow();
                if (rowNum < 0) {
                    return;
                }
                // 优先使用会员卡支付
                Double amount = (Double)orderTable.getValueAt(rowNum, 3);
                if ((double)paymentConfig.getBalance().doubleValue() > amount) {
                    field2.setText(amount.toString());
                    field3.setText("0");
                } else {// 余额不足时，剩余金额用现金支付
                    field2.setText(paymentConfig.getBalance().toString());
                    BigDecimal cash = new BigDecimal(amount.toString()).subtract(paymentConfig.getBalance())
                            .setScale(2, BigDecimal.ROUND_HALF_UP);
                    field3.setText(cash.toString());
                }
            }
        });
        orderTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                refresh();
            }
        });

        pay.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowNum = orderTable.getSelectedRow();
                if (rowNum < 0) {
                    return;
                }
                // 订单金额
                Double amount = (Double)orderTable.getValueAt(rowNum, 3);
                if (paymentConfig.getPayer() != null) {
                    if (paymentConfig.getBalance().doubleValue() < Double.parseDouble(field2.getText())) {
                        JOptionPane.showMessageDialog(null, "会员卡余额不足", "系统提示", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    if (Double.parseDouble(field2.getText()) > amount) {
                        JOptionPane.showMessageDialog(null, "支付金额不能大于订单金额", "系统提示", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                } else {
                    field2.setText("0");
                }
                if (Double.parseDouble(field4.getText()) > amount) {
                    JOptionPane.showMessageDialog(null, "优惠金额不能大于订单金额", "系统提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // 计算现金应支付金额=订单金额-会员支付金额
                BigDecimal cash = new BigDecimal(amount.toString()).subtract(new BigDecimal(field2.getText()))
                        .subtract(new BigDecimal(field4.getText())).setScale(2, BigDecimal.ROUND_HALF_UP);
                // 会员抵扣+优惠>订单金额，减少会员抵扣金额
                if (cash.doubleValue() < 0) {
                    BigDecimal b2 = new BigDecimal(field2.getText());
                    BigDecimal b4 = new BigDecimal(field4.getText());
                    // cash是负数
                    if (b2.doubleValue() >= -cash.doubleValue()) {
                        b2 = b2.add(cash).setScale(2, BigDecimal.ROUND_HALF_UP);
                        field2.setText(b2.toString());
                        cash = BigDecimal.ZERO;
                    }
                }
                field3.setText(cash.toString());
                // 打印小票信息
                Object[] order = OrderController.findById(orderTable.getValueAt(rowNum, 0));
                String info = "餐厅号：" + order[1] + "\n";
                info += order[2] + "\n<html><hr/>";
                Object[][] data2 = OrderController.findItems(order[0]);
                info += "<table><tr><td>菜品</td><td>单价</td><td>数量</td><td>金额</td></tr>";
                for (Object[] d : data2) {
                    info += "<tr><td>" + d[1] + "</td><td>" + d[2] + "</td><td>x" + d[3] + "</td><td>" + d[4]
                            + "</td></tr>";
                }
                info += "</table><hr/>";
                info += "总金额：￥" + order[3] + "</html>";
                info += "\n优惠：￥-" + field4.getText() + " 元\n";
                info += "会员卡支付：￥" + field2.getText() + " 元\n";
                info += "现金支付：￥" + field3.getText() + " 元\n";
                // 计算会员卡余额
                double b = paymentConfig.getBalance().subtract(new BigDecimal(field2.getText())).setScale(2, BigDecimal.ROUND_HALF_UP)
                        .doubleValue();
                info += "会员卡余额：￥" + b + " 元\n";
                int res = JOptionPane.showConfirmDialog(null, info, "确认订单", JOptionPane.YES_NO_OPTION);
                if (res != 0) {
                    return;
                }
                if (cash.doubleValue() > 0) {
                    String input = JOptionPane.showInputDialog(null, "请输入现金支付金额", "现金支付", JOptionPane.QUESTION_MESSAGE);
                    try {
                        Double cashAmount = Double.parseDouble(input);
                        if (cashAmount < 0) {
                            JOptionPane.showMessageDialog(null, "金额必须大于0", "系统提示", JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                        if (cashAmount < cash.doubleValue()) {
                            JOptionPane.showMessageDialog(null, "支付金额不足", "系统提示", JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                        Double d = new BigDecimal(cashAmount.toString()).subtract(cash)
                                .setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
                        JOptionPane.showMessageDialog(null, "找零：" + d, "系统提示", JOptionPane.INFORMATION_MESSAGE);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "必须输入正确数字", "系统提示", JOptionPane.WARNING_MESSAGE);
                    }
                }
                // 更新会员卡余额
                if (paymentConfig.getPayer() != null) {
                    order[7] = paymentConfig.getPayer()[1];
                    paymentConfig.getPayer()[3] = b;
                    CustomerController.update(paymentConfig.getPayer()[0], paymentConfig.getPayer());
                    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    RecordController.add(
                            new Object[] {null, paymentConfig.getPayer()[1], format.format(new Date()), field2.getText(), b, "消费", order[0]});
                }
                // 更新订单状态
                order[6] = Double.parseDouble(field4.getText());
                order[4] = SystemConstants.ORDER_FINISHED;
                OrderController.update(order[0], order);
                search();
            }
        });
    }

    // 查询订单
    private void search() {
        Object[][] data = OrderController.searchMulti(new int[] {1, 4},
                new String[] {(String)field1.getSelectedItem(), SystemConstants.ORDER_CREATED});
        // 查询所有数据并显示到表格里
        TableModel tableModel = new DefaultTableModel(data, OrderController.columnNames);
        orderTable.setModel(tableModel);
        CommonUtil.hide(orderTable, 6, 7);
        TableModel tableModel2 = new DefaultTableModel(new Object[0][], OrderController.itemNames);
        itemTable.setModel(tableModel2);
        CommonUtil.hide(itemTable, 0, 5);
    }

    // 刷新菜品列表
    private void refresh() {
        int rowNum = orderTable.getSelectedRow();
        if (rowNum < 0) {
            return;
        }
        Object[][] data2 = OrderController.findItems(orderTable.getValueAt(rowNum, 0));

        TableModel tableModel2 = new DefaultTableModel(data2, OrderController.itemNames);
        itemTable.setModel(tableModel2);
        CommonUtil.hide(itemTable, 0, 5);
    }

    // 计算价格
    private void calculate() {
        int rowNum = orderTable.getSelectedRow();
        if (rowNum < 0) {
            return;
        }
        totalAmount = BigDecimal.ZERO;
        int id = (int)orderTable.getValueAt(rowNum, 0);
        Object[][] data2 = OrderController.findItems(id);
        for (Object[] d : data2) {
            totalAmount = totalAmount.add(new BigDecimal(d[4].toString())).setScale(2, BigDecimal.ROUND_HALF_UP);
        }
        orderTable.setValueAt(totalAmount.doubleValue(), rowNum, 3);
        Object[] order = OrderController.findById(id);
        order[3] = totalAmount.doubleValue();
        OrderController.update(id, order);
        field2.setText("0");
        field3.setText("0");
        field4.setText("0");
    }
}
