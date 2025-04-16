package Display;
import javax.swing.*;

public class SelectWorker implements MouseListener {
    private final Worker worker;
    private final GameDisplay disp;
    public SelectWorker(Worker worker,GameDisplay disp) {
        this.worker = worker;
        this.disp = disp;
    }
    public void mouseClicked(MouseEvent e){
        //when mouse click perform action
        this.disp.refreshMap(this.worker);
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