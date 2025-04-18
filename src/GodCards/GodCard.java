package GodCards;

import Actions.Action;
import Map.GameMap;
import Player.Player;

import java.util.List;

public abstract class GodCard {
    protected String name;
    protected String powerDescription;
    protected Player player;

    public GodCard(String name, String powerDescription, Player player) {
        this.name = name;
        this.powerDescription = powerDescription;
        this.player = player;
    }

    public abstract List<Action> modifyUserActionList(GameMap gameMap, List<Action> actions);

    // Needs to be done right before the Action is executed and variables updated
    public abstract void getChosenAction(Action action);

    public void reset() {}

    public String getName() {
        return name;
    }

    public String getPowerDescription() {
        return powerDescription;
    }
}
