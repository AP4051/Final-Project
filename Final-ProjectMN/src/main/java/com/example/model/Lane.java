package com.example.model;

public abstract class Lane {
    protected int yPosition;

    public Lane(int yPosition) {
        this.yPosition = yPosition;
    }

    public int getYPosition() {
        return yPosition;
    }

    public abstract void update();
}
