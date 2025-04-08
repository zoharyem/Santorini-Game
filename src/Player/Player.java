package Player;

import java.util.ArrayList;

public class Player {
    private ArrayList<Worker> workers;
    private GodCard godCard;

    public Player(GodCard godCard) {
        this.godCard = godCard;
        workers = new ArrayList<>();
    }

    public void addWorker(Worker worker) {
        workers.add(worker);
    }

    public void removeWorker(Worker worker) {
        workers.remove(worker);
    }

    public ArrayList<Worker> getWorkers() {
        return workers;
    }

    public void setGodCard(GodCard godCard) {
        this.godCard = godCard;
    }

    public GodCard getGodCard() {
        return godCard;
    }
}
