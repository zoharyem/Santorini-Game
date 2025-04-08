package Player;

import Actions.ActionList;

public class Worker {
    private ActionList actions;

    public Worker() {
        actions = new ActionList();
    }

    public ActionList getActions() {
        return actions;
    }
}
