package Actions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ActionList implements Iterable<Action> {
    private ArrayList<Action> actions = new ArrayList<>();

    public ActionList() {

    }

    public ActionList(Action action) {
        add(action);
    }

    public ActionList(ActionList actionList) {
        add(actionList);
    }

    public ActionList(List<Action> actionList) {
        add(actionList);
    }

    public void add(Action action) {
        if (action != null) {
            actions.add(action);
        }
    }

    public void add(ActionList actionList) {
        for (Action action : actionList) {
            add(action);
        }
    }

    public void add(List<Action> actionList) {
        for (Action action : actionList) {
            add(action);
        }
    }

    public boolean remove(Action action) {
        return actions.remove(action);
    }

    public int size() {
        return actions.size();
    }

    public void clear() {
        actions.clear();
    }

    public Action get(int index) {
        return actions.get(index);
    }

    @Override
    public Iterator<Action> iterator() {
        return Collections.unmodifiableList(actions).iterator();
    }
}
