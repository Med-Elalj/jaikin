import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class DrawingPanel extends JPanel {

    private final List<Point2D> controlPoints = new ArrayList<>();
    private List<Point2D[]> lines = new ArrayList<>();

    private boolean animating = false;
    private int iteration = 0;
    private final int maxIterations = 7;

    private final Timer timer;

    public DrawingPanel() {
        setBackground(Color.BLACK);

        timer = new Timer(2000, e -> nextIteration());

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!animating) {
                    controlPoints.add(new Point2D(e.getX(), e.getY()));
                    repaint();
                }
            }
        });

        setFocusable(true);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    System.exit(0);
                }

                if (e.getKeyCode() == KeyEvent.VK_DELETE) {
                    resetAll();
                    repaint();
                }

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    startAnimation();
                }
            }
        });
    }

    // ---------- Animation logic ---------- ///
    private void startAnimation() {
        if (controlPoints.size() == 1) {
            return;
        }

        if (controlPoints.size() == 2) {
            lines = Chaikin.connectPoints(controlPoints);
            repaint();
            return;
        }

        if (controlPoints.size() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Please add at least 2 points!",
                    "Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        lines = Chaikin.connectPoints(controlPoints);
        animating = true;
        iteration = 0;
        timer.start();
        repaint();
    }

    private void nextIteration() {
        if (iteration >= maxIterations) {
            iteration = 0;
            lines = Chaikin.connectPoints(controlPoints);
            repaint();
            return;
        }

        List<Point2D> pts = Chaikin.chaikinIteration(lines);
        lines = Chaikin.connectPoints(pts);

        iteration++;
        repaint();
    }

    private void resetAll() {
        animating = false;
        iteration = 0;
        controlPoints.clear();
        lines.clear();
        timer.stop();
    }

    // ---------- Drawing ---------- ///
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setColor(Color.WHITE);

        for (Point2D p : controlPoints) {
            g2.drawOval((int) p.x - 3, (int) p.y - 3, 6, 6);
        }

        g2.setColor(Color.MAGENTA);
        for (Point2D[] line : lines) {
            g2.drawLine(
                    (int) line[0].x,
                    (int) line[0].y,
                    (int) line[1].x,
                    (int) line[1].y);
        }
    }
}