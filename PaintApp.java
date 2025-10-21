import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class PaintApp{
    private JFrame frame;
    private HomeScreen homeScreen;
    private CanvasScreen canvasScreen;

    public PaintApp() {
        // <---Frame Setup--->
        frame = new JFrame("Name of the app goes here");
        frame.setSize(1000, 800);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Initialize screens
        homeScreen = new HomeScreen(this);
        canvasScreen = new CanvasScreen(this);

        // Show home screen first
        frame.add(homeScreen);

        frame.setVisible(true);
    }

    // Switch from home screen → canvas
    public void showCanvasScreen() {
        frame.getContentPane().removeAll();
        frame.add(canvasScreen);
        frame.revalidate();
        frame.repaint();
    }

    // Switch from canvas → home
    public void showHomeScreen() {
        frame.getContentPane().removeAll();
        frame.add(homeScreen);
        frame.revalidate();
        frame.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PaintApp());
    }

}

    


