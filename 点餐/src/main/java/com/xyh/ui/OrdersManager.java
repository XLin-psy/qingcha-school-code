package com.xyh.ui;

import com.xyh.dao.OrdersDao;
import com.xyh.domain.Orders;
import com.xyh.util.StringUtils;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;


public class OrdersManager extends JPanel {

    OrdersDao ordersDao = new OrdersDao();
    private MyTable table;
    private final String[] heads = {"订单编号","所点菜品","总金额","是否结算","结账时间","点餐时间"};

//    private JButton btnModify;
    private JButton btnDelete;
    private int currentIndex = -1; //table中当前选中记录的索引

    OrdersFrame ordersFrame;
    OrdersSearch ordersSearch;

    Font font = new Font("宋体" , Font.PLAIN, 18);

    /**
     * 构造方法，初始化界面
     */
    public OrdersManager() {
        //位置、大小
        setBounds(0, 0, 1484, 751);
        setBorder(new EmptyBorder(5, 5, 5, 5));
        setLayout(new BorderLayout(0, 0));

        ordersSearch = new OrdersSearch(e -> listTable());
        add(ordersSearch, BorderLayout.NORTH);

        initTable();

        initEdit();
    }

    private void initTable() {
        JScrollPane scrollPane = new JScrollPane();
        //水平滚动条显示
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        //垂直滚动条显示
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        //scrollPane的大小
        scrollPane.setPreferredSize(new Dimension(1400, 550));
        add(scrollPane);
        //生成二维数组
        Object[][] tableData = ordersDao.getData(null);
        ;
        //创建table对象
        table = new MyTable(tableData, heads);
        //设置table对象只能选中一行
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //在table对象中选中一行的事件响应
        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    //设置currentIndex为当前选中行索引
                    currentIndex = table.getSelectedRow();
                    System.out.println(currentIndex);
                    //没有选中行，返回
                    if (currentIndex < 0) return;
                    //修改、删除按钮可用
//                    btnModify.setEnabled(true);
                    btnDelete.setEnabled(true);
                }
            }
        });

        scrollPane.setViewportView(table);
    }

    private void initEdit() {

        JPanel panel = new JPanel();
        add(panel, BorderLayout.SOUTH);
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        JPanel panelEdit = new JPanel();
        panel.add(panelEdit);
        panelEdit.setPreferredSize(new Dimension(1400, 80));
        panelEdit.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
        panelEdit.setLayout(new GridLayout(2, 6, 2, 2));


//        JButton btnInsert = new JButton("新增");
//        //新增按钮单击事件响应
//        btnInsert.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent e) {
//                String text = "添加点餐信息";
//                String subText = text + "提交";
//
//                JButton button = (JButton) e.getSource();
//                String buttonText = button.getText();
//                System.out.println(buttonText);
//                if (subText.equals(buttonText)) {
//                    ordersDao.insert(ordersFrame.getOrders());
//                    listTable();
//                    JOptionPane.showMessageDialog(null, "添加成功");
//                } else {
//                    ordersFrame = new OrdersFrame(text, subText, this);
//                }
//            }
//        });
//        btnInsert.setFont(font);
//        panelEdit.add(btnInsert);

        JButton btnInsert = new JButton("结账");
        //新增按钮单击事件响应
        btnInsert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //没有当前选中记录，返回
                if (currentIndex == -1)
                    return;

                String id = table.getValueAt(currentIndex, 0).toString();

                Orders orders = new Orders();
                orders.setId(Long.valueOf(id));
                orders.setIsSettled("是");
                orders.setPaymentTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
                ordersDao.updateById(orders);
                listTable();
                JOptionPane.showMessageDialog(null, "结账成功");
            }
        });
        btnInsert.setFont(font);
        panelEdit.add(btnInsert);

//        btnModify = new JButton("修改");
//        //修改按钮单击事件响应
//        btnModify.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent e) {
//                //没有当前选中记录，返回
//                if (currentIndex == -1)
//                    return;
//
//                String id = table.getValueAt(currentIndex, 0).toString();
//
//                String text = "修改点餐信息";
//                String subText = text + "提交";
//
//                JButton button = (JButton) e.getSource();
//                String buttonText = button.getText();
//                System.out.println(buttonText);
//                if (subText.equals(buttonText)) {
//                    Orders orders = ordersFrame.getOrders();
//                    orders.setId(Long.valueOf(id));
//                    ordersDao.updateById(orders);
//                    listTable();
//                    JOptionPane.showMessageDialog(null, "修改成功");
//                } else {
//                    ordersFrame = new OrdersFrame(text, subText, this);
//                }
//            }
//        });
//        btnModify.setFont(font);
//        panelEdit.add(btnModify);


        btnDelete = new JButton("删除");
        //删除按钮单击事件响应
        btnDelete.addActionListener(e -> {
            //没有当前选中记录，返回
            if (currentIndex == -1)
                return;
            //显示对话框，单击是返回0
            int n = JOptionPane.showConfirmDialog(null, "确定要删除选定记录吗？", "确定要删除记录吗？", 0);
            System.out.println(n);
            if (n == 0) {
                String id = table.getValueAt(currentIndex, 0).toString();
                //删除数据表中记录
                ordersDao.delById(id);
                JOptionPane.showMessageDialog(null, "删除成功");
                listTable();
            }
        });
        btnDelete.setFont(font);
        panelEdit.add(btnDelete);


