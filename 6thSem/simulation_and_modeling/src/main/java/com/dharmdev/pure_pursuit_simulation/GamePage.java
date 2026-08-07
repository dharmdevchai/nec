package com.dharmdev.pure_pursuit_simulation;
import javax.swing.*;
import java.awt.*;

public class GamePage extends JFrame {
    public GamePage() {
        setTitle("Simulation");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new GamePanel());
        setVisible(true);
    }
}
