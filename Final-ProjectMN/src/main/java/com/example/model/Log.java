package com.example.model;

public class Log {
    private int x;
    private int y;
    private int width;
    private int speed;

    public Log(int x, int y, int width, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.speed = speed;
    }

    public void update(int panelWidth) {
        x += speed;
        if (speed > 0 && x > panelWidth) {
            x = -width;
        } else if (speed < 0 && x + width < 0) {
            x = panelWidth;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getSpeed() { return speed; }
}
