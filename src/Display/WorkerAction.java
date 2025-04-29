package Display;
import javax.swing.*;
import Actions.Action;
import Map.GameMap;
import Player.Worker;

import java.awt.event.MouseEvent;

import java.awt.event.MouseListener;

public class WorkerAction implements MouseListener {
    private final Action action;
    private final Worker worker;
    private final GameMap map;
    public WorkerAction(GameMap map, Worker worker, Action action) {
        this.map = map;
        this.worker = worker;
        this.action = action;
    }

    public void mouseClicked(MouseEvent e){
        //when mouse click perform action
        this.action.execute(this.map);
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