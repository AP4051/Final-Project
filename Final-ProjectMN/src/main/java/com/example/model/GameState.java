package com.example.model;

public class GameState {
    private Chicken chicken;
    private int score;

    public GameState() {
        this.chicken = new Chicken(280, 550); // موقعیت اولیه مرغ
        this.score = 0;
    }

    public Chicken getChicken() {
        return chicken;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
