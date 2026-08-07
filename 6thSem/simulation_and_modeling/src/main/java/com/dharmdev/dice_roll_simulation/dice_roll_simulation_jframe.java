package com.dharmdev.dice_roll_simulation;

import java.awt.Color;
import java.awt.Graphics;

public class dice_roll_simulation_jframe extends javax.swing.JFrame {
 
     int c;

    public dice_roll_simulation_jframe() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
   
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Number on Dice");

        jButton1.setText("Roll Dice");
    }


    


    private void jButton1ActionPerformed() {

        double a =Math.random()*(6-1+1)+1;
        int b=(int) a;
        jLabel1.setText(Integer.toString(b));
        pass(b);
    }
    



    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new dice_roll_simulation_jframe().setVisible(true));
    }
    
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;

    private void pass(int b) {
        
        this.c= b;
        repaint();
    }

    public void paint(Graphics g){
        super.paint(g);
        g.setColor(Color.WHITE);
        g.fillRect(50, 50, 100, 100); 
        g.setColor(Color.BLACK);
        g.drawRect(50, 50, 100, 100); 

 switch (c) {
    case 1:
       
        g.fillOval(95, 95, 10, 10);
        break;

    case 2:
   
        g.fillOval(65, 65, 10, 10);
        g.fillOval(125, 125, 10, 10);
        break;

    case 3:
       
        g.fillOval(65, 65, 10, 10);
        g.fillOval(95, 95, 10, 10);
        g.fillOval(125, 125, 10, 10);
        break;

    case 4:

        g.fillOval(65, 65, 10, 10);  
        g.fillOval(125, 65, 10, 10); 
        g.fillOval(65, 125, 10, 10); 
        g.fillOval(125, 125, 10, 10);
        break;

    case 5:
       
        g.fillOval(65, 65, 10, 10);  // Top-Left
        g.fillOval(125, 65, 10, 10); // Top-Right
        g.fillOval(95, 95, 10, 10);   // Center
        g.fillOval(65, 125, 10, 10); // Bottom-Left
        g.fillOval(125, 125, 10, 10);// Bottom-Right
        break;

    case 6:
       
        g.fillOval(65, 65, 10, 10);  // Top-Left
        g.fillOval(65, 95, 10, 10);  // Middle-Left
        g.fillOval(65, 125, 10, 10); // Bottom-Left
        
        g.fillOval(125, 65, 10, 10); // Top-Right
        g.fillOval(125, 95, 10, 10); // Middle-Right
        g.fillOval(125, 125, 10, 10);// Bottom-Right
        break;
        
    default:
        System.out.println("Invalid dice roll value: " + c);
        break;
}
               
    }
}
