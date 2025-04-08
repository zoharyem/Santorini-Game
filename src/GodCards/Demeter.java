package GodCards;

import Actions.ActionList;

public class Demeter extends GodCard{
    public Demeter(String name, String powerDescription) {
        super("Demeter", "Your Worker may build one additional time, but not on the same space");
    }

    @Override
    public ActionList modifyUserActionList() {
        return null;
    }

    @Override
    public ActionList modifyEnemyActionList() {
        return null;
    }
}
