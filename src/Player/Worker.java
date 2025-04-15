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
}
