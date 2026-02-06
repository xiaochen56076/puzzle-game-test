package game.ui;

// @Author：nskdf
// @Time：2026-01-30-22-36
// @Project：puzzlegame

import javax.swing.*;

public class About extends JFrame {

    public About(){
        this.setTitle("关于我");
        this.setSize(751, 1183);
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        /*this.setDefaultCloseOperation(2);*/
        /*this.setLayout(null);*/

        JLabel about = new JLabel(new ImageIcon("..\\puzzlegame\\src\\game\\AboutMe.png"));
        about.setBounds(0, 0, 751, 1183);
        this.getContentPane().add(about);

        this.setVisible(true);
    }
}
