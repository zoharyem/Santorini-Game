package Display;


import Core.GameEngine;
import Map.*;
import Player.*;
import GodCards.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * GameController connects the game logic (Core.GameEngine) with the UI (GameDisplay).
 * It handles interactions between the UI and game state.
 */
public class GameController {
    // Import Core.GameEngine from the root package
    private GameEngine gameEngine;
    private GameDisplay gameDisplay;

    /**
     * Constructor for GameController
     * @param gameEngine The game engine that handles game logic
     */
    public GameController(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        initializeDisplay();
    }

    /**
     * Initialize the game display
     */
    private void initializeDisplay() {
        // Extract players and game map from the game engine
        ArrayList<Player> players = gameEngine.getPlayers();
        GameMap gameMap = gameEngine.getGameMap();

        // Create the game display
        gameDisplay = new GameDisplay(gameMap, players);

        // Set up initial UI state
        gameDisplay.setCurrentPlayer(players.get(0));
    }

    /**
     * Update the display to show the current game state
     */
    public void updateDisplay() {
        gameDisplay.refresh();
    }

    /**
     * Set the current active player in the display
     * @param player The player who is currently active
     */
    public void setCurrentPlayer(Player player) {
        gameDisplay.setCurrentPlayer(player);
    }

    /**
     * Main method to launch the game
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameEngine gameEngine = new GameEngine(5, 5);
            GameController controller = new GameController(gameEngine);

            // Add some test buildings and run a test turn
            gameEngine.test();
            controller.updateDisplay();
        });
    }
}