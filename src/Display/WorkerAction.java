package Display;
import Actions.Action;
import Actions.ActionFunctionality;

import java.awt.event.MouseEvent;

import java.awt.event.MouseListener;

public class WorkerAction implements MouseListener {
    private final Action action;
    private final DisplayLocation locationDisplay;
    public WorkerAction(Action action,DisplayLocation locationDisplay) {
        this.action = action;
        this.locationDisplay = locationDisplay;
    }

    public void mouseClicked(MouseEvent e){
        //pass action to game display
        if (e.getButton() == MouseEvent.BUTTON1 && action.getFunctionality() == ActionFunctionality.MOVE) {
            this.locationDisplay.selectAction((this.action));
        } else if (e.getButton() == MouseEvent.BUTTON2 && action.getFunctionality() == ActionFunctionality.BUILD) {
            this.locationDisplay.selectAction((this.action));
        }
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