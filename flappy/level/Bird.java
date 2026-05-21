package flappy.level;

import flappy.main.Constants;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Bird {
    private int x, y;
    private int velocity = 0;
    
    //KÍCH THƯỚC HITBOX (Giữ cho thật nhỏ gọn để chim không bị chết oan)
    private final int HITBOX_WIDTH = 34;
    private final int HITBOX_HEIGHT = 24;
    
    // KÍCH THƯỚC ẢNH VẼ (Phóng to đền bù cho phần viền trong suốt)
    private final int IMAGE_WIDTH = 60;
    private final int IMAGE_HEIGHT = 45;
    
    //TỌA ĐỘ BÙ TRỪ (Kéo tấm ảnh lùi ra giữa để nó nằm ngay ngắn trên Hitbox)
    private final int OFFSET_X = -13; // Tính bằng: (IMAGE_WIDTH - HITBOX_WIDTH) / 2
    private final int OFFSET_Y = -10; // Tính bằng: (IMAGE_HEIGHT - HITBOX_HEIGHT) / 2
    
    private Image birdImage;

    public Bird(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        birdImage = new ImageIcon("src/flappy/level/bird.png").getImage();
    }

    public void update() {
        velocity += Constants.GRAVITY;
        y += velocity;
    }

    public void jump() {
        velocity = Constants.JUMP_STRENGTH;
    }

    public void render(Graphics g) {
        if (birdImage != null) {
            g.drawImage(birdImage, x + OFFSET_X, y + OFFSET_Y, IMAGE_WIDTH, IMAGE_HEIGHT, null);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, HITBOX_WIDTH, HITBOX_HEIGHT);
    }

    public int getY() { return y; }
}