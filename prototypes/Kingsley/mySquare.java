import javax.swing.*;

public class mySquare {
    private myPlayer player;
    private final myMap map;
    public mySquare(myMap map) {
        this.map = map;
    }

    public void addPlayer(myPlayer player) {
        this.player = player;
    }
    public void removePlayer() {
        this.player = null;
    }
    public myMap getMap() {
        return this.map;
    }
    public JPanel gui() {
        JPanel panel = new JPanel();
        if (this.player != null) {
            panel.add(this.player.gui());
        }
        MoveAction moveAction = new MoveAction(this);
        panel.addMouseListener(moveAction);
        return panel;
    }
}
