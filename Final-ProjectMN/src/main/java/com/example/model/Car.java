package com.example.model;

public class Car extends Vehicle {
    public Car(int x, int y, int speed) {
        super(x, y, speed);
    }

    public void setX(int x) {
        this.x = x;
    }
}
