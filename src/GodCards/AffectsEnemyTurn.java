package GodCards;

import Actions.ActionList;

public interface AffectsEnemyTurn {
    ActionList modifyEnemyActionList(ActionList enemyActionList);
}
