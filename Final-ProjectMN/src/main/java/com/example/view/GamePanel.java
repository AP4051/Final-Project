package com.example.view;

import com.example.model.Car;
import com.example.model.Chicken;
import com.example.model.GameState;
import com.example.model.RoadLane;
import com.example.model.RiverLane;
import com.example.model.Log;
import com.example.model.SaveManager;

import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {
    private GameState gameState;
    private final Timer timer;
    private final List<RoadLane> roadLanes;
    private final List<RiverLane> riverLanes;
    private final Random random;
    
    private int gameStatus = 0; // 0: منو، 1: بازی، 2: باخت
    private int finalScore = 0;
    private int cameraOffset = 0;
    
    private long roundStartTime = 0;
    private String playerName = "Player";
    private int bestScore = 0;
    private int totalDeaths = 0;

    // تصاویر گرافیکی بازی
    private Image chickenImg;
    private Image carImg;
    private Image logImg;

    public GamePanel() {
        this.gameState = new GameState();
        this.roadLanes = new ArrayList<>();
        this.riverLanes = new ArrayList<>();
        this.random = new Random();
        
        loadImages();
        initLanes();

        setBackground(new Color(144, 238, 144));
        setFocusable(true);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (gameStatus == 0) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        gameStatus = 1;
                        gameState = new GameState();
                        cameraOffset = 0;
                        roundStartTime = System.currentTimeMillis();
                        initLanes();
                    } else if (e.getKeyCode() == KeyEvent.VK_N) {
                        String inputName = JOptionPane.showInputDialog(GamePanel.this, "Enter Player Name:", playerName);
                        if (inputName != null && !inputName.trim().isEmpty()) {
                            playerName = inputName.trim();
                        }
                    } else if (e.getKeyCode() == KeyEvent.VK_L) {
                        GameState loadedState = SaveManager.loadGame();
                        if (loadedState != null) {
                            gameState = loadedState;
                            gameStatus = 1;
                            cameraOffset = 0;
                            roundStartTime = System.currentTimeMillis();
                        }
                    } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                        System.exit(0);
                    }
                } else if (gameStatus == 2) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        gameStatus = 1;
                        gameState = new GameState();
                        cameraOffset = 0;
                        roundStartTime = System.currentTimeMillis();
                        initLanes();
                    } else if (e.getKeyCode() == KeyEvent.VK_M) {
                        gameStatus = 0;
                    }
                } else if (gameStatus == 1) {
                    Chicken chicken = gameState.getChicken();
                    int x = chicken.getX();
                    int y = chicken.getY();

                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_UP:
                            chicken.setPosition(x, y - 25);
                            gameState.addScore(1);
                            cameraOffset += 25;
                            
                            if (gameState.getScore() > bestScore) {
                                bestScore = gameState.getScore();
                            }
                            
                            int lastY = -150;
                            if (!roadLanes.isEmpty()) {
                                lastY = Math.min(roadLanes.get(roadLanes.size() - 1).getYPosition(), 
                                                 riverLanes.isEmpty() ? 0 : riverLanes.get(riverLanes.size() - 1).getYPosition());
                            }
                            
                            if (lastY + cameraOffset > -150) {
                                if (random.nextBoolean()) {
                                    int speed = random.nextBoolean() ? random.nextInt(3) + 2 : -(random.nextInt(3) + 2);
                                    roadLanes.add(new RoadLane(lastY - 100, speed));
                                } else {
                                    int speed = random.nextBoolean() ? 2 : -2;
                                    riverLanes.add(new RiverLane(lastY - 100, speed));
                                }
                            }
                            break;
                        case KeyEvent.VK_DOWN:
                            chicken.setPosition(x, y + 25);
                            break;
                        case KeyEvent.VK_LEFT:
                            chicken.setPosition(x - 20, y);
                            break;
                        case KeyEvent.VK_RIGHT:
                            chicken.setPosition(x + 20, y);
                            break;
                        case KeyEvent.VK_S:
                            SaveManager.saveGame(gameState);
                            break;
                        case KeyEvent.VK_L:
                            GameState loadedState = SaveManager.loadGame();
                            if (loadedState != null) {
                                gameState = loadedState;
                            }
                            break;
                        case KeyEvent.VK_ESCAPE:
                            gameStatus = 0;
                            break;
                    }
                }
                repaint();
            }
        });

        timer = new Timer(16, this);
        timer.start();
    }

    private void loadImages() {
        try {
            URL chickenUrl = getClass().getResource("/assets/chicken.png");
            URL carUrl = getClass().getResource("/assets/car.png");
            URL logUrl = getClass().getResource("/assets/log.png");

            if (chickenUrl != null) chickenImg = ImageIO.read(chickenUrl);
            if (carUrl != null) carImg = ImageIO.read(carUrl);
            if (logUrl != null) logImg = ImageIO.read(logUrl);
            
        } catch (IOException e) {
            System.out.println("Could not load asset images, falling back to shapes: " + e.getMessage());
        }
    }

    private void initLanes() {
        roadLanes.clear();
        riverLanes.clear();
        roadLanes.add(new RoadLane(350, 2));
        riverLanes.add(new RiverLane(230, -2));
        roadLanes.add(new RoadLane(110, 3));
        riverLanes.add(new RiverLane(-10, 2));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameStatus == 1) {
            long elapsed = System.currentTimeMillis() - roundStartTime;
            if (elapsed > 3000) {
                cameraOffset += 1; 
                Chicken chicken = gameState.getChicken();
                chicken.setPosition(chicken.getX(), chicken.getY() + 1);
            }

            Chicken chicken = gameState.getChicken();

            if (chicken.getY() > getHeight() - 20) {
                triggerGameOver();
            }

            for (RoadLane lane : roadLanes) {
                lane.update();
                for (Car car : lane.getCars()) {
                    int carRealY = car.getY() + cameraOffset;
                    if (chicken.getX() < car.getX() + 70 &&
                        chicken.getX() + 30 > car.getX() &&
                        chicken.getY() < carRealY + 7 + 36 &&
                        chicken.getY() + 30 > carRealY + 7) {
                        triggerGameOver();
                    }
                }
            }

            boolean onAnyRiver = false;
            boolean ridingLog = false;

            for (RiverLane river : riverLanes) {
                river.update(getWidth());
                int riverRealY = river.getYPosition() + cameraOffset;

                if (chicken.getY() >= riverRealY && chicken.getY() <= riverRealY + 40) {
                    onAnyRiver = true;
                    for (Log log : river.getLogs()) {
                        int logRealX = log.getX();
                        if (chicken.getX() + 15 >= logRealX && chicken.getX() + 15 <= logRealX + log.getWidth()) {
                            ridingLog = true;
                            chicken.setPosition(chicken.getX() + log.getSpeed(), chicken.getY());
                            break;
                        }
                    }
                }
            }

            if (onAnyRiver && !ridingLog) {
                triggerGameOver();
            }

            repaint();
        }
    }

    private void triggerGameOver() {
        finalScore = gameState.getScore();
        if (finalScore > bestScore) {
            bestScore = finalScore;
        }
        totalDeaths++;
        gameStatus = 2;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (gameStatus == 0) {
            g.setColor(new Color(40, 40, 40));
            g.fillRect(0, 0, getWidth(), getHeight());

            g.setColor(Color.YELLOW);
            g.setFont(g.getFont().deriveFont(32f));
            g.drawString("CROSSY ROAD - JAVA", 100, 150);

            g.setColor(Color.LIGHT_GRAY);
            g.setFont(g.getFont().deriveFont(16f));
            g.drawString("Player Name: " + playerName, 150, 210);
            g.drawString("Best Score: " + bestScore, 150, 240);
            g.drawString("Total Deaths: " + totalDeaths, 150, 270);

            g.setColor(Color.WHITE);
            g.setFont(g.getFont().deriveFont(18f));
            g.drawString("Press [ ENTER ] -> New Game", 150, 330);
            g.drawString("Press [ N ]     -> Change Name", 150, 365);
            g.drawString("Press [ L ]     -> Load Game", 150, 400);
            g.drawString("Press [ ESC ]   -> Exit", 150, 435);
            return;
        }

        if (gameStatus == 2) {
            g.setColor(new Color(50, 50, 50));
            g.fillRect(0, 0, getWidth(), getHeight());

            g.setColor(Color.RED);
            g.setFont(g.getFont().deriveFont(36f));
            g.drawString("GAME OVER", 175, 180);

            g.setColor(Color.WHITE);
            g.setFont(g.getFont().deriveFont(18f));
            g.drawString("Player: " + playerName, 215, 220);
            g.drawString("Final Score: " + finalScore, 215, 250);
            g.drawString("Best Score: " + bestScore, 215, 280);
            g.drawString("Total Deaths: " + totalDeaths, 205, 310);

            g.setFont(g.getFont().deriveFont(16f));
            g.drawString("Press [ ENTER ] to Try Again", 175, 370);
            g.drawString("Press [ M ] to Main Menu", 185, 405);
            return;
        }

        // رسم لاین‌های جاده و ماشین‌ها
        for (RoadLane lane : roadLanes) {
            int currentY = lane.getYPosition() + cameraOffset;
            g.setColor(Color.DARK_GRAY);
            g.fillRect(0, currentY, getWidth(), 50);
            
            g.setColor(Color.YELLOW);
            for (int i = 0; i < getWidth(); i += 40) {
                g.fillRect(i, currentY + 23, 20, 4);
            }

            for (Car car : lane.getCars()) {
                if (carImg != null) {
                    int x = car.getX();
                    int y = currentY + 7;
                    int w = 70;
                    int h = 36;
                    
                    // اصلاح جهت ماشین بر اساس سرعت
                    if (car.getSpeed() > 0) {
                        g.drawImage(carImg, x + w, y, x, y + h, 0, 0, carImg.getWidth(null), carImg.getHeight(null), this);
                    } else {
                        g.drawImage(carImg, x, y, w, h, this);
                    }
                } else {
                    g.setColor(Color.RED);
                    g.fillRect(car.getX(), currentY + 10, 70, 30);
                }
            }
        }

        // رسم لاین‌های رودخانه و کنده‌ها
        for (RiverLane river : riverLanes) {
            int currentY = river.getYPosition() + cameraOffset;
            g.setColor(new Color(30, 144, 255));
            g.fillRect(0, currentY, getWidth(), 50);

            for (Log log : river.getLogs()) {
                if (logImg != null) {
                    g.drawImage(logImg, log.getX(), currentY + 6, log.getWidth(), 38, this);
                } else {
                    g.setColor(new Color(139, 69, 19));
                    g.fillRoundRect(log.getX(), currentY + 8, log.getWidth(), 34, 10, 10);
                }
            }
        }

        // رسم مرغ
        Chicken chicken = gameState.getChicken();
        if (chickenImg != null) {
            g.drawImage(chickenImg, chicken.getX() - 7, chicken.getY() - 7, 45, 45, this);
        } else {
            g.setColor(Color.YELLOW);
            g.fillOval(chicken.getX(), chicken.getY(), 35, 35);
            g.setColor(Color.BLACK);
            g.drawOval(chicken.getX(), chicken.getY(), 35, 35);
        }

        // HUD اطلاعات بالا
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(10, 10, 220, 115);

        g.setColor(Color.WHITE);
        g.setFont(g.getFont().deriveFont(14f));
        g.drawString("Player: " + playerName, 20, 30);
        g.drawString("Score: " + gameState.getScore(), 20, 50);
        g.drawString("Best Score: " + bestScore, 20, 70);
        g.drawString("Deaths: " + totalDeaths, 20, 90);

        g.setColor(Color.BLACK);
        g.drawString("S: Save | L: Load | ESC: Menu", 20, 115);
    }
}
