import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MoveAction implements MouseListener {
    mySquare square;
    public MoveAction(mySquare square) {
        this.square = square;
    }
    @Override
    public void mouseClicked(MouseEvent e){
        //when mouse click move the player and refresh gui
        this.square.getMap().getPlayer().move(this.square);
        this.square.getMap().refresh();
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
