import javax.swing.*;

public class mySquare {
    private myPlayer player;
    private final myMap map;
    public mySquare(myMap map) {
        this.map = map;
    }

    public void addPlayer(myPlayer player) {
        //adds player to this particular square
        this.player = player;
        this.player.setSquare(this);
    }
    public void removePlayer() {
        //removes player from this square
        this.player = null;
    }
    public myMap getMap() {
        //getter the game map
        return this.map;
    }
    public JPanel gui() {
        //display game 'square'. not visible unless player is on.
        JPanel panel = new JPanel();
        //if this square has a player show the player image
        if (this.player != null) {
            panel.add(this.player.gui());
        }
        //creates a move action to move the player to this square
        MoveAction moveAction = new MoveAction(this);
        //when the user presses on the panel the player will move to this square.
        panel.addMouseListener(moveAction);
        return panel;
    }
}
