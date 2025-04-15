package Player;

import GodCards.GodCard;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private List<Worker> workers;
    private GodCard godCard;

    public Player(GodCard godCard) {
        this.godCard = godCard;
        workers = new ArrayList<>();
    }

    public Player() {
        godCard = null;
        workers = new ArrayList<>();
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
}
