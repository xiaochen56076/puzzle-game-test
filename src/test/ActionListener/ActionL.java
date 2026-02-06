package test.ActionListener;

// @Author：nskdf
// @Time：2026-01-27-21-52
// @Project：puzzlegame

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class ActionL extends JFrame implements ActionListener {
    private int num = 1;
    //创建按钮对象
    JButton jbt1 = new JButton("按钮1");
    JButton jbt2 = new JButton("按钮2");

    public ActionL() {
        initLogin();

        initbutton();

        this.setVisible(true);
    }

    private void initbutton() {
        jbt1.setBounds(0, 0, 100, 50);
        //写法一
        jbt1.addActionListener(this);
        //这里就是jbt就是按钮对象
        //addActionListener()就是一个监听事件的方法


        //写法二
        /*jbt1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("事件触发");
            }
        });
*/
        jbt2.setBounds(200, 0, 100, 50);
        jbt2.addActionListener(this);

        this.getContentPane().add(jbt1);
        this.getContentPane().add(jbt2);
    }

    private void initLogin() {
        this.setTitle("拼图测试v0.1");
        this.setSize(800, 800);
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLayout(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == jbt1) {
            jbt1.setSize(200 * num, 100 * num);
            if (num == 1) {
                jbt1.setText("不是，你真点啊？");
            } else if (num == 2) {
                jbt1.setText("别点了");
            } else if (num == 3) {
                jbt1.setText("再点就变得更大了！");
            } else if (num == 4) {
                jbt1.setText("再点就变得更大了！！");
            }
            num++;
        } else if (source == jbt2) {
            Random a = new Random();
            jbt2.setBounds(a.nextInt(0, 600), a.nextInt(0, 700), 200, 100);
        }
    }
}
