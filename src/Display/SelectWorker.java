package Display;
import javax.swing.*;

public class SelectWorker implements MouseListener {
    private final Worker worker;
    private final DisplayMap map;
    public SelectWorker(DisplayMap map) {
        this.map = map;
    }

    public SelectWorker(SelectWorker other, worker) {
        this.worker = worker;
        this.map = other.getMap();
    }

    public DisplayMap getMap() {
        return map;
    }

    public void mouseClicked(MouseEvent e){
        //when mouse click perform action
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