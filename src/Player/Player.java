package Player;

import Actions.Action;
import GodCards.GodCard;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private List<Worker> workers;
    private GodCard godCard;
    private boolean hasMoved;
    private boolean hasBuilt;

    public Player(GodCard godCard) {
        this.godCard = godCard;
        workers = new ArrayList<>();
        hasMoved = false;
        hasBuilt = false;
    }

    public Player() {
        godCard = null;
        workers = new ArrayList<>();
    }

    public void reset() {
        hasMoved = false;
        hasBuilt = false;
    }

    public List<Action> getAllWorkerActions() {
        List<Action> actions = new ArrayList<>();
        for (Worker worker : workers) {
            actions.addAll(worker.getActions());
        }

        return actions;
    }


    public List<Worker> getWorkers() {
        return workers;
    }

    public void addWorker(Worker worker) {
        workers.add(worker);
    }

    public void removeWorker(Worker worker) {
        workers.remove(worker);
    }

    public GodCard getGodCard() {
        return godCard;
    }

    public void setGodCard(GodCard godCard) {
        this.godCard = godCard;
    }

    public boolean hasBuilt() {
        return hasBuilt;
    }

    public void setHasBuilt(boolean hasBuilt) {
        this.hasBuilt = hasBuilt;
    }

    public boolean hasMoved() {
        return hasMoved;
    }

    public void setHasMoved(boolean hasMoved) {
        this.hasMoved = hasMoved;
    }
}
