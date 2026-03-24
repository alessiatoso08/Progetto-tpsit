package com.example.app2;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.awt.*;

public class Rock extends Sprite {

    private static final int COLS    = 3;
    private static final int ROWS    = 2;
    private static final int FRAME_W = 24;
    private static final int FRAME_H = 24;

    private final javafx.scene.image.Image rockSheet;
    private final int   srcX; // pixel X nella sheet
    private final int   srcY; // pixel Y nella sheet

    public Rock(double startX, double groundY, double speed, Image rockSheet) {
        super(startX, groundY - 64, 64, 64);
        this.rockSheet = rockSheet;
        this.vx = -speed;
        int variant = (int)(Math.random() * (COLS * ROWS));
        this.srcX = (variant % COLS) * FRAME_W;
        this.srcY = (variant / COLS) * FRAME_H;
        setHitbox(10, 10, 44, 50);
    }

    @Override
    public void render(GraphicsContext gc) {
        if (rockSheet != null) {
            gc.drawImage(rockSheet,
                    srcX, srcY, FRAME_W, FRAME_H,
                    x,    y,    width,   height);
        } else {
            gc.setFill(javafx.scene.paint.Color.GRAY);
            gc.fillRect(x, y, width, height);
        }
    }

    public boolean isOffScreen() {
        return x + width < 0;
    }
}
