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

    public GameDisplay() {
        this.showCreateGame();
    }

    public setPlayerMap(GameMap map, ArrayList<Player> players) {
        this.map = map;
        this.players = players;
        this.mapDisplay = new DisplayMap(map,players);
        this.playerDisplay = new PlayerInfo(players);
    }

    public void showCreateGame() {

    }

    public void showWinScreen(Player winner) {
        JFrame winScreen = new JFrame("Game Over");
        winScreen.addWindowListerner(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent){
                System.exit(0);
            }
        })
        JPanel winPanel = new JPanel();
        int index = 1;
        for (Player player : this.players) {
            if (player == winner) {
                break
            }
            index += 1
        }
        winPanel.add(new JLabel("Congrats Player " + String.valueOf(index) + "For Your Victory!"));
        winScreen.add(winPanel);
        winScreen.setVisible(true);
    }

    public void showMainScreen() {
        this mainPanel = new JPanel();

    }

    private void setMainScreen() {
        this.mainPanel = new JPanel();
    }

    public void refresh() {
        this.refreshMap();
        this.refreshInstruction();
        this.refreshPlayerInfo();
    }

    private void refreshPlayerInfo(){
        this.playerDisplay.refresh();
    }
    private void refreshMap() {
        this.mapDisplay.refresh();
    }

    private void refreshInstruction() {
        this.instructionPanel.removeAll();
        this.setInstruction();
        this.instructionPanel.repaint();
        this.instructionPanel.revalidate();
    }

}
