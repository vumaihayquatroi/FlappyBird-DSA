package flappy.GUI;

import flappy.level.Bird;
import flappy.level.PipeManager;
import flappy.main.Constants;
import flappy.main.GameController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private Bird bird;
    private PipeManager pipeManager;
    private GameController controller;
    private Timer timer;

    public GamePanel() {
        initGame();
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(20, this); // Vòng lặp ~50 FPS
        timer.start();
    }

    private void initGame() {
        bird = new Bird(100, Constants.WINDOW_HEIGHT / 2);
        pipeManager = new PipeManager();
        controller = new GameController(bird, pipeManager);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        controller.update(); // Giao việc tính toán cho Controller
        repaint(); // Yêu cầu vẽ lại khung hình
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Vẽ nền và mặt đất
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        g.setColor(Color.ORANGE);
        g.fillRect(0, Constants.WINDOW_HEIGHT - 50, Constants.WINDOW_WIDTH, 50);

        bird.render(g);
        pipeManager.render(g);

        // Vẽ UI Điểm số
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + controller.getScore(), 20, 30);

        if (controller.isGameOver()) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", Constants.WINDOW_WIDTH / 2 - 150, Constants.WINDOW_HEIGHT / 2 - 50);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Press Space to Restart", Constants.WINDOW_WIDTH / 2 - 100, Constants.WINDOW_HEIGHT / 2);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (controller.isGameOver()) {
                initGame();
            } else {
                bird.jump();
            }
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}