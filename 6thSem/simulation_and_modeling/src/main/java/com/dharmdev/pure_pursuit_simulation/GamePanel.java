package com.dharmdev.pure_pursuit_simulation;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel {
    double fX = 50, fY = 50; 
    double bX = 600, bY = 100;
    double waveFreq = 0.05; // Curve intensity
    ArrayList<Point> bombs = new ArrayList<>();
    int[] buildingHeights = new int[16];
    
    // Background decorations
    ArrayList<ShapeData> decorShapes = new ArrayList<>();
    
    String result = "";
    Timer t;
    JButton restartBtn;
    Random r = new Random();

    // Data class for background shapes
    class ShapeData {
        int x, y, type;
        ShapeData(int x, int y, int type) { 
            this.x = x; this.y = y; this.type = type; 
        }
    }

    public GamePanel() {
        setLayout(null);
        setBackground(Color.WHITE);
        
        // Initialize buildings and background shapes
        for(int i = 0; i < 16; i++) buildingHeights[i] = 50 + r.nextInt(100);
        for(int i = 0; i < 8; i++) {
            decorShapes.add(new ShapeData(r.nextInt(750), r.nextInt(300), r.nextInt(2)));
        }
        
        // Restart Button
        restartBtn = new JButton("Restart");
        restartBtn.setBounds(300, 300, 200, 40);
        restartBtn.setVisible(false);
        restartBtn.addActionListener(e -> resetGame());
        add(restartBtn);
        
        startTimer();
    }

    private void startTimer() {
        t = new Timer(100, e -> {
            moveEntities();
            repaint();
        });
        t.start();
    }

    private void resetGame() {
        if (t != null) t.stop();
        fX = 50; fY = 50;
        bX = 600; 
        bY = 100 + r.nextInt(150); // Random starting height
        waveFreq = 0.03 + (r.nextDouble() * 0.04); // Randomize curve intensity
        
        bombs.clear();
        result = "";
        restartBtn.setVisible(false);
        startTimer();
    }

    private void moveEntities() {
        // 1. Move Bomber with randomized wave
        bX -= 5;
        bY = 150 + Math.sin(bX * waveFreq) * 100;
        
        // 2. Calculate Distance
        double dist = Math.sqrt(Math.pow(bY - fY, 2) + Math.pow(bX - fX, 2));

        // 3. Pure Pursuit Math
        if (dist > 0) {
            double sinTheta = (bY - fY) / dist;
            double cosTheta = (bX - fX) / dist;
            
            // Fighter speed: 6.0 is well-balanced
            fX += 6.0 * cosTheta;
            fY += 6.0 * sinTheta;
        }

        // 4. Collision/Win check
        if (dist < 15) {
            result = "Fighter Wins! Target Destroyed.";
            endGame();
        } else if (bX < 0) {
            result = "Target Escaped!";
            endGame();
        }

        // 5. Random Bombing
        if (r.nextInt(10) == 0) bombs.add(new Point((int)bX, (int)bY));
        for (Point p : bombs) p.y += 10;
    }

    private void endGame() {
        t.stop();
        restartBtn.setVisible(true);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // 1. Draw Random Background Shapes (Clouds/Obstacles)
        g.setColor(new Color(220, 230, 255)); // Light blue-ish
        for (ShapeData s : decorShapes) {
            if (s.type == 0) g.fillOval(s.x, s.y, 50, 30); // Cloud-like Oval
            else {
                int[] xPoints = {s.x, s.x + 20, s.x + 40};
                int[] yPoints = {s.y + 30, s.y, s.y + 30};
                g.fillPolygon(xPoints, yPoints, 3); // Background Triangle
            }
        }

        // 2. Draw Buildings
        g.setColor(Color.GRAY);
        for(int i = 0; i < 16; i++) {
            g.fillRect(i * 50, 550 - buildingHeights[i], 40, buildingHeights[i]);
        }
        
        // 3. Draw Fighter (Triangle Jet)
        g.setColor(Color.BLUE);
        int[] fXPoints = {(int)fX, (int)fX + 30, (int)fX};
        int[] fYPoints = {(int)fY, (int)fY + 15, (int)fY + 30};
        g.fillPolygon(fXPoints, fYPoints, 3);
        
        // 4. Draw Bomber (Composite Body + Cockpit)
        g.setColor(Color.RED);
        g.fillOval((int)bX, (int)bY, 40, 20); // Main Body
        g.setColor(Color.DARK_GRAY);
        g.fillOval((int)bX + 10, (int)bY - 5, 20, 10); // Cockpit
        
        // 5. Draw Bombs
        g.setColor(Color.BLACK);
        for (Point p : bombs) g.fillOval(p.x, p.y, 5, 5);
        
        // 6. Draw Result
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString(result, 250, 250);
    }
}
