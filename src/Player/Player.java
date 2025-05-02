package Player;

import Actions.Action;
import GodCards.GodCard;
import java.util.ArrayList;
import java.util.List;

/**
 * Class used to represent a Player
 * and its information
 */
public class Player {
    private List<Worker> workers;
    private GodCard godCard;
    private boolean hasMoved;
    private boolean hasBuilt;
    private int playerNumber;

    /**
     * Constructor for a Player with a {@link GodCard}
     *
     * @param godCard      The {@link GodCard} this Player will have
     * @param playerNumber The player's number
     */
    public Player(GodCard godCard, int playerNumber) {
        this.godCard = godCard;
        workers = new ArrayList<>();
        hasMoved = false;
        hasBuilt = false;
        this.playerNumber = playerNumber;
    }

    /**
     * Constructor for a Player with no {@link GodCard},
     * its {@link GodCard} will be null
     *
     * @param playerNumber The player's number
     */
    public Player(int playerNumber) {
        godCard = null;
        workers = new ArrayList<>();
        hasMoved = false;
        hasBuilt = false;
        this.playerNumber = playerNumber;

    }

    /**
     * Function to get the Player number
     *
     * @return the player's number
     */
    public int getPlayerNumber() {
        return this.playerNumber;
    }

    /**
     * Function to reset the Player
     * at the beginning of their turn
     */
    public void reset() {
        hasMoved = false;
        hasBuilt = false;
    }

    /**
     * Function to get all the {@link Action Actions}
     * that this Player's {@link Worker Workers'} can currently take
     *
     * @return a list of all Actions the Workers' can currently take
     */
    public List<Action> getAllWorkerActions() {
        List<Action> actions = new ArrayList<>();
        for (Worker worker : workers) {
            actions.addAll(worker.getActions());
        }

        return actions;
    }


    /**
     * Function to return all {@link Worker Workers} that this Player controls
     *
     * @return list of all {@link Worker Workers}
     */
    public List<Worker> getWorkers() {
        return workers;
    }

    /**
     * Function to add a {@link Worker} to be controlled by this Player
     *
     * @param worker {@link Worker} to be added
     */
    public void addWorker(Worker worker) {
        workers.add(worker);
    }

    /**
     * Function to remove a {@link Worker} from this Player
     *
     * @param worker {@link Worker} to be removed
     */
    public void removeWorker(Worker worker) {
        workers.remove(worker);
    }

    /**
     * Function to get the {@link GodCard} of this Player
     *
     * @return the {@link GodCard}
     */
    public GodCard getGodCard() {
        return godCard;
    }

    /**
     * Function to set the {@link GodCard} of this Player
     *
     * @param godCard {@link GodCard} to be set
     */
    public void setGodCard(GodCard godCard) {
        this.godCard = godCard;
    }

    /**
     * Function to check whether this Player has built this turn
     *
     * @return boolean representing whether the Player has built this turn
     */
    public boolean hasBuilt() {
        return hasBuilt;
    }

    /**
     * Function to set whether this Player has built this turn
     *
     * @param hasBuilt boolean representing whether the Player has built this turn
     */
    public void setHasBuilt(boolean hasBuilt) {
        this.hasBuilt = hasBuilt;
    }

    /**
     * Function to check whether this Player has moved this turn
     *
     * @return boolean representing whether the Player has moved this turn
     */
    public boolean hasMoved() {
        return hasMoved;
    }

    /**
     * Function to set whether this Player has moved this turn
     *
     * @param hasMoved boolean representing whether the Player has moved this turn
     */
    public void setHasMoved(boolean hasMoved) {
        this.hasMoved = hasMoved;
    }
}
