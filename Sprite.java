package com.example.app2;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Sprite {
    protected double x, y;
    protected double width, height;
    protected double vx, vy;
    protected Image image;
    protected double hitboxOffsetX, hitboxOffsetY;
    protected double hitboxWidth, hitboxHeight;

    public Sprite(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.hitboxOffsetX = 0;
        this.hitboxOffsetY = 0;
        this.hitboxWidth = width;
        this.hitboxHeight = height;
    }

    public void update(double dt) {
        x += vx * dt;
        y += vy * dt;
    }

    public void render(GraphicsContext gc) {
        if (image != null) {
            gc.drawImage(image, x, y, width, height);
        }
    }
    public boolean intersects(Sprite other) {
        double ax = this.x + this.hitboxOffsetX;
        double ay = this.y + this.hitboxOffsetY;
        double aw = this.hitboxWidth;
        double ah = this.hitboxHeight;

        double bx = other.x + other.hitboxOffsetX;
        double by = other.y + other.hitboxOffsetY;
        double bw = other.hitboxWidth;
        double bh = other.hitboxHeight;

        return ax < bx + bw &&
                ax + aw > bx &&
                ay < by + bh &&
                ay + ah > by;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public double getVx() { return vx; }
    public double getVy() { return vy; }
    public void setVx(double vx) { this.vx = vx; }
    public void setVy(double vy) { this.vy = vy; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public void setImage(Image image) { this.image = image; }

    public void setHitbox(double offsetX, double offsetY, double w, double h) {
        this.hitboxOffsetX = offsetX;
        this.hitboxOffsetY = offsetY;
        this.hitboxWidth = w;
        this.hitboxHeight = h;
    }

}