package GodCards;

import Actions.Action;
import java.util.*;
import Map.GameMap;
import Player.Player;
import Player.Worker;

/**
 * Singleton manager class used to manage each {@link GodCard} currently in play
 * and applying their powers as necessary
 * Uses the modular GodCard interfaces to apply functionality correctly
 */
public class GodCardManager {
    private Map<Player, AffectsEnemyTurn> godCardsAffectEnemyTurn;
    private Map<Player, AffectsUserTurn> godCardsAffectsUserTurn;
    private Map<Player, UpdateEnemyActionHistory> godCardsUpdateEnemyActionHistory;
    private Map<Player, UpdateUserActionHistory> godCardsUpdateUserActionHistory;
    private Map<Player, Reset> godCardsReset;
    private Map<Player, AllowsAdditionalMove> godCardsAllowsAdditionalMove;
    private List<Map<Player, ?>> mapList;
    private static GodCardManager instance;
    private final Random rand = new Random();

    /**
     * Constructor for the GodCardManager,
     * notable private as this will be a singleton
     */
    private GodCardManager() {
        godCardsAffectEnemyTurn = new HashMap<>();
        godCardsAffectsUserTurn = new HashMap<>();
        godCardsUpdateEnemyActionHistory = new HashMap<>();
        godCardsUpdateUserActionHistory = new HashMap<>();
        godCardsReset = new HashMap<>();
        godCardsAllowsAdditionalMove = new HashMap<>();

        mapList = new ArrayList<>();
        mapList.add(godCardsAffectEnemyTurn);
        mapList.add(godCardsAffectsUserTurn);
        mapList.add(godCardsUpdateEnemyActionHistory);
        mapList.add(godCardsUpdateUserActionHistory);
        mapList.add(godCardsReset);
        mapList.add(godCardsAllowsAdditionalMove);
    }

    /**
     * A function that randomly assigns each {@link Player}'s {@link GodCard}s.
     */
    public void assignGodCards(ArrayList<Player> players) {
        List<GodCard> godCards = new ArrayList<>();
        godCards.add(new Artemis());
        godCards.add(new Demeter());

        int randomNum;
        for (Player player : players) {
            randomNum = rand.nextInt((godCards.size()));
            player.setGodCard(godCards.get(randomNum));
            godCards.get(randomNum).setPlayer(player);
            godCards.remove(randomNum);
        }
    }

    /**
     * Function to get the only existing instance of a GodCardManager
     *
     * @return only GodCardManager instance
     */
    public static GodCardManager getInstance() {
        if (instance == null) {
            instance = new GodCardManager();
        }

        return instance;
    }

    // AffectsEnemyTurn

    /**
     * Function to add an {@link AffectsEnemyTurn} {@link GodCard}
     *
     * @param player  {@link Player} who has this {@link GodCard}
     * @param godCard a {@link GodCard} that implements {@link AffectsEnemyTurn}
     */
    public void addAffectsEnemyTurnGodCard(Player player, AffectsEnemyTurn godCard) {
        godCardsAffectEnemyTurn.put(player, godCard);
    }

    /**
     * Function to apply the power of all enemy {@link GodCard GodCards} that
     * implement {@link AffectsEnemyTurn}
     * If the current {@link Player} owns one of these,
     * it does not apply to their turn
     *
     * @param player  {@link Player} currently having their turn
     * @param worker  {@link Worker} being selected
     * @param actions list of {@link Action Actions} to apply function to
     * @param gameMap the {@link GameMap} being played on
     */
    public void modifyEnemyActionList(Player player, Worker worker, List<Action> actions,
                                      GameMap gameMap) {
        for (Map.Entry<Player, AffectsEnemyTurn> affectsEnemyTurnEntry :
                godCardsAffectEnemyTurn.entrySet()) {
            if (affectsEnemyTurnEntry.getKey() != player) {
                affectsEnemyTurnEntry.getValue()
                        .modifyEnemyActionList(player, worker, actions, gameMap);
            }
        }
    }

    // AffectsUserTurn

    /**
     * Function to add an {@link AffectsUserTurn} {@link GodCard}
     *
     * @param player  {@link Player} who has this {@link GodCard}
     * @param godCard a {@link GodCard} that implements {@link AffectsUserTurn}
     */
    public void addAffectsUserTurnGodCard(Player player, AffectsUserTurn godCard) {
        godCardsAffectsUserTurn.put(player, godCard);
    }

    // AllowsAdditionalMove

    /**
     * Function to add an {@link AllowsAdditionalMove} {@link GodCard}
     *
     * @param player  {@link Player} who has this {@link GodCard}
     * @param godCard a {@link GodCard} that implements {@link AffectsUserTurn}
     */
    public void addAllowsAdditionalMoveGodCard(Player player, AllowsAdditionalMove godCard) {
        godCardsAllowsAdditionalMove.put(player, godCard);
    }

