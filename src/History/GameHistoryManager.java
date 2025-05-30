package History;

import Map.GameMap;
import java.util.Stack;

/**
 * A class that tracks the history of the game by saving game states in order to enable "undo" functionality
 */
public class GameHistoryManager {

    protected Stack<GameMap> gameHistory;

    /**
     * The GameHistoryManager contractor.
     */
    public GameHistoryManager() {
        gameHistory = new Stack<>();
    }

    /**
     * A function used to save the game in its current state and store it for later use.
     * @param gameMap a gameMap
     */
    public void saveGameState(GameMap gameMap) {
        gameHistory.push(copyGameMap(gameMap));
        System.out.println("State saved");
    }

    /**
     * A function used to replicate an {@link GameMap} object.
     * @param gameMap the {@link GameMap being copied}.
     * @return the copy of the {@link GameMap} object.
     */
    private GameMap copyGameMap(GameMap gameMap) {
        return gameMap.copyGameMap();
    }

    /**
     * A helper function that checks that there is enough game history to make an "undo"
     * @return a boolean, true if there have been two or more moves saved, false otherwise.
     */
    public boolean canUndo() {
        return gameHistory.size() > 2;
    }

    /**
     * A function used to get the last game state.
     * this is the state of the game before the last two turns, used to "undo" those turns.
     * @return and {@link GameMap} object.
     */
    public GameMap getLastGameState() {
        gameHistory.pop();
        gameHistory.pop();
        return gameHistory.pop();
    }

    /**
     * A getter for this game's history.
     * @return a stack containing previously saved game states.
     */
    public Stack<GameMap> getGameHistory() {
        return gameHistory;
    }
}
