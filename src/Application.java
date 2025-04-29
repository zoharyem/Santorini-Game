/**
 * Class used to represent the Application
 * for the game of Santorini, basically
 * the entry point for starting the game
 */
public class Application {
    /**
     * main function that is the entry point
     * for starting the game
     * @param args array of Strings representing the command line arguments
     */
    public static void main(String[] args) {
        GameEngine gameEngine = new GameEngine(5, 5);
        gameEngine.run();
    }
}
