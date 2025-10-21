import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

public class CanvasScreen extends JPanel {

    private Color brushColor = Color.BLACK;
    private boolean isEraser = false;
    private int brushSize = 5;
    private BufferedImage canvasImage;

    public CanvasScreen(PaintApp app) {
        setLayout(new BorderLayout());

        // <---TopBar tools--->
        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(e -> app.showHomeScreen());

        JButton colorBtn = new JButton("Pick Color");
        colorBtn.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Pick Brush Color", brushColor);
            if (chosen != null) {
                brushColor = chosen;
                isEraser = false;
            }
        });

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.add(backBtn);
        topBar.add(colorBtn);
        add(topBar, BorderLayout.NORTH);

        // <--- SideBar tools --->
        JPanel leftTools = new JPanel();
        leftTools.setLayout(new BoxLayout(leftTools, BoxLayout.Y_AXIS));

        JButton brushBtn = new JButton("Brush");
        JButton eraserBtn = new JButton("Eraser");

        Dimension btnSize = new Dimension(100, 40);
        brushBtn.setMaximumSize(btnSize);
        eraserBtn.setMaximumSize(btnSize);

        brushBtn.addActionListener(e -> isEraser = false);
        eraserBtn.addActionListener(e -> isEraser = true);

        leftTools.add(Box.createVerticalStrut(10));
        leftTools.add(brushBtn);
        leftTools.add(Box.createVerticalStrut(5));
        leftTools.add(eraserBtn);

        add(leftTools, BorderLayout.WEST);

        // <--- Brush size button --->
        JButton brushSizeBtn = new JButton("Brush Size");
        brushSizeBtn.setMaximumSize(btnSize);
        brushSizeBtn.addActionListener(e -> { setBrushSize();});
        leftTools.add(brushSizeBtn);

        // <--- Shape Buttons --->
        JButton rectBtn = new JButton("Rectangle");
        JButton ovalBtn = new JButton("Oval");

        rectBtn.setMaximumSize(btnSize);
        ovalBtn.setMaximumSize(btnSize);

        leftTools.add(rectBtn);
        leftTools.add(ovalBtn);

        javax.swing.JCheckBox fillCheck = new javax.swing.JCheckBox("Fill Shape");
        fillCheck.setOpaque(false);
        //fillCheck.addActionListener(e -> fillShape = fillCheck.isSelected());
        leftTools.add(fillCheck);


        // Center drawing panel
        DrawingPanel drawingPanel = new DrawingPanel();
        add(drawingPanel, BorderLayout.CENTER);
    }

    private void setBrushSize() {

    JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Brush Size", true);
    dialog.setUndecorated(true);
    dialog.setSize(300, 180);
    dialog.setLayout(new BorderLayout());
    dialog.getRootPane().setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 2, true));

    JPanel content = new JPanel();
    content.setBackground(new Color(250, 250, 250));
    content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
    content.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    JLabel label = new JLabel("Set Brush Size");
    label.setFont(new Font("SansSerif", Font.BOLD, 16));
    label.setAlignmentX(Component.CENTER_ALIGNMENT);

    JSpinner spinner = new JSpinner(new SpinnerNumberModel(brushSize, 1, 100, 1));
    spinner.setFont(new Font("SansSerif", Font.PLAIN, 14));
    spinner.setMaximumSize(new Dimension(80, 30));
    spinner.setAlignmentX(Component.CENTER_ALIGNMENT);

    JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
    btnPanel.setOpaque(false);

    JButton applyBtn = new JButton("Apply");
    JButton cancelBtn = new JButton("Cancel");

    applyBtn.setFocusPainted(false);
    cancelBtn.setFocusPainted(false);

    applyBtn.addActionListener(e -> {
        brushSize = (int) spinner.getValue();
        dialog.dispose();
    });

    cancelBtn.addActionListener(e -> dialog.dispose());

    btnPanel.add(applyBtn);
    btnPanel.add(cancelBtn);

    content.add(label);
    content.add(Box.createVerticalStrut(10));
    content.add(spinner);
    content.add(Box.createVerticalStrut(20));
    content.add(btnPanel);

    dialog.add(content, BorderLayout.CENTER);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);
}


    private class DrawingPanel extends JPanel {
        private Point lastPoint = null;

        public DrawingPanel() {
            setBackground(Color.WHITE);

            MouseAdapter ma = new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    lastPoint = e.getPoint();
                    ensureCanvas();
                }

                @Override
                public void mouseDragged(MouseEvent e) {
                    Point current = e.getPoint();
                    Graphics2D g2d = canvasImage.createGraphics();
                    g2d.setStroke(new BasicStroke(brushSize, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

                    if (isEraser) {
                        g2d.setComposite(AlphaComposite.Clear); // erase pixels
                    } else {
                        g2d.setComposite(AlphaComposite.SrcOver);
                        g2d.setColor(brushColor);
                    }

                    g2d.drawLine(lastPoint.x, lastPoint.y, current.x, current.y);
                    g2d.dispose();
                    lastPoint = current;
                    repaint();
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    lastPoint = null;
                }
            };

            addMouseListener(ma);
            addMouseMotionListener(ma);
        }

        // Make sure canvasImage exists
        private void ensureCanvas() {
            if (canvasImage == null) {
                canvasImage = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = canvasImage.createGraphics();
                g2d.setColor(Color.WHITE);
                g2d.fillRect(0, 0, canvasImage.getWidth(), canvasImage.getHeight());
                g2d.dispose();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (canvasImage != null) {
                g.drawImage(canvasImage, 0, 0, null);
            }
        }
    }
}
