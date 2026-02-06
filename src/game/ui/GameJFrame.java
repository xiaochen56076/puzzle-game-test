package game.ui;

// @Author：nskdf
// @Time：2026-01-23-11-45
// @Project：puzzlegame

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener, ActionListener {
    static int[][] temps = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    int[][] temp = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    int x;
    int y;
    int step = 0;

    boolean flag = true;
    String path = "..\\puzzlegame\\src\\game\\image\\";

    JMenuItem replay;
    JMenuItem relogin;
    JMenuItem closegame;
    JMenuItem accountitem;

    public GameJFrame() {
        initdata();

        initGame();

        initMenu();

        initimage();

        this.setVisible(true);
    }

    private void initimage() {
        this.getContentPane().removeAll();

        if (flag) {
            data();//显示当前的坐标值
        }
        over();//游戏结束判断

        for (int j = 0; j < 3; j++) {
            for (int i = 0; i < 3; i++) {
                //创建一个容器label的对象（管理容器）
                JLabel label = new JLabel(new ImageIcon(path + temp[j][i] + ".jpg"));
                //设置坐标位置
                label.setBounds(i * 260 + 110, j * 250 + 167, 260, 250);
                //设置图片边框
                //0表示让图片凸出来
                //1表示让图片凹下去
                label.setBorder(new BevelBorder(BevelBorder.LOWERED));
                //添加到界面(getContentPane是一个隐藏容器，是创建对象的时候就创建出来了)
                this.getContentPane().add(label);
            }
        }

        JLabel StepCount = new JLabel("步数：" + step);
        StepCount.setBounds(50, 30, 100, 20);
        this.getContentPane().add(StepCount);

        //添加游戏背景
        JLabel label_bg = new JLabel(new ImageIcon("..\\puzzlegame\\src\\game\\image\\bg.png"));
        label_bg.setBounds(0, -100, 1000, 1200);
        this.getContentPane().add(label_bg);


        this.getContentPane().repaint();

    }

    private void data() {
        System.out.println("{{");
        for (int i = 0; i < temps.length; i++) {
            System.out.print("   ");
            for (int i1 = 0; i1 < temps.length; i1++) {
                System.out.print(temp[i][i1]);
                if (i1 != temps.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("");
        }
        System.out.println("}}");
        System.out.println("空白图片x = " + x + ", y = " + y);
    }

    private void over() {
        int num = 0;
        for (int i = 0; i < temp.length; i++) {
            for (int i1 = 0; i1 < temp.length; i1++) {
                if (temp[i][i1] == (i1 + 3 * i) + 1) {
                    num++;
                }
            }
        }
        if (num == 9) {
            JLabel end = new JLabel(new ImageIcon(path + "Suc.png"));
            end.setBounds(258, 330, 503, 339);
            this.getContentPane().add(end);
            flag = false;
        }
    }

    private void initdata() {
        Random a = new Random();
        for (int i = 0; i < temp.length; i++) {
            for (int j = 0; j < temp.length; j++) {
                int tem1 = a.nextInt(0, 2), tem2 = a.nextInt(0, 2);
                int tem = temp[i][j];
                temp[i][j] = temp[tem1][tem2];
                temp[tem1][tem2] = tem;
            }
        }
        for (int i = 0; i < temp.length; i++) {
            for (int i1 = 0; i1 < temp.length; i1++) {
                if (temp[i][i1] == 9) {
                    x = i;
                    y = i1;
                }
            }
        }
    }

    private void initMenu() {
        //初始化菜单
        //初始化菜单对象
        JMenuBar Menu = new JMenuBar();

        //菜单项
        JMenu fuctionMenu = new JMenu("功能");
        JMenu aboutMenu = new JMenu("关于");

        //菜单功能项
        replay = new JMenuItem("重写开始");
        relogin = new JMenuItem("重新登录");
        closegame = new JMenuItem("关闭游戏");

        accountitem = new JMenuItem("我的QQ");

        //绑定条目事件
        relogin.addActionListener(this);
        replay.addActionListener(this);
        closegame.addActionListener(this);
        accountitem.addActionListener(this);

        //功能项添加到菜单项中
        fuctionMenu.add(relogin);
        fuctionMenu.add(replay);
        fuctionMenu.add(closegame);
        aboutMenu.add(accountitem);

        //菜单项添加到菜单中
        Menu.add(fuctionMenu);
        Menu.add(aboutMenu);
        //设置菜单状态
        this.setJMenuBar(Menu);


    }

    private void initGame() {
        this.setTitle("拼图测试");
        this.setSize(1000, 1000);
        //一直显示在最顶
        this.setAlwaysOnTop(true);
        //居中
        this.setLocationRelativeTo(null);
        //关闭时控制台状态
        this.setDefaultCloseOperation(3);
        //取消默认居中，便于xy坐标系来添加容器
        this.setLayout(null);
        //添加整个界面的监听
        this.addKeyListener(this);


    }


    //键盘部分
    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == 65 && flag) {
            this.getContentPane().removeAll();
            this.getContentPane().repaint();
            JLabel ComImage = new JLabel(new ImageIcon(path + "all.png"));
            JLabel bg = new JLabel(new ImageIcon("..\\puzzlegame\\src\\game\\image\\bg.png"));
            ComImage.setBounds(112, 168, 780, 750);
            ComImage.setBorder(new BevelBorder(1));
            bg.setBounds(0, -100, 1000, 1200);
            this.getContentPane().add(ComImage);
            this.getContentPane().add(bg);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        //移动部分（含边界检测）
        if (flag) {
            if (key == 37 && (y + 1) < 3) {//左
                temp[x][y] = temp[x][y + 1];
                temp[x][y + 1] = 9;
                y++;
                step++;
            } else if (key == 38 && (x + 1) < 3) {//上
                temp[x][y] = temp[x + 1][y];
                temp[x + 1][y] = 9;
                x++;
                step++;
            } else if (key == 39 && (y - 1) >= 0) {//右
                temp[x][y] = temp[x][y - 1];
                temp[x][y - 1] = 9;
                y--;
                step++;
            } else if (key == 40 && (x - 1) >= 0) {//下
                temp[x][y] = temp[x - 1][y];
                temp[x - 1][y] = 9;
                x--;
                step++;
            } else if (key == 87) {//一键通关
                temp = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
                flag = false;
            }
        } else {
            x = 2;
            y = 2;
        }
        initimage();
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        Object source = e.getSource();
        if (source == replay) {
            flag = true;
            initdata();
            step = 0;
            initimage();
        } else if (source == relogin) {
            this.setVisible(false);
            new LoginJFrame();
        } else if (source == closegame) {
            System.exit(0);
        } else if (source == accountitem) {
            JDialog MyQQ = new JDialog();
            MyQQ.setSize(600, 600);
            MyQQ.setAlwaysOnTop(true);
            MyQQ.setLocationRelativeTo(null);
            MyQQ.setTitle("我的QQ");
            MyQQ.setIconImage(Toolkit.getDefaultToolkit().getImage(path + "QQ.png"));
            MyQQ.setModal(true);


            JLabel AM = new JLabel(new ImageIcon(path + "AboutMe.png"));
            AM.setBounds(0, 0, 500, 500);
            MyQQ.getContentPane().add(AM);
            MyQQ.setVisible(true);
        }
    }
}
