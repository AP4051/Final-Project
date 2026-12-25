package com.example.view;

import javax.swing.JFrame;

public class GameWindow extends JFrame {
    public GameWindow() {
        setTitle("Crossy Road - Java Swing");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // ساخت و افزودن پنل بازی (بدون ارسال آرگومان)
        GamePanel gamePanel = new GamePanel();
        add(gamePanel);
    }
}
