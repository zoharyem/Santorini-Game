package Display;
import javax.swing.*;
import Map.GameMap;
import Player.Player;
import Player.Worker;
import java.util.ArrayList;

public class GameDisplay {
    private JFrame mainWindow = new JFrame("Santorini");
    private JPanel mainPanel;
    private JPanel instructionPanel;
    private JPanel playerPanel;
    private JPanel mapPanel;
    private DisplayMap mapDisplay;
    private PlayerInfo playerDisplay;
    private GameMap map;
    private ArrayList<Player> players;

    public GameDisplay(GameMap map,ArrayList<Player> players) {
        this.map = map;
        this.players = players;
        this.showCreateGame();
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

    public void refreshAll() {
        this.refreshMap();
        this.refreshInstruction();
        this.refreshPlayerInfo();
    }

    public void refreshPlayerInfo(){
        this.playerDisplay.refresh()
    }
    public void refreshMap() {
        this.mapDisplay.refresh()
    }

    public void refreshInstruction() {
        this.instructionPanel.removeAll();
        this.setInstruction();
        this.instructionPanel.repaint();
        this.instructionPanel.revalidate();
    }

}
