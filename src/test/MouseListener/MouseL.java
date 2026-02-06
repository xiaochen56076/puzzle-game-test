package test.MouseListener;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;
// @Author：nskdf
// @Time：2026-01-27-21-52
// @Project：puzzlegame


//点击动作：
// 划入，
// 按下，---_
// 松开，->单击动作
// 滑出


//监听一个按钮


public class MouseL extends JFrame implements MouseListener {

    JButton buttton = new JButton("你好");//组件对象

    public MouseL() {
        this.setSize(500, 500);
        this.setAlwaysOnTop(true);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);//显示位置
        this.setLayout(null);//清除布局管理器


        buttton.setBounds(0, 0, 100, 100);
        buttton.addMouseListener(this);

        this.getContentPane().add(buttton);


        this.setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {//在组件上单击（按下并释放）鼠标按钮时调用
        System.out.println("单击");
    }

    @Override
    public void mousePressed(MouseEvent e) {//当鼠标进入组件时调用。
        System.out.println("按下（不松）");
    }

    @Override
    public void mouseReleased(MouseEvent e) {//当鼠标退出组件时调用。
        System.out.println("松开");
    }

    @Override
    public void mouseEntered(MouseEvent e) {//在组件上按下鼠标按钮时调用。
        System.out.println("划入");
    }

    @Override
    public void mouseExited(MouseEvent e) {//在组件上释放鼠标按钮时调用。
        System.out.println("滑出");
    }
}
