package Display;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import Actions.Action;

import Map.Building;
import Map.GameMap;
import Map.Location;
import Player.Worker;
import java.util.ArrayList;
import Player.Player;
import java.util.List;

public class DisplayLocation implements DisplayElement {
    private final GameMap map;
    private final Location location;
    private final JPanel panel;
    private Worker selectedWorker;
    private final SelectWorker selectWorker;
    private ArrayList<BufferedImage> buildings;
    private String[] buildingRefs = {};
    private String[] playerRefs = {};
    private ArrayList<BufferedImage> playerIcons;
    private final ArrayList<Player> players;
    private final DisplayMap mapDisplay;


    public DisplayLocation(GameMap map, int x, int y, ArrayList<Player> players, SelectWorker selectWorker, DisplayMap mapDisplay) {
        this.map = map;
        this.location = map.getLocation(x,y);
        this.selectWorker = selectWorker;
        this.players = players;
        this.panel = new JPanel();
        this.mapDisplay = mapDisplay;
        this.loadImages();
        this.setPanel();
    }

    private void loadImages() {
        //for (String ref : this.buildingRefs) {
            //this.buildings.add(ImageIO.read(this.getClass().getResourceAsStream(ref)));
        //}
        //for (String ref : this.playerRefs) {
            //this.playerIcons.add(ImageIO.read(this.getClass().getResourceAsStream(ref)));
        //}
    }

    public void setWorker(Worker worker) {
        this.selectedWorker = worker;
    }

    public void selectAction(Action action) {
        this.mapDisplay.selectAction(action);
    }

    public JPanel getPanel() {
        return this.panel;
    }

    private JLabel getWorkerIcon(Worker thisWorker) {
        int playerNum = 0;
        for (Player player : this.players) {
            List<Worker> workers = player.getWorkers();
            for (Worker worker : workers) {
                if (thisWorker == worker) {
                    //return new JLabel(new ImageIcon(this.playerIcons[playerNum]));
                }
            }
            playerNum += 1;
        }
        return new JLabel();
    }

    public void setPanel() {
        this.panel.setMinimumSize(new Dimension(200, 100));

        this.panel.setBorder(BorderFactory.createLineBorder(Color.black));
        int layer = 0;
        JLayeredPane pane =  new JLayeredPane();

        //show building levels
        if(this.map.locationHasBuilding(this.location)) {
            Building build = this.map.getBuildingAtLocation(this.location);
                //pane.add(new JLabel(new ImageIcon(this.buildings[i])),layer);
            pane.add(new JLabel(String.valueOf(build.getLevel())),Integer.valueOf(layer));
            layer += 1;

            if (build.getHasDome()) {
                //pane.add(new JLabel(new ImageIcon(this.buildings[this.buildings.length - 1])),layer);
                pane.add(new JLabel("dome"),Integer.valueOf(layer));
                layer += 1;
            }
        }
        //show worker
        if (this.map.locationHasWorker(this.location)) {
            Worker worker = this.map.getLocationWorker(this.location);
            //pane.add(this.getWorkerIcon(worker),layer);
            pane.add(new JLabel("Worker"),Integer.valueOf(layer));
            this.panel.add(new JLabel("Worker"));
            if (!worker.getActions().isEmpty()) {
                this.panel.addMouseListener(new SelectWorker(this.selectWorker,worker));
            }
        }
        //create option to perform action
        if (selectedWorker != null) {
            List<Action> actions = selectedWorker.getActions();
            for (Action action : actions) {
                if (action.getLocation() == this.location) {
                    this.panel.addMouseListener(new WorkerAction(this.map,this.selectedWorker,action,this));
                    //somehow indicate availabe action
                    this.panel.setBorder(BorderFactory.createLineBorder(Color.green));
                }
            }
        }
        this.panel.add(pane);
    }

    public void refresh() {
        this.panel.removeAll();
        this.setPanel();
        this.panel.repaint();
        this.panel.revalidate();
    }
}