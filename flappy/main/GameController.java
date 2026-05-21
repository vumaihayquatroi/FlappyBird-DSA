package flappy.main;

import flappy.level.Bird;
import flappy.level.PipeManager;
import java.awt.Rectangle;

public class GameController {
    private Bird bird;
    private PipeManager pipeManager;
    private boolean gameOver = false;
    private int score = 0;

    public GameController(Bird bird, PipeManager pipeManager) {
        this.bird = bird;
        this.pipeManager = pipeManager;
    }

    public void update() {
        if (!gameOver) {
            bird.update();
            pipeManager.update();
            checkCollisions();
        }
    }

    //Thuật toán quét va chạm hộp (AABB)
    private void checkCollisions() {
        Rectangle birdRect = bird.getBounds();
        for (Rectangle pipe : pipeManager.getPipes()) {
            if (pipe != null && birdRect.intersects(pipe)) {
                gameOver = true;
            }
        }
        //Chạm đất hoặc bay quá cao
        if (bird.getY() > Constants.WINDOW_HEIGHT - 50 || bird.getY() < 0) {
            gameOver = true;
        }
        score = pipeManager.getScore();
    }

    public boolean isGameOver() { return gameOver; }
    public int getScore() { return score; }
}