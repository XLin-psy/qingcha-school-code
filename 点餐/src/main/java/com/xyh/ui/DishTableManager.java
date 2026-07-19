package com.xyh.ui;

import com.xyh.dao.DishTableDao;
import com.xyh.domain.DishTable;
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


public class DishTableManager extends JPanel {

    DishTableDao dishTableDao = new DishTableDao();
    private MyTable table;
    private final String[] heads = {"餐桌编号","餐桌位置","空闲状态","可坐人数"};

    private JButton btnModify;
    private JButton btnDelete;
    private int currentIndex = -1; //table中当前选中记录的索引

    DishTableFrame dishTableFrame;
    DishTableSearch dishTableSearch;

    Font font = new Font("宋体" , Font.PLAIN, 18);

    /**
     * 构造方法，初始化界面
     */
    public DishTableManager() {
        //位置、大小
        setBounds(0, 0, 1484, 751);
        setBorder(new EmptyBorder(5, 5, 5, 5));
        setLayout(new BorderLayout(0, 0));

        dishTableSearch = new DishTableSearch(e -> listTable());
        add(dishTableSearch, BorderLayout.NORTH);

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
        Object[][] tableData = dishTableDao.getData(null);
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
                    btnModify.setEnabled(true);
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


        JButton btnInsert = new JButton("新增");
        //新增按钮单击事件响应
        btnInsert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = "添加餐桌信息";
                String subText = text + "提交";

                JButton button = (JButton) e.getSource();
                String buttonText = button.getText();
                System.out.println(buttonText);
                if (subText.equals(buttonText)) {
                    dishTableDao.insert(dishTableFrame.getDishTable());
                    listTable();
                    JOptionPane.showMessageDialog(null, "添加成功");
                } else {
                    dishTableFrame = new DishTableFrame(text, subText, this);
                }
            }
        });
        btnInsert.setFont(font);
        panelEdit.add(btnInsert);

        btnModify = new JButton("修改");
        //修改按钮单击事件响应
        btnModify.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //没有当前选中记录，返回
                if (currentIndex == -1)
                    return;

                String id = table.getValueAt(currentIndex, 0).toString();

                String text = "修改餐桌信息";
                String subText = text + "提交";

                JButton button = (JButton) e.getSource();
                String buttonText = button.getText();
                System.out.println(buttonText);
                if (subText.equals(buttonText)) {
                    DishTable dishTable = dishTableFrame.getDishTable();
                    dishTable.setId(Long.valueOf(id));
                    dishTableDao.updateById(dishTable);
                    listTable();
                    JOptionPane.showMessageDialog(null, "修改成功");
                } else {
                    dishTableFrame = new DishTableFrame(text, subText, this);
                }
            }
        });
        btnModify.setFont(font);
        panelEdit.add(btnModify);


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
                dishTableDao.delById(id);
                JOptionPane.showMessageDialog(null, "删除成功");
                listTable();
            }
        });
        btnDelete.setFont(font);
        panelEdit.add(btnDelete);


        btnModify.setEnabled(false);
        btnDelete.setEnabled(false);
    }


    private void listTable() {
        //获取查询条件
        DishTable dishTable = dishTableSearch.getDishTable();
//        if (jf != null) {
//            jf.dispose();
//        }
        if (dishTableFrame != null) {
            dishTableFrame.dispose();
        }
        //生成二维数组
        Object[][] tableData = dishTableDao.getData(dishTable);
        //设置table对象显示数据
        DefaultTableModel model = new DefaultTableModel(tableData, heads);
        table.setModel(model);

        //使修改、删除按钮不可用
        btnModify.setEnabled(false);
        btnDelete.setEnabled(false);
        //当前没有选中记录
        currentIndex = -1;
    }

    static class DishTableSearch extends JPanel {
//        public JTextField idText;
        public JTextField locationText;
        public JTextField availableText;
        public JTextField numText;

        public DishTableSearch(ActionListener listener) {
//            JLabel idLabel = new JLabel("餐桌编号：");
//            add(idLabel);
//            idText = new JTextField();
//            idText.setPreferredSize(new Dimension(200, 40));
//            add(idText);
            JLabel locationLabel = new JLabel("餐桌位置：");
            add(locationLabel);
            locationText = new JTextField();
            locationText.setPreferredSize(new Dimension(200, 40));
            add(locationText);
            JLabel availableLabel = new JLabel("空闲状态：");
            add(availableLabel);
            availableText = new JTextField();
            availableText.setPreferredSize(new Dimension(200, 40));
            add(availableText);
            JLabel numLabel = new JLabel("可坐人数：");
            add(numLabel);
            numText = new JTextField();
            numText.setPreferredSize(new Dimension(200, 40));
            add(numText);


            JButton searchBtn = new JButton("查询");
            //查询按钮单击事件
            searchBtn.addActionListener(listener);
            add(searchBtn);
        }

        public DishTable getDishTable() {
            DishTable dishTable = new DishTable();
            dishTable.setLocation(locationText.getText());
            dishTable.setAvailable(availableText.getText());
            dishTable.setNum(numText.getText());
            return dishTable;
        }
    }
    static class DishTableFrame extends JFrame {

        public JTextField locationText;
        public JTextField availableText;
        public JTextField numText;

        public ActionListener listener;
        String subText;

        public DishTableFrame(String buttonText, String subText, ActionListener listener) {
            super(buttonText);
            this.subText = subText;
            this.listener = listener;

            setSize(300, 320);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            JPanel panel = new JPanel();
            add(panel);
            placeAddComponents(panel);
            setVisible(true);
        }

        private void placeAddComponents(JPanel panel) {
            panel.setLayout(null);

            JLabel locationLabel = new JLabel("餐桌位置：");
            locationLabel.setBounds(10, 40, 80, 25);
            panel.add(locationLabel);
            locationText = new JTextField(20);
            locationText.setBounds(100, 40, 165, 25);
            panel.add(locationText);
            JLabel availableLabel = new JLabel("空闲状态：");
            availableLabel.setBounds(10, 80, 80, 25);
            panel.add(availableLabel);
            availableText = new JTextField(20);
            availableText.setBounds(100, 80, 165, 25);
            panel.add(availableText);
            JLabel numLabel = new JLabel("可坐人数：");
            numLabel.setBounds(10, 120, 80, 25);
            panel.add(numLabel);
            numText = new JTextField(20);
            numText.setBounds(100, 120, 165, 25);
            panel.add(numText);

            JButton submit = new JButton(subText);
            submit.setBounds(50, 220, 180, 25);
            panel.add(submit);

            submit.addActionListener(listener);
        }

        public DishTable getDishTable() {
            return new DishTable(null,
                locationText.getText(),
                availableText.getText(),
                numText.getText()
            );
        }
    }

}
