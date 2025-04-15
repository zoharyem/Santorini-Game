package GodCards;

import Actions.Action;

import java.util.List;

public abstract class GodCard {
    protected String name;
    protected String powerDescription;

    public GodCard(String name, String powerDescription) {
        this.name = name;
        this.powerDescription = powerDescription;
    }

    public abstract List<Action> modifyUserActionList(List<Action> actions);

    public void reset() {
    }

    public String getName() {
        return name;
    }

    public String getPowerDescription() {
        return powerDescription;
    }
}
