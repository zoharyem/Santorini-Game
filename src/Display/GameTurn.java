package Display;

import Core.GameEngine;
import javax.swing.*;
import java.util.ArrayList;
import Player.Player;
import Player.Worker;

/**
 * GameTurn manages the sequence of turns between players, including the initial worker placement
 * phase.
 */
public class GameTurn implements InteractiveGameController.TurnEndListener {
    private GameEngine gameEngine;
    private InteractiveGameController gameController;
    private ArrayList<Player> players;
    private int currentPlayerIndex = 0;
    private boolean gameRunning = false;

    // Worker placement phase tracking
    private boolean setupPhase = true;
    private int workerPlacementCount = 0;
    private final int WORKERS_PER_PLAYER;

    /**
     * Constructor for GameTurn
     *
     * @param gameEngine     The game engine
     * @param gameController The interactive game controller
     */
    public GameTurn(GameEngine gameEngine, InteractiveGameController gameController,
                    int workersPerPlayer) {
        this.gameEngine = gameEngine;
        this.gameController = gameController;
        this.players = gameEngine.getPlayers();
        this.WORKERS_PER_PLAYER = workersPerPlayer;

        // Register as listener for turn end events
        gameController.setTurnEndListener(this);
    }

    /**
     * Start the game with worker placement phase
     */
    public void startGame() {
        if (players.isEmpty()) {
            System.out.println("Cannot start game: no players");
            return;
        }

        gameRunning = true;
        setupPhase = true;
        workerPlacementCount = 0;
        currentPlayerIndex = 0;

        // Clear any pre-placed workers for a fresh start
        clearAllWorkersFromMap();

        // Start the worker placement phase
        startWorkerPlacementPhase();

    }

    /**
     * Clear all workers from the map for a fresh start
     */
    private void clearAllWorkersFromMap() {
        for (Player player : players) {
            for (Worker worker : player.getWorkers()) {
                if (gameEngine.getGameMap().getWorkerLocation(worker) != null) {
                    gameEngine.getGameMap().removeWorker(worker);
                }
            }
        }
    }

    /**
     * Start the worker placement phase for the current player
     */
    private void startWorkerPlacementPhase() {
        Player currentPlayer = players.get(currentPlayerIndex);
        int workerIndex = workerPlacementCount % WORKERS_PER_PLAYER;

        // Tell the controller we're in placement phase
        gameController.startWorkerPlacementPhase(currentPlayer);
    }

    /**
     * Stop the game
     */
    public void stopGame() {
        gameRunning = false;
    }

    /**
     * Listener method called when a player's turn ends or a worker is placed
     */
    @Override
    public void onTurnEnd() {
        if (!gameRunning) return;

        if (setupPhase) {
            // Increment worker placement counter
            workerPlacementCount += WORKERS_PER_PLAYER;
            // Check if we've placed all workers
            if (workerPlacementCount >= players.size() * WORKERS_PER_PLAYER) {
                // All workers placed, start the regular game
                setupPhase = false;
                currentPlayerIndex = 0;
                startRegularGamePhase();
                return;
            }

            // Move to next player for worker placement
            currentPlayerIndex = (workerPlacementCount / WORKERS_PER_PLAYER) % players.size();
            startWorkerPlacementPhase();
        } else {
            // Regular game turn ended

            // Check win conditions
            if (players.size() == 1) {
                JOptionPane.showMessageDialog(this.gameController.getDisplay(),
                        "Player " + (players.get(0).getPlayerNumber()) + " wins !",
                        "Game Over", JOptionPane.INFORMATION_MESSAGE);
                //end program if won
                System.exit(0);
            }

            // Move to next player
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            startNextPlayerTurn();
        }
    }

    /**
     * Start the regular game phase after worker placement is complete
     */
    private void startRegularGamePhase() {
        System.out.println("Worker placement complete. Starting regular game.");
        startNextPlayerTurn();
    }

    /**
     * Start the next player's regular turn
     */
    private void startNextPlayerTurn() {
        Player nextPlayer = players.get(currentPlayerIndex);
        gameController.startPlayerTurn(nextPlayer);

    }

    /**
     * Handle game end logic
     */
    private void handleGameEnd() {
        gameRunning = false;

        if (players.isEmpty()) {
            System.out.println("Game over: No players remaining (tie)");
        } else {
            Player winner = players.get(0);
            System.out.println("Game over: Player " + (players.indexOf(winner) + 1) + " wins!");
        }
    }
}