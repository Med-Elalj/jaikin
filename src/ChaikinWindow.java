import javax.swing.*;

public class ChaikinWindow extends JFrame {

    public ChaikinWindow() {
        setTitle("Chaikin Algorithm - Java Version");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        DrawingPanel panel = new DrawingPanel();
        add(panel);

        setVisible(true);

        // Request focus so key events work
        panel.requestFocusInWindow();
    }
}