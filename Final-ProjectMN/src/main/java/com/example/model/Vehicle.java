package com.example.model;

public abstract class Vehicle extends Entity {
    protected int speed;

    protected Vehicle(int x, int y, int speed) {
        super(x, y);
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    }

    @Override
    public void update() {
        this.x += speed;
    }
}
