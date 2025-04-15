package Display;
import javax.swing.*;
import Map.GameMap;
import Actions.Action;
import Player.Worker;

public class LocationMoveBuild implements MouseListener {
    private final Action action;
    private final Worker worker;
    private final GameMap map;
    public LocationMoveBuild(Action action, Worker worker, GameMap map) {
        this.action = action;
        this.worker = worker;
        this.map = map;
    }
    public void mouseClicked(MouseEvent e){
        //when mouse click perform action
        this.action.execute(worker,map);
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}