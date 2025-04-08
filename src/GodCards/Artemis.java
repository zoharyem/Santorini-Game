package GodCards;

import Actions.ActionList;

public class Artemis extends GodCard {
    public Artemis(String name, String powerDescription) {
        super("Artemis", "Your Worker may move one additional time, but not back to its initial space");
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