//        btnModify.setEnabled(false);
        btnDelete.setEnabled(false);
    }


    private void listTable() {
        //获取查询条件
        Orders orders = ordersSearch.getOrders();
//        if (jf != null) {
//            jf.dispose();
//        }
        if (ordersFrame != null) {
            ordersFrame.dispose();
        }
        //生成二维数组
        Object[][] tableData = ordersDao.getData(orders);
        //设置table对象显示数据
        DefaultTableModel model = new DefaultTableModel(tableData, heads);
        table.setModel(model);

        //使修改、删除按钮不可用
//        btnModify.setEnabled(false);
        btnDelete.setEnabled(false);
        //当前没有选中记录
        currentIndex = -1;
    }

    static class OrdersSearch extends JPanel {
//        public JTextField idText;
//        public JTextField dishIdText;
        public JTextField totalText;
        public JTextField isSettledText;
//        public JTextField paymentTimeText;
        public JTextField orderTimeText;

        public OrdersSearch(ActionListener listener) {
//            JLabel idLabel = new JLabel("订单编号：");
//            add(idLabel);
//            idText = new JTextField();
//            idText.setPreferredSize(new Dimension(200, 40));
//            add(idText);
//            JLabel dishIdLabel = new JLabel("所点菜品：");
//            add(dishIdLabel);
//            dishIdText = new JTextField();
//            dishIdText.setPreferredSize(new Dimension(200, 40));
//            add(dishIdText);
            JLabel totalLabel = new JLabel("总金额：");
            add(totalLabel);
            totalText = new JTextField();
            totalText.setPreferredSize(new Dimension(200, 40));
            add(totalText);
            JLabel isSettledLabel = new JLabel("是否结算：");
            add(isSettledLabel);
            isSettledText = new JTextField();
            isSettledText.setPreferredSize(new Dimension(200, 40));
            add(isSettledText);
//            JLabel paymentTimeLabel = new JLabel("结账时间：");
//            add(paymentTimeLabel);
//            paymentTimeText = new JTextField();
//            paymentTimeText.setPreferredSize(new Dimension(200, 40));
//            add(paymentTimeText);
            JLabel orderTimeLabel = new JLabel("点餐时间：");
            add(orderTimeLabel);
            orderTimeText = new JTextField();
            orderTimeText.setPreferredSize(new Dimension(200, 40));
            add(orderTimeText);


            JButton searchBtn = new JButton("查询");
            //查询按钮单击事件
            searchBtn.addActionListener(listener);
            add(searchBtn);
        }

        public Orders getOrders() {
            Orders orders = new Orders();
//            orders.setDishId(StringUtils.isNotEmpty(dishIdText.getText()) ? Long.valueOf(dishIdText.getText()) : null);
            orders.setTotal(StringUtils.isNotEmpty(totalText.getText()) ? Double.valueOf(totalText.getText()) : null);
            orders.setIsSettled(isSettledText.getText());
//            orders.setPaymentTime(paymentTimeText.getText());
            orders.setOrderTime(orderTimeText.getText());
            return orders;
        }
    }
    static class OrdersFrame extends JFrame {

        public JTextField dishIdText;
        public JTextField totalText;
        public JTextField isSettledText;
        public JTextField paymentTimeText;
        public JTextField orderTimeText;

        public ActionListener listener;
        String subText;

        public OrdersFrame(String buttonText, String subText, ActionListener listener) {
            super(buttonText);
            this.subText = subText;
            this.listener = listener;

            setSize(300, 400);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            JPanel panel = new JPanel();
            add(panel);
            placeAddComponents(panel);
            setVisible(true);
        }

        private void placeAddComponents(JPanel panel) {
            panel.setLayout(null);

            JLabel dishIdLabel = new JLabel("所点菜品：");
            dishIdLabel.setBounds(10, 40, 80, 25);
            panel.add(dishIdLabel);
            dishIdText = new JTextField(20);
            dishIdText.setBounds(100, 40, 165, 25);
            panel.add(dishIdText);
            JLabel totalLabel = new JLabel("总金额：");
            totalLabel.setBounds(10, 80, 80, 25);
            panel.add(totalLabel);
            totalText = new JTextField(20);
            totalText.setBounds(100, 80, 165, 25);
            panel.add(totalText);
            JLabel isSettledLabel = new JLabel("是否结算：");
            isSettledLabel.setBounds(10, 120, 80, 25);
            panel.add(isSettledLabel);
            isSettledText = new JTextField(20);
            isSettledText.setBounds(100, 120, 165, 25);
            panel.add(isSettledText);
            JLabel paymentTimeLabel = new JLabel("结账时间：");
            paymentTimeLabel.setBounds(10, 160, 80, 25);
            panel.add(paymentTimeLabel);
            paymentTimeText = new JTextField(20);
            paymentTimeText.setBounds(100, 160, 165, 25);
            panel.add(paymentTimeText);
            JLabel orderTimeLabel = new JLabel("点餐时间：");
            orderTimeLabel.setBounds(10, 200, 80, 25);
            panel.add(orderTimeLabel);
            orderTimeText = new JTextField(20);
            orderTimeText.setBounds(100, 200, 165, 25);
            panel.add(orderTimeText);

            JButton submit = new JButton(subText);
            submit.setBounds(50, 300, 180, 25);
            panel.add(submit);

            submit.addActionListener(listener);
        }

        public Orders getOrders() {
            return new Orders(null,
                Long.valueOf(dishIdText.getText()),
                Double.valueOf(totalText.getText()),
                isSettledText.getText(),
                paymentTimeText.getText(),
                orderTimeText.getText()
            );
        }
    }

}
