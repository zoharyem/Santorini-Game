package History;

import Core.GameEngine;
import Map.GameMap;

import java.util.Stack;

/**
 * A class that tracks the history of the game by saving game states in order to enable "undo" functionality
 */
public class GameHistoryManager {
    private Stack<GameMap> gameHistory;

    /**
     * The GameHistoryManager contractor.
     */
    public GameHistoryManager(GameMap gameMap) {
        gameHistory = new Stack<>();
        gameHistory.push(gameMap); // saving the initial state of the board.
    }

    /**
     * A function used to save the game in its current state and store it for later use.
     * @param gameMap a gameMap
     */
    public void saveGameState(GameMap gameMap) {
        gameHistory.push(gameMap);
    }

    /**
     * A helper function that checks that there is enough game history to make an "undo"
     * @return a boolean, true if there have been two or more moves saved, false otherwise.
     */
    public boolean canUndo() {
        return gameHistory.size() >= 2;
    }

    public GameMap getLastGameState() {
        gameHistory.pop();
        return gameHistory.pop();
    }
}
