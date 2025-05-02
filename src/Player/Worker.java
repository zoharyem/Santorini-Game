package Player;

import Actions.Action;
import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a Worker and its information,
 * mainly the {@link Action Actions} it can currently take
 */
public class Worker {
    private List<Action> actions;

    /**
     * Constructor for a Worker
     */
    public Worker() {
        actions = new ArrayList<>();
    }

    /**
     * Function to get all {@link Action Actions} this Worker
     * can currently take
     *
     * @return list of all {@link Action Actions} this Worker can currently take
     */
    public List<Action> getActions() {
        return actions;
    }

    /**
     * Function to set all {@link Action Actions} this Worker
     * can currently take
     *
     * @param actions list of all {@link Action Actions} to be set
     */
    public void setActions(List<Action> actions) {
        this.actions = actions;
    }

    /**
     * Function to add a list of {@link Action Actions} to
     * the existing list this Worker can take
     *
     * @param actions list of all {@link Action Actions} to be added
     */
    public void addActions(List<Action> actions) {
        this.actions.addAll(actions);
    }

    /**
     * Function to add an {@link Action} to
     * the existing list this Worker can take
     *
     * @param action {@link Action} to be added
     */
    public void addAction(Action action) {
        actions.add(action);
    }

    /**
     * Function to clear all {@link Action Actions}
     * this Worker can currently take
     */
    public void clearActions() {
        actions.clear();
    }
}
