import javax.swing.*;
import java.io.*;
import mySquare;

public class myPlayer {
    //player sprite
    private BufferedImage image;
    //the square the player is on
    private mySquare square;

    public myPlayer() {
        this.image = ImageIO.read(new File("./myPlayer.png"));
        this.square = null;
    }

    public void setSquare(mySquare square) {
        this.square = square;
    }

    public void move(mySquare square) {
        if (this.square) {
            this.square.removePlayer;
        }
        this.square = square;
        this.square.addPlayer(this)
    }

    public JLabel gui() {
        return new JLabel(new ImageIcon(this.image));
    }
}
