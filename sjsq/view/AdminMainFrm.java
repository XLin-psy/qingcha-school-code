package com.sjsq.view;

import java.awt.event.ActionEvent;

import javax.swing.GroupLayout;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;

public class AdminMainFrm extends JFrame {

    private JDesktopPane jD_table;
    private JMenu jMenu1;
    private JMenu jMenu2;
    private JMenu jMenu3;
    private JMenu jMenu4;
    private JMenuBar jMenuBar1;
    private JMenuItem jMenuItem1;
    private JMenuItem jMenuItem2;
    private JMenuItem jMenuItem3;
    private JMenuItem jMenuItem4;
    private JMenuItem jMenuItem5;
    private JMenuItem jMenuItem6;
    private JMenuItem jMenuItem7;


    public AdminMainFrm() {
        initComponents();
        // ����λ��
        setBounds(100, 200, 1050, 650);
        // ������ʾ
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {

        jD_table = new JDesktopPane();
        jMenuBar1 = new JMenuBar();
        jMenu1 = new JMenu();
        jMenu2 = new JMenu();
        jMenuItem1 = new JMenuItem();
        jMenuItem2 = new JMenuItem();
        jMenu3 = new JMenu();
        jMenuItem4 = new JMenuItem();
        jMenuItem5 = new JMenuItem();
        jMenu4 = new JMenu();
        jMenuItem6 = new JMenuItem();
        jMenuItem7 = new JMenuItem();
        jMenuItem3 = new JMenuItem();

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("����Ա������");

        jMenu1.setText("�������ݹ���");

        jMenu2.setText("������");
        jMenu2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu2ActionPerformed(evt);
            }

            private void jMenu2ActionPerformed(ActionEvent evt) {


            }
        });

        jMenuItem1.setText("ͼ��������");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem1);

        jMenuItem2.setText("ͼ������޸�");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem2);

        jMenu1.add(jMenu2);

        jMenu3.setText("�鼮����");

        jMenuItem4.setText("�鼮���");
        jMenuItem4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem4ActionPerformed(evt);
            }
        });
        jMenu3.add(jMenuItem4);

        jMenuItem5.setText("�鼮�޸�");
        jMenuItem5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem5ActionPerformed(evt);
            }
        });
        jMenu3.add(jMenuItem5);

        jMenu1.add(jMenu3);

        jMenu4.setText("�û�����");

        jMenuItem6.setText("�û���Ϣ");
        jMenuItem6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem6ActionPerformed(evt);
            }
        });
        jMenu4.add(jMenuItem6);

        jMenuItem7.setText("�軹��Ϣ");
        jMenuItem7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem7ActionPerformed(evt);
            }
        });
        jMenu4.add(jMenuItem7);

        jMenu1.add(jMenu4);

        jMenuItem3.setText("�˳�ϵͳ");
        jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem3ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem3);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(jD_table, GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(jD_table, GroupLayout.DEFAULT_SIZE, 279, Short.MAX_VALUE));

        pack();
    }


    // �軹��Ϣ
    private void jMenuItem7ActionPerformed(java.awt.event.ActionEvent evt) {
        BorrowDetailFrm b = new BorrowDetailFrm();
        b.setVisible(true);
        this.jD_table.add(b);
    }

    // �û���Ϣ
    private void jMenuItem6ActionPerformed(java.awt.event.ActionEvent evt) {
        UserInfoFrm userInfoFrm = new UserInfoFrm();
        userInfoFrm.setVisible(true);
        this.jD_table.add(userInfoFrm);
    }

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {
        BookTypeAddFrm addFrm = new BookTypeAddFrm();
        addFrm.setVisible(true);
        this.jD_table.add(addFrm);
    }

    private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {
        BookManagerFrm bookManagerFrm = new BookManagerFrm();
        bookManagerFrm.setVisible(true);
        this.jD_table.add(bookManagerFrm);

    }

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {
        BookAddFrm bookAddFrm = new BookAddFrm();
        bookAddFrm.setVisible(true);
        this.jD_table.add(bookAddFrm);
    }

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {
        BookTypeManagerFrm bookTypeManagerFrm = new BookTypeManagerFrm();
        bookTypeManagerFrm.setVisible(true);
        this.jD_table.add(bookTypeManagerFrm);
    }

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {
        int i = JOptionPane.showConfirmDialog(null, "ȷ���˳�ϵͳ");
        if (i == 0) {
            this.dispose();
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminMainFrm().setVisible(true);
            }
        });
    }

}