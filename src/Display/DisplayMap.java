package Display;
import javax.swing.*;
import Map.GameMap;
import Player.*;

import java.awt.*;
import java.util.ArrayList;

public class DisplayMap implements DisplayElement{
    private final JPanel panel;
    private final GameMap map;
    private final ArrayList<Player> players;
    private DisplayLocation[][] locations;
    public DisplayMap(GameMap map,ArrayList<Player> players,) {
        this.map = map;
        this.players = players;
        this.panel = new JPanel(new GridLayout(this.map.getHeight(),this.map.getWidth()));
        this.locations = new DisplayLocation[this.map.getWidth()][this.map.getHeight()];
        this.setPanel();
    }

    public JPanel getPanel() {
        return this.panel;
    }

    public void setPanel() {
        for (int j = 0; j < this.map.getHeight(); j++) {
            for (int i = 0; i < this.map.getWidth(); i++) {
                this.locations[j][i] = new DisplayLocation(this.map,j,i,this.players,new SelectWorker(this));
                this.panel.add(this.locations[j][i].getPanel());
            }
        }
    }

    public void refresh() {
        this.panel.removeAll();
        this.setPanel();
        this.panel.repaint();
        this.panel.revalidate();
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


