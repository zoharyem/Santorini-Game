package Display;
import javax.swing.*;
import Map.GameMap;
import Player.Player;
import java.util.ArrayList;

public class GameDisplay {
    private JFrame mainWindow = new JFrame("Santorini");
    private JPanel mainPanel;
    private GameMap map;
    private ArrayList<Player> players;

    public GameDisplay(GameMap map,ArrayList<Player> players) {
        this.map = map;
        this.players = players;
    }

    public void showCreateGame() {

    }

    public void showWinScreen(Player) {

    }

    public void showMainScreen() {

    }

    private void setMainScreen() {
        this.mainPanel = new JPanel();
    }

    public void refresh() {

    }
}
