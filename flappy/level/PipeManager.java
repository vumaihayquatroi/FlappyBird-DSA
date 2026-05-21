package flappy.level;

import flappy.main.Constants;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

public class PipeManager {
    // Object Pooling - Dùng mảng cố định 10 phần tử
    private Rectangle[] pipes;
    private int pipeIndex = 0;
    private Random random;
    private int score = 0;

    public PipeManager() {
        pipes = new Rectangle[10];
        random = new Random();
        for (int i = 0; i < pipes.length; i += 2) {
            addPipePair(Constants.WINDOW_WIDTH + i * 150);
        }
    }

    private void addPipePair(int xPos) {
        int height = 100 + random.nextInt(300);
        pipes[pipeIndex % 10] = new Rectangle(xPos, 0, Constants.PIPE_WIDTH, height);
        pipes[(pipeIndex + 1) % 10] = new Rectangle(xPos, height + Constants.PIPE_GAP, Constants.PIPE_WIDTH, Constants.WINDOW_HEIGHT - height - Constants.PIPE_GAP);
        pipeIndex += 2;
    }

    public void update() {
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] != null) {
                pipes[i].x -= Constants.PIPE_SPEED;
            }
        }

        // Tái chế ống thay vì khởi tạo mới liên tục
        for (int i = 0; i < pipes.length; i += 2) {
            if (pipes[i] != null && pipes[i].x + Constants.PIPE_WIDTH < 0) {
                int max_x = 0;
                for (Rectangle pipe : pipes) {
                    if (pipe != null && pipe.x > max_x) max_x = pipe.x;
                }
                int height = 100 + random.nextInt(300);
                pipes[i].x = max_x + 300;
                pipes[i].height = height;

                pipes[i+1].x = max_x + 300;
                pipes[i+1].y = height + Constants.PIPE_GAP;
                pipes[i+1].height = Constants.WINDOW_HEIGHT - height - Constants.PIPE_GAP;

                score++;
            }
        }
    }

    public void render(Graphics g) {
        g.setColor(Color.GREEN);
        for (Rectangle pipe : pipes) {
            if (pipe != null) {
                g.fillRect(pipe.x, pipe.y, pipe.width, pipe.height);
            }
        }
    }

    public Rectangle[] getPipes() { return pipes; }
    public int getScore() { return score; }
}