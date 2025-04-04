import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class myMap {

    private final myPlayer player;
    private final JFrame frame = new JFrame("Kingsley's prototype");
    private JPanel panel;
    private final mySquare[] squares = {new mySquare(this),new mySquare(this),new mySquare(this),new mySquare(this),new mySquare(this),new mySquare(this),new mySquare(this),new mySquare(this),new mySquare(this)};

    public myMap() {
        //constructor
        this.player = new myPlayer();
        //player starts in middle panel
        this.squares[4].addPlayer(this.player);
        this.player.setSquare(this.squares[4]);
    }
    public myPlayer getPlayer() {
        //getter for player
        return this.player;
    }
    public void refresh() {
        //refreshes panel, called when player moves
        this.panel.removeAll();
        this.frame.remove(this.panel);
        for (mySquare square : this.squares) {
            this.panel.add(square.gui());
        }
        this.frame.add(this.panel);
        this.frame.setVisible(true);
    }

    public void gui() {
        //creates game GUI
        this.panel = new JPanel(new GridLayout(3, 3));
        this.frame.setSize(1920,1080);
        //to close program when frame closed
        this.frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent){
                System.exit(0);
            }
        });
        //add game squares to the panel
        for (mySquare square : this.squares) {
            this.panel.add(square.gui());
        }
        this.frame.add(this.panel);
        this.frame.setVisible(true);
    }
}

