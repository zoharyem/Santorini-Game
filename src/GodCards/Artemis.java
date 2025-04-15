package GodCards;

import Actions.Action;
import Actions.ActionList;
import Map.Location;

import java.util.List;

public class Artemis extends GodCard {
    private Location originalMoveLocation;
    public Artemis(String name, String powerDescription) {
        super("Artemis", "Your Worker may move one additional time, but not back to its initial space");
    }

    @Override
    public List<Action> modifyUserActionList(List<Action> actions) {
        return actions;
    }

    @Override
    public void reset() {
        originalMoveLocation = null;
    }
}
