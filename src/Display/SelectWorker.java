package Display;
import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import Player.Worker;

public class SelectWorker implements MouseListener {
    private final Worker worker;
    private final DisplayMap map;
    public SelectWorker(DisplayMap map) {
        this.map = map;
        this.worker = null;
    }

    public SelectWorker(SelectWorker other, Worker worker) {
        this.worker = worker;
        this.map = other.getMap();
    }

    public DisplayMap getMap() {
        return map;
    }

    public void mouseClicked(MouseEvent e){
        //when mouse click perform action
        System.out.println("hello");
        this.map.selectWorker(this.worker);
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