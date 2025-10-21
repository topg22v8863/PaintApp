import java.awt.Color;
import java.awt.Font;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class HomeScreen extends JPanel {

    public HomeScreen(PaintApp app) {
        // <--- set up home screen panel --->
        setBackground(new Color(0, 31, 63));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setAlignmentX(JPanel.CENTER_ALIGNMENT);

        // Labels and button 
        JLabel welcomeLabel = new JLabel("Welcome to");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 36));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setAlignmentX(JLabel.CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel("APP TITLE GOES HERE");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 60));
        titleLabel.setForeground(Color.CYAN);
        titleLabel.setAlignmentX(JLabel.CENTER_ALIGNMENT);

        JLabel sloganLabel = new JLabel("iSlogan singena apha!");
        sloganLabel.setFont(new Font("Arial", Font.ITALIC, 28));
        sloganLabel.setForeground(Color.yellow);
        sloganLabel.setAlignmentX(JLabel.CENTER_ALIGNMENT);

        JButton startBtn = new JButton("Start Drawing");
        startBtn.setFont(new Font("Arial", Font.BOLD, 24));
        startBtn.setAlignmentX(JButton.CENTER_ALIGNMENT);
        startBtn.addActionListener(e -> app.showCanvasScreen());

        // --- Add spacing and components ---
        add(Box.createVerticalGlue()); // pushes content to center
        add(welcomeLabel);
        add(Box.createVerticalStrut(20));
        add(titleLabel);
        add(Box.createVerticalStrut(15));
        add(sloganLabel);
        add(Box.createVerticalStrut(30));
        add(startBtn);
        add(Box.createVerticalGlue());
    }
}
