package test.KeyListener;

// @Author：nskdf
// @Time：2026-01-28-11-25
// @Project：puzzlegame

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyL extends JFrame implements KeyListener {


    public KeyL(){
        this.setSize(500, 500);
        this.setAlwaysOnTop(true);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);//显示位置

        this.setLayout(null);//清除布局管理器
        this.addKeyListener(this);
        this.setVisible(true);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("不松");
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("松开");
        int code = e.getKeyCode();
        if(code == (int)'A'){
            System.out.println("你按下a了");
        }
    }
}
