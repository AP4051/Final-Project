package com.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RiverLane {
    private int yPosition;
    private final List<Log> logs;
    private final int speed;

    public RiverLane(int yPosition, int speed) {
        this.yPosition = yPosition;
        this.speed = speed;
        this.logs = new ArrayList<>();
        
        Random rand = new Random();
        // ایجاد ۳ کنده درخت در این لاین رودخانه
        int logWidth = 80;
        for (int i = 0; i < 3; i++) {
            int logX = i * 200 + rand.nextInt(50);
            logs.add(new Log(logX, yPosition, logWidth, speed));
        }
    }

    public void update(int panelWidth) {
        for (Log log : logs) {
            log.update(panelWidth);
        }
    }

    public int getYPosition() {
        return yPosition;
    }

    public void setYPosition(int yPosition) {
        this.yPosition = yPosition;
        for (Log log : logs) {
            // به‌روزرسانی موقعیت عمودی کنده‌ها متناسب با لاین
        }
    }

    public List<Log> getLogs() {
        return logs;
    }

    public int getSpeed() {
        return speed;
    }
}
