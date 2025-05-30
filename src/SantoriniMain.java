import Core.GameEngine;
import Display.GameTurn;
import Display.InteractiveGameController;
import Display.TitlePage;
import javax.swing.*;

/**
 * Main class that launches the Santorini game
 */
public class SantoriniMain {
    /**
     * Main method to start the game
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        TitlePage titlePage = new TitlePage();
        titlePage.waitToPlay();

        //Todo add option for mode before game.
        boolean constrainedResourceMode = true;

        // Use the Event Dispatch Thread for all Swing operations
        SwingUtilities.invokeLater(() -> {

            // Create the game engine with a 5x5 board
            GameEngine gameEngine = new GameEngine(5, 5, constrainedResourceMode);
            int workersPerPlayer = 2;

            // Create the interactive controller that connects game logic with UI
            InteractiveGameController gameController =
                    new InteractiveGameController(gameEngine, workersPerPlayer);

            // Create the game turn manager
            GameTurn gameTurn = new GameTurn(gameEngine, gameController, workersPerPlayer);

            // Start the game (will begin with worker placement phase)
            gameTurn.startGame();
        });
    }
}