package GodCards;

import Actions.Action;

import java.util.List;

public interface AffectsEnemyTurn {
    List<Action> modifyEnemyActionList(List<Action> enemyActionList);
}
