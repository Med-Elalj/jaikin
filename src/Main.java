// // Main.java
// import javax.swing.*;

// public class Main {
//     public static void main(String[] args) {
//         SwingUtilities.invokeLater(() -> {
//             JFrame frame = new JFrame("Chaikin's Algorithm");
//             frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//             frame.setSize(800, 600);
            
//             ChaikinPanel panel = new ChaikinPanel();
//             frame.add(panel);
            
//             frame.setVisible(true);
//         });
//     }
// }

 import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Chaikin Curve");
            ChaikinPanel panel = new ChaikinPanel();
            
            frame.add(panel);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            
            // Request focus for key events
            panel.requestFocusInWindow();
        });
    }
}
