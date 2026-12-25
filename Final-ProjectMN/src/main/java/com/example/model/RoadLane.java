package com.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RoadLane extends Lane {
    private List<Car> cars;
    private int speed;

    public RoadLane(int yPosition, int speed) {
        super(yPosition);
        this.speed = speed;
        cars = new ArrayList<>();
        
        // ایجاد چند ماشین با فاصله‌ها و سرعت‌های مختلف در این لاین
        Random rand = new Random();
        cars.add(new Car(rand.nextInt(300), yPosition, speed));
        cars.add(new Car(rand.nextInt(300) + 350, yPosition, speed));
    }

    @Override
    public void update() {
        for (Car car : cars) {
            car.update();
            // اگر ماشین از صفحه رد شد، برگرده به ابتدا
            if (car.getX() > 600) {
                car.setX(-50);
            } else if (car.getX() < -50 && speed < 0) {
                car.setX(600);
            }
        }
    }

    public List<Car> getCars() {
        return cars;
    }
}
