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
        //try to load image file for player sprite
        try {
            this.image = ImageIO.read(new File("./myPlayer.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void setSquare(mySquare square) {
        //set the initial square of the player
        this.square = square;
    }

    public void move(mySquare square) {
        //move the player to a square
        this.square.removePlayer();

        this.square = square;
        this.square.addPlayer(this);
    }

    public JLabel gui() {
        //returns jlabel of player sprite to be displayed
        return new JLabel(new ImageIcon(this.image));
    }
}
