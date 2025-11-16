import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class ChaikinPanel extends JPanel implements ActionListener, MouseListener, KeyListener {
    private List<Point2D> points;
    private List<Point2D> currentPoints;
    private boolean showLines;
    private int step;
    private boolean showMessage;
    private float messageTimer;
    private float timer;
    private Timer animationTimer;
    
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final float ANIMATION_DELAY = 0.75f; 
    private static final int MAX_STEPS = 7;
    private static final float FRAME_TIME = 0.016f; 
    
    //construct 
    public ChaikinPanel() {
        points = new ArrayList<>();
        currentPoints = new ArrayList<>();
        showLines = false;
        step = 0;
        showMessage = false;
        messageTimer = 0.0f;
        timer = 0.0f;
        
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        
        addMouseListener(this);
        addKeyListener(this);
        
        // tner for 60 fps 
        animationTimer = new Timer(16, this);
        animationTimer.start();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        drawInstructions(g2d);
        drawControlPoints(g2d);
        drawCurve(g2d);
        drawMessage(g2d);
    }
    
    private void drawInstructions(Graphics2D g2d) {
        g2d.setColor(Color.GREEN);
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString("> Mouse-Left-Button: Place points", 20, 20);
        g2d.drawString("> Enter: Start animation (need at least 2 points)", 20, 40);
        g2d.drawString("> C: Clear all points", 20, 60);
        g2d.drawString("> Esc: Exit the program", 20, 80);
    }
    
    private void drawControlPoints(Graphics2D g2d) {
        g2d.setColor(Color.GRAY);
        for (Point2D p : points) {
            int x = (int) p.getX();
            int y = (int) p.getY();
            g2d.drawOval(x - 2, y - 2, 4, 4);
        }
    }
    
    private void drawCurve(Graphics2D g2d) {
        if (!showLines) {
            return;
        }
        
        if (points.size() > 2) {
             g2d.setColor(Color.GREEN);
            g2d.setFont(new Font("Arial", Font.PLAIN, 18));
            String info = String.format("Step: %d/%d | Points: %d", 
                step + 1, MAX_STEPS, currentPoints.size());
            g2d.drawString(info, WIDTH - 230, HEIGHT - 20);
        }
        
        if (points.size() == 2) {
             g2d.setColor(Color.RED);
            g2d.setStroke(new BasicStroke(2));
            Point2D p1 = points.get(0);
            Point2D p2 = points.get(1);
            g2d.drawLine((int) p1.getX(), (int) p1.getY(), 
                        (int) p2.getX(), (int) p2.getY());
        } else if (currentPoints.size() >= 2) {
            // lets draw the cuurve
            g2d.setColor(Color.WHITE);
            g2d.setStroke(new BasicStroke(1));
            for (int i = 0; i < currentPoints.size() - 1; i++) {
                Point2D p1 = currentPoints.get(i);
                Point2D p2 = currentPoints.get(i + 1);
                g2d.drawLine((int) p1.getX(), (int) p1.getY(), 
                           (int) p2.getX(), (int) p2.getY());
            }
        }
    }

    //the messages 
    
    private void drawMessage(Graphics2D g2d) {
        if (showMessage) {
            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Arial", Font.BOLD, 20));
            g2d.drawString("Please place at least three points before starting the animation !!", 
                20, HEIGHT - 40);
            g2d.setColor(Color.ORANGE);
            g2d.setFont(new Font("Arial", Font.PLAIN, 16));
            g2d.drawString("Info: Two points will display a straight line.", 20, HEIGHT - 20);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
         if (showLines && step < MAX_STEPS) {
            timer += FRAME_TIME;
            if (timer >= ANIMATION_DELAY) {
                currentPoints = Chaikin.smooth(currentPoints);
                step++;
                timer = 0.0f;
                
                 if (step >= MAX_STEPS) {
                    step = 0;
                    currentPoints = new ArrayList<>(points);
                    timer = 0.0f;
                }
            }
        }
        
        if (showMessage) {
            messageTimer -= FRAME_TIME;
            if (messageTimer <= 0.0f) {
                showMessage = false;
            }
        }
        
        repaint();
    }
    
    //mose handl
    @Override
    public void mouseClicked(MouseEvent e) {
        if (!showLines && e.getButton() == MouseEvent.BUTTON1) {
            points.add(new Point2D(e.getX(), e.getY()));
            repaint();
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_ESCAPE:
                System.exit(0);
                break;
                
            case KeyEvent.VK_C:
                clearAll();
                break;
                
            case KeyEvent.VK_ENTER:
                startAnimation();
                break;
        }
    }
    ///clear bunusa 
    
    private void clearAll() {
        points.clear();
        currentPoints.clear();
        showLines = false;
        showMessage = false;
        step = 0;
        timer = 0.0f;
        repaint();
    }
    ///lets chikin 
    private void startAnimation() {
        if (points.size() > 2) {
            showMessage = false;
            showLines = true;
            step = 0;
            timer = 0.0f;
            currentPoints = new ArrayList<>(points);
        } else if (points.size() == 2) {
            showLines = true;
        } else {
            showMessage = true;
            messageTimer = 3.0f;
        }
        repaint();
    }
    
     @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
}