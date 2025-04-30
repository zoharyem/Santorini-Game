package Display;

import javax.swing.*;
import java.awt.*;

public class MainPanel extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw a 5x5 grid for Santorini
        int tileSize = getWidth() / 5;
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                g.drawRect(col * tileSize, row * tileSize, tileSize, tileSize);
            }
        }

        // Later: Draw workers, buildings, etc., based on GameEngine state
    }
}