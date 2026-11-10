package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.LinkedList;
import java.util.Random;

/**
 * 贪吃蛇小游戏（Java Swing）
 *
 * 运行：在 IDEA 里点 main 左边的绿色三角，或命令行
 *       javac game/SnakeGame.java && java game.SnakeGame
 *
 * 操作：方向键 或 WASD 控制方向，空格暂停/继续，R 重新开始
 *
 * ── 看懂这个文件需要的 4 个 Swing 概念 ──────────────────────
 * 1. JFrame    ：窗口。有标题栏、关闭按钮，能 pack() 自适应大小。
 * 2. JPanel    ：画布/面板。重写 paintComponent(Graphics g) 决定"长什么样"。
 * 3. Timer     ：定时器。每隔 N 毫秒触发一次 actionPerformed，
 *                这就是游戏循环（相当于每帧调用一次 update）。
 * 4. KeyListener：键盘监听。keyPressed 里拿到按键，改变方向。
 *
 * 整体结构：main 创建窗口 → GamePanel 用 Timer 每 140ms 走一步 →
 *           每走一步 repaint() 重画一次 → 撞墙或撞自己就 gameOver。
 */
public class SnakeGame {

    public static void main(String[] args) {
        // Swing 组件必须在事件分发线程（EDT）里创建，这是标准写法
        SwingUtilities.invokeLater(SnakeGame::createAndShow);
    }

    private static void createAndShow() {
        JLabel hud = new JLabel("得分 0    最高分 0", SwingConstants.CENTER);
        hud.setFont(new Font("SansSerif", Font.BOLD, 16));
        hud.setForeground(new Color(230, 230, 240));
        hud.setBackground(new Color(24, 26, 32));
        hud.setOpaque(true);
        hud.setPreferredSize(new Dimension(0, 36));

        GamePanel panel = new GamePanel(hud);

        JFrame frame = new JFrame("贪吃蛇");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout());
        frame.add(hud, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.pack();                       // 按内容自动定窗口大小
        frame.setLocationRelativeTo(null);  // 屏幕居中
        frame.setVisible(true);
        panel.requestFocusInWindow();       // 让面板能收到键盘事件
    }

    /** 游戏画面：所有绘制和逻辑都在这里 */
    static class GamePanel extends JPanel implements ActionListener, KeyListener {

        // ── 棋盘参数 ──────────────────────────────
        static final int COLS = 24;             // 横向 24 格
        static final int ROWS = 24;             // 纵向 24 格
        static final int CELL = 24;             // 每格 24 像素
        static final int BOARD_W = COLS * CELL; // 576
        static final int BOARD_H = ROWS * CELL; // 576

        // ── 方向常量：用数字表示，配合下面的 DX/DY 算新坐标 ──
        static final int UP = 0, DOWN = 1, LEFT = 2, RIGHT = 3;
        static final int[] DX = {0, 0, -1, 1};  // 每个方向 x 的变化
        static final int[] DY = {-1, 1, 0, 0};  // 每个方向 y 的变化

        static final int START_DELAY = 140;     // 初始速度：140ms 走一格
        static final int MIN_DELAY = 70;        // 最快速度

        private final LinkedList<Point> snake = new LinkedList<>(); // 蛇身，第 0 个是头
        private final Random random = new Random();
        private final Timer timer;
        private final JLabel hud;

        private Point food;         // 食物坐标
        private int dir = RIGHT;    // 当前方向
        private int pendingDir = -1;// 玩家按下的新方向，下一帧生效
        private int score = 0;
        private int best = 0;
        private boolean paused = false;
        private boolean gameOver = false;

        GamePanel(JLabel hud) {
            this.hud = hud;
            setPreferredSize(new Dimension(BOARD_W, BOARD_H));
            setBackground(new Color(24, 26, 32));
            setFocusable(true);
            addKeyListener(this);
            reset();
            timer = new Timer(START_DELAY, this);
            timer.start();
        }

        /** 重开一局 */
        private void reset() {
            snake.clear();
            int cx = COLS / 2, cy = ROWS / 2;
            snake.add(new Point(cx, cy));       // 头
            snake.add(new Point(cx - 1, cy));   // 身
            snake.add(new Point(cx - 2, cy));   // 尾
            dir = RIGHT;
            pendingDir = -1;
            score = 0;
            paused = false;
            gameOver = false;
            food = newFood();
            if (timer != null) {
                timer.setDelay(START_DELAY);
                timer.start();
            }
            updateHud();
            repaint();
        }

        /** 随机找一个不在蛇身上的格子放食物 */
        private Point newFood() {
            while (true) {
                Point p = new Point(random.nextInt(COLS), random.nextInt(ROWS));
                if (!snake.contains(p)) {
                    return p;
                }
            }
        }

        private void updateHud() {
            hud.setText("得分 " + score + "    最高分 " + best);
        }

        // ── 游戏循环：Timer 每 delay 毫秒调一次 ──────────────
        @Override
        public void actionPerformed(ActionEvent e) {
            if (gameOver || paused) {
                return;
            }

            // 应用玩家这一帧里按下的方向（不允许 180° 掉头）
            if (pendingDir != -1 && !isOpposite(pendingDir, dir)) {
                dir = pendingDir;
            }
            pendingDir = -1;

            Point head = snake.getFirst();
            int nx = head.x + DX[dir];
            int ny = head.y + DY[dir];

            // 1. 撞墙
            if (nx < 0 || nx >= COLS || ny < 0 || ny >= ROWS) {
                die();
                return;
            }

            Point newHead = new Point(nx, ny);
            boolean grow = newHead.equals(food);

            // 2. 撞自己（吃到食物时尾巴不缩，所以要连尾巴一起判断）
            int limit = snake.size() - (grow ? 0 : 1);
            for (int i = 0; i < limit; i++) {
                if (snake.get(i).equals(newHead)) {
                    die();
                    return;
                }
            }

            // 3. 前进
            snake.addFirst(newHead);
            if (grow) {
                score++;
                if (score > best) best = score;
                updateHud();
                food = newFood();
                // 每吃一个加速一点，最快 70ms
                timer.setDelay(Math.max(MIN_DELAY, timer.getDelay() - 4));
            } else {
                snake.removeLast();
            }

            repaint(); // 请求重画 → 会调用下面的 paintComponent
        }

        private boolean isOpposite(int a, int b) {
            return (a == UP && b == DOWN) || (a == DOWN && b == UP)
                || (a == LEFT && b == RIGHT) || (a == RIGHT && b == LEFT);
        }

        private void die() {
            gameOver = true;
            timer.stop();
            if (score > best) best = score;
            updateHud();
            repaint();
        }

        // ── 画面：每一帧都从这里画出来 ──────────────────────
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);

            drawGrid(g2);
            drawFood(g2);
            drawSnake(g2);
            drawOverlay(g2);
        }

        private void drawGrid(Graphics2D g2) {
            g2.setColor(new Color(34, 37, 45));
            for (int x = 0; x <= COLS; x++) {
                g2.drawLine(x * CELL, 0, x * CELL, BOARD_H);
            }
            for (int y = 0; y <= ROWS; y++) {
                g2.drawLine(0, y * CELL, BOARD_W, y * CELL);
            }
        }

        private void drawFood(Graphics2D g2) {
            int x = food.x * CELL, y = food.y * CELL;
            g2.setColor(new Color(255, 86, 96));
            g2.fillOval(x + 4, y + 4, CELL - 8, CELL - 8);
            g2.setColor(new Color(255, 160, 150));
            g2.fillOval(x + 8, y + 8, 6, 6); // 高光
        }

        private void drawSnake(Graphics2D g2) {
            Color headColor = new Color(120, 220, 160);
            Color tailColor = new Color(40, 130, 90);

            for (int i = snake.size() - 1; i >= 0; i--) {   // 从尾画到头
                Point p = snake.get(i);
                float t = snake.size() == 1 ? 0f : (float) i / (snake.size() - 1);
                g2.setColor(blend(headColor, tailColor, t));
                g2.fillRoundRect(p.x * CELL + 2, p.y * CELL + 2,
                                 CELL - 4, CELL - 4, 10, 10);
            }
            drawEyes(g2, snake.getFirst());
        }

        /** 给蛇头画两只眼睛，朝着行进方向 */
        private void drawEyes(Graphics2D g2, Point head) {
            int cx = head.x * CELL + CELL / 2;
            int cy = head.y * CELL + CELL / 2;
            int ox = DX[dir] * 5, oy = DY[dir] * 5;   // 眼睛往前进方向偏
            int ex, ey;
            if (dir == LEFT || dir == RIGHT) {
                ex = ox; ey = 0;
            } else {
                ex = 0; ey = oy;
            }
            g2.setColor(Color.WHITE);
            if (dir == LEFT || dir == RIGHT) {
                g2.fillOval(cx + ex - 2, cy - 6, 4, 4);
                g2.fillOval(cx + ex - 2, cy + 2, 4, 4);
            } else {
                g2.fillOval(cx - 6, cy + ey - 2, 4, 4);
                g2.fillOval(cx + 2, cy + ey - 2, 4, 4);
            }
        }

        private Color blend(Color a, Color b, float t) {
            t = Math.max(0f, Math.min(1f, t));
            return new Color(
                (int) (a.getRed()   + (b.getRed()   - a.getRed())   * t),
                (int) (a.getGreen() + (b.getGreen() - a.getGreen()) * t),
                (int) (a.getBlue()  + (b.getBlue()  - a.getBlue())  * t));
        }

        private void drawOverlay(Graphics2D g2) {
            if (!gameOver && !paused) {
                return;
            }
            g2.setColor(new Color(0, 0, 0, 150));
            g2.fillRect(0, 0, BOARD_W, BOARD_H);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 30));
            drawCentered(g2, gameOver ? "游戏结束" : "已暂停", BOARD_H / 2 - 20);

            g2.setFont(new Font("SansSerif", Font.PLAIN, 16));
            String hint = gameOver ? "本局得分 " + score + "，按 R 重新开始" : "按空格继续";
            drawCentered(g2, hint, BOARD_H / 2 + 30);
        }

        private void drawCentered(Graphics2D g2, String text, int y) {
            FontMetrics fm = g2.getFontMetrics();
            int x = (BOARD_W - fm.stringWidth(text)) / 2;
            g2.drawString(text, x, y);
        }

        // ── 键盘 ────────────────────────────────────────
        @Override
        public void keyPressed(KeyEvent e) {
            int k = e.getKeyCode();
            if (k == KeyEvent.VK_UP || k == KeyEvent.VK_W) {
                pendingDir = UP;
            } else if (k == KeyEvent.VK_DOWN || k == KeyEvent.VK_S) {
                pendingDir = DOWN;
            } else if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_A) {
                pendingDir = LEFT;
            } else if (k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_D) {
                pendingDir = RIGHT;
            } else if (k == KeyEvent.VK_SPACE) {
                if (gameOver) {
                    reset();
                } else {
                    paused = !paused;
                    repaint();
                }
            } else if (k == KeyEvent.VK_R) {
                reset();
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {
        }

        @Override
        public void keyTyped(KeyEvent e) {
        }
    }
}
