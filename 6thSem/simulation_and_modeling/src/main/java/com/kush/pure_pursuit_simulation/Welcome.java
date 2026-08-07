
import javax.swing.*;
import java.awt.*;


public class Welcome extends JFrame {
    public Welcome() {
        setTitle("Pure Pursuit");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        JLabel t = new JLabel("Welcome Fighter VS Bomber");
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton b = new JButton("START");
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.addActionListener(e -> { 
    JFrame gameFrame = new JFrame("Simulation");
    gameFrame.setSize(800, 600); // CRITICAL: Frame must have size
    gameFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    gameFrame.setLocationRelativeTo(null);
    
    gameFrame.add(new GamePanel()); // Now adding the panel
    
    gameFrame.setVisible(true); // CRITICAL: Must be visible
    dispose(); // Close Welcome
});
        p.add(Box.createVerticalGlue());
        p.add(t);
        p.add(Box.createRigidArea(new Dimension(0, 20)));
        p.add(b);
        p.add(Box.createVerticalGlue());

        add(p);
        setVisible(true);
    }
    public static void main(String[] args) { new Welcome(); }
}