    /**
     * Function to update the {@link Action} history of a
     * {@link Player Player's} {@link GodCard GodCards} that
     * implements {@link UpdateUserActionHistory}
     * Will not update enemy {@link Player Player's} {@link GodCard GodCards}
     *
     * @param player  {@link Player} currently having their turn
     * @param gameMap the {@link GameMap} being played on
     */
    public boolean AllowsAdditionalMoveGodCard(Player player, Worker worker, GameMap gameMap) {
        if (godCardsAllowsAdditionalMove.containsKey(player)) {
            return godCardsAllowsAdditionalMove.get(player).AllowsAdditionalMove(worker, gameMap);
        }
        return false;
    }

    //todo
    /**
     * Function to apply the power of a {@link Player Player's} {@link GodCard GodCard}
     * if it implements {@link AffectsUserTurn}
     * Will not apply the power of other {@link Player Player's} {@link GodCard GodCards}
     *
     * @param player  {@link Player} currently having their turn
     * @param worker  {@link Worker} being selected
     * @param actions list of {@link Action Actions} to apply function to
     * @param gameMap the {@link GameMap} being played on
     */
    public void modifyUserActionList(Player player, Worker worker, List<Action> actions,
                                     GameMap gameMap) {
        if (godCardsAffectsUserTurn.containsKey(player)) {
            godCardsAffectsUserTurn.get(player).modifyUserActionList(worker, actions, gameMap);
        }
    }

    // UpdateEnemyActionHistory

    /**
     * Function to add an {@link UpdateEnemyActionHistory} {@link GodCard}
     *
     * @param player  {@link Player} who has this {@link GodCard}
     * @param godCard a {@link GodCard} that implements {@link UpdateEnemyActionHistory}
     */
    public void addUpdateEnemyActionHistory(Player player, UpdateEnemyActionHistory godCard) {
        godCardsUpdateEnemyActionHistory.put(player, godCard);
    }

    /**
     * Function to update the {@link Action} history of all enemy {@link GodCard GodCards} that
     * implement {@link UpdateEnemyActionHistory}
     * If the current {@link Player} owns one of these,
     * it does not update theirs
     *
     * @param player  {@link Player} currently having their turn
     * @param action  {@link Action Actions} that was chosen to be executed
     * @param gameMap the {@link GameMap} being played on
     */
    public void updateEnemyActionHistory(Player player, Action action, GameMap gameMap) {
        for (Map.Entry<Player, UpdateEnemyActionHistory> updateEnemyActionHistoryEntry :
                godCardsUpdateEnemyActionHistory.entrySet()) {
            if (updateEnemyActionHistoryEntry.getKey() != player) {
                updateEnemyActionHistoryEntry.getValue()
                        .updateActionHistoryFromEnemy(player, action, gameMap);
            }
        }
    }

    // UpdateUserActionHistory

    /**
     * Function to add an {@link UpdateUserActionHistory} {@link GodCard}
     *
     * @param player  {@link Player} who has this {@link GodCard}
     * @param godCard a {@link GodCard} that implements {@link UpdateUserActionHistory}
     */
    public void addUpdateUserActionHistory(Player player, UpdateUserActionHistory godCard) {
        godCardsUpdateUserActionHistory.put(player, godCard);
    }

    /**
     * Function to update the {@link Action} history of a
     * {@link Player Player's} {@link GodCard GodCards} that
     * implements {@link UpdateUserActionHistory}
     * Will not update enemy {@link Player Player's} {@link GodCard GodCards}
     *
     * @param player  {@link Player} currently having their turn
     * @param action  {@link Action Actions} that was chosen to be executed
     * @param gameMap the {@link GameMap} being played on
     */
    public void updateUserActionHistory(Player player, Action action, GameMap gameMap) {
        if (godCardsUpdateUserActionHistory.containsKey(player)) {
            godCardsUpdateUserActionHistory.get(player).updateActionHistory(action, gameMap);
        }
    }

    // Reset

    /**
     * Function to add an {@link Reset} {@link GodCard}
     *
     * @param player  {@link Player} who has this {@link GodCard}
     * @param godCard a {@link GodCard} that implements {@link Reset}
     */
    public void addReset(Player player, Reset godCard) {
        godCardsReset.put(player, godCard);
    }

    /**
     * Function to reset a {@link Player Player's} {@link GodCard GodCards} that
     * implements {@link Reset}, should be called at the very start of a turn
     * Will not reset enemy {@link Player Player's} {@link GodCard GodCards}
     *
     * @param player {@link Player} currently having their turn
     */
    public void resetGodCard(Player player) {
        if (godCardsReset.containsKey(player)) {
            godCardsReset.get(player).reset();
        }
    }

    /**
     * Function to remove a {@link Player} from the manager,
     * means removing all entries that have this {@link Player} as a key
     *
     * @param player {@link Player} to be removed from the game
     */
    public void removePlayer(Player player) {
        for (Map<Player, ?> godCardMap : mapList) {
            godCardMap.remove(player);
        }
    }

    /**
     * Function to remove all entries from this manager
     */
    public void clear() {
        for (Map<Player, ?> godCardMap : mapList) {
            godCardMap.clear();
        }
    }
}
