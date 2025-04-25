package Display;
import javax.swing.*;
import Map.GameMap;
import Player.Player;
import java.util.ArrayList;

public class DisplayMap {
    private final JPanel panel;
    private final GameMap map;
    private final ArrayList<Player> players;
    private DisplayLocation[][] locations;
    public DisplayMap(GameMap map,ArrayList<Player> players) {
        this.map = map;
        this.players = players;
    }

    public JPanel getPanel() {
        return this.panel;
    }

    public void selectWorker(Worker worker) {
        for (int i = 0; i < this.map.getWidth(); i++) {
            for (int j = 0; j < this.map.getHeight(); i++) {
                this.locations[i][j].setWorker(worker);
                this.locations[i][j].refresh();
            }
        }
    }
}


