package com.example.model;

public abstract class Animal extends Entity {

    protected Animal(int x, int y) {
        super(x, y);
    }

    @Override
    public void update() {
        // حرکت حیوان در کلاس‌های فرزند مشخص می‌شود.
    }
}
