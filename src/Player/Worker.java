package Player;

import Actions.Action;

import java.util.ArrayList;
import java.util.List;

public class Worker {
    private List<Action> actions;

    public Worker() {
        actions = new ArrayList<>();
    }

    public List<Action> getActions() {
        return actions;
    }

    public void setActions(List<Action> actions) {
        this.actions = actions;
    }

    public void addActions(List<Action> actions) {
        this.actions.addAll(actions);
    }

    public void addAction(Action action) {
        actions.add(action);
    }

    public void clearActions() {
        actions.clear();
    }
}
