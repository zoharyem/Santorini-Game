package GodCards;

import Actions.ActionList;

public abstract class GodCard {
    protected String name;
    protected String powerDescription;

    public GodCard(String name, String powerDescription) {
        this.name = name;
        this.powerDescription = powerDescription;
    }

    public abstract ActionList modifyUserActionList();

    public abstract ActionList modifyEnemyActionList();

    public void reset() {
    }

    public String getName() {
        return name;
    }

    public String getPowerDescription() {
        return powerDescription;
    }
}
