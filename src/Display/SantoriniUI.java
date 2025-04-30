package Display;

import javax.swing.*;

public class SantoriniUI {
    private JFrame frame;

    public SantoriniUI() {
        frame = new JFrame("Santorini Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800); // size of window

        // Add main panel
        frame.add(new MainPanel());

        frame.setVisible(true);
    }
}