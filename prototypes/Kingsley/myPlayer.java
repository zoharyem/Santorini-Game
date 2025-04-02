import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.*;

public class myPlayer {
    //player sprite
    private final BufferedImage image;
    //the square the player is on
    private mySquare square;

    public myPlayer() {
        try {
            this.image = ImageIO.read(new File("./myPlayer.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.square = null;
    }

    public void setSquare(mySquare square) {
        this.square = square;
    }

    public void move(mySquare square) {

        this.square.removePlayer();

        this.square = square;
        this.square.addPlayer(this);
    }

    public JLabel gui() {
        return new JLabel(new ImageIcon(this.image));
    }
}
