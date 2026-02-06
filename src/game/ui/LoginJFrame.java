package game.ui;

// @Author：nskdf
// @Time：2026-01-23-11-48
// @Project：puzzlegame

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;


public class LoginJFrame extends JFrame implements ActionListener, DocumentListener {

    ArrayList<String> list = new ArrayList<>(100);
    String a = "张三";
    String b = "123456";
    String path = "..\\puzzlegame\\src\\game\\image\\";
    String name = "";
    String pass = "";
    boolean flag = true;

    JLabel error = new JLabel("密码或账号为空");
    JLabel error1 = new JLabel("密码或账号错误");

    JTextField username = new JFormattedTextField();
    JPasswordField password = new JPasswordField();
    JButton Re = new JButton("登录");
    JButton Lo = new JButton("注册");


    public LoginJFrame() {


        initimage();

        initLogin();

        inittext();

        this.setVisible(true);
    }

    private void initimage() {
        JLabel image = new JLabel(new ImageIcon(path + "Login.png"));
        JLabel image_name = new JLabel(new ImageIcon(path + "username.png"));
        JLabel image_pass = new JLabel(new ImageIcon(path + "password.png"));
        image.setBounds(140, 20, 118, 70);
        image_name.setBounds(70, 100, 50, 20);
        image_pass.setBounds(70, 150, 50, 20);
        this.getContentPane().add(image);
        this.getContentPane().add(image_name);
        this.getContentPane().add(image_pass);
    }

    private void inittext() {


        //输入框
        username.setBounds(120, 100, 160, 20);
        username.setBorder(new BevelBorder(1));

        password.setBounds(120, 150, 160, 20);
        password.setBorder(new BevelBorder(1));

        //监听输入框(实时监听输入框状态)
        username.getDocument().addDocumentListener(this);
        password.getDocument().addDocumentListener(this);



        //按钮
        Re.setBounds(120, 180, 70, 30);
        Lo.setBounds(210, 180, 70, 30);

        //监听按钮
        Re.addActionListener(this);
        Lo.addActionListener(this);

        this.getContentPane().add(Re);
        this.getContentPane().add(Lo);
        this.getContentPane().add(username);
        this.getContentPane().add(password);



    }

    private void initLogin() {
        this.setTitle("拼图测试v0.1");
        this.setSize(400, 600);
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(3);
        this.setLayout(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        this.remove(error1);
        this.remove(error);
        if(name.isEmpty() || pass.isEmpty()){
            System.out.println("测试");
            error.setBounds(160, 220, 100, 20);
            this.getContentPane().add(error);
            return;
        }
        if(source == Re){
            if(name.equals(a) && pass.equals(b)){
                this.setVisible(false);
                new GameJFrame();
            }
            else{
                this.repaint();
                error1.setBounds(160, 220, 100, 20);
                this.getContentPane().add(error1);
            }
        }
        else if(source == Lo){
            new RegisterJFrame();
        }
    }


    //获取输入框中的值
    private void gettext(DocumentEvent e) {
        try {
            Document document = e.getDocument();
            if (document == username.getDocument()) {
                name = document.getText(0, document.getLength());
                System.out.println("name:" + name);
            }
            else if(document == password.getDocument()){
                pass = document.getText(0, document.getLength());
                System.out.println("pass:"  + pass);
            }
        } catch (BadLocationException ex) {//处理一下风险
            System.out.println(ex.getStackTrace().toString());
        }

    }

    @Override
    public void insertUpdate(DocumentEvent e) {
        gettext(e);

    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        gettext(e);
    }

    @Override
    public void changedUpdate(DocumentEvent e) {

    }
}
