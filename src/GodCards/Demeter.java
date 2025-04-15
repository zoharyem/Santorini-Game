package GodCards;

import Actions.Action;
import Actions.ActionList;
import Map.Location;

import java.util.List;

public class Demeter extends GodCard{
    private Location originalBuildLocation;

    public Demeter(String name, String powerDescription) {
        super("Demeter", "Your Worker may build one additional time, but not on the same space");
    }

    @Override
    public List<Action> modifyUserActionList(List<Action> actions) {
        return actions;
    }

    @Override
    public void reset() {
        originalBuildLocation = null;
    }
}
