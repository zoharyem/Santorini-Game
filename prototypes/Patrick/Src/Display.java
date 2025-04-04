import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Display {
    private final JFrame frame = new JFrame("Patricks's prototype");

    public void displayText(String text) {
        frame.setSize(800,600);
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent){
                System.exit(0);
            }
        });
        JLabel label = new JLabel(text);
        frame.add(label);
        frame.setVisible(true);
    }

}
