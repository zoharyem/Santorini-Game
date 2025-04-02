import javax.swing.*;
import java.awt.Color;
import myPlayer;

public class mySquare {
    private myPlayer player;
    private JPanel panel;
    public mySquare(myPlayer player) {
        this.player = player;
    }

    public void addPlayer(myPlayer player) {
        this.player = player;
    }
    public void removePlayer () {
        this.player = null;
    }

    public gui() {
        panel = new JPanel();

    }
}
