package Display;
import javax.swing.*;
import Player.Player;
import java.util.ArrayList;

public class PlayerInfo implements DisplayElement{
    private final ArrayList<Player> players;
    private final JPanel panel;
    public PlayerInfo(ArrayList<Player> players) {
        this.panel = new JPanel(new GridLayout(this.players.length,1))
        this.players = players;
    }
    public JPanel getPanel() {
        return this.panel
    }
    private void setPanel() {

    }
    private JPanel getPlayerPanel(Player player) {
        JPanel playerPanel = new JPanel(new GridLayout(3,1));

    }
    public void refresh() {
        this.panel.removeAll();
        this.setPanel();
        this.panel.repaint();
        this.panel.revalidate();
    }
}