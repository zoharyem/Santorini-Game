package Display;
import javax.swing.*;
import Map.GameMap;
import Player.Worker;

public class DisplayLocation {
    private final GameMap map;
    private final JPanel panel;
    private final int x;
    private final int y;
    private Worker selectedWorker;
    private final SelectWorker selectWorker;

    public DisplayLocation(GameMap map, int x, int y, SelectWorker selectWorker) {
        this.map = map;
        this.x = x;
        this.y = y;
        this.selectWorker = selectWorker;
    }
    public DisplayLocation(GameMap map, int x, int y, Worker selectedWorker) {
        this.map = map;
        this.x = x;
        this.y = y;
        this.selectedWorker = selectedWorker;
    }

    public void setWorker(Worker worker) {
        this.selectedWorker = worker;
    }

    public JPanel getPanel() {
        return this.panel;
    }

    public void refresh() {

    }
}