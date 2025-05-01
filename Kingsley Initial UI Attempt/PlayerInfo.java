package Display;
import javax.imageio.ImageIO;
import javax.swing.*;
import Player.Player;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class PlayerInfo implements DisplayElement{
    private final ArrayList<Player> players;
    private final JPanel panel;
    private String[] playerRefs = {};
    private ArrayList<BufferedImage> playerIcons;
    public PlayerInfo(ArrayList<Player> players) {
        this.panel = new JPanel(new GridLayout(players.size(),1));
        this.players = players;
        this.setPanel();
    }
    private void loadImages() {
        for (String ref : this.playerRefs) {
            //this.playerIcons.add(ImageIO.read(this.getClass().getResourceAsStream(ref)));
        }
    }
    public JPanel getPanel() {
        return this.panel;
    }
    public void setPanel() {
        int i = 1;
        for (Player player : this.players) {
            this.panel.add(this.getPlayerPanel(player,i));
            i += 1;
        }
    }
    private JPanel getPlayerPanel(Player player,int num) {
        JPanel playerPanel = new JPanel(new GridLayout(3,1));
        playerPanel.add(new JLabel("Player: " + String.valueOf(num)));
        playerPanel.add(new JLabel("God: " + player.getGodCard().getName()));
        //playerPanel.add(new JLabel(new ImageIcon(this.playerIcons[num-1])));
        return playerPanel;
    }
    public void refresh() {
        this.panel.removeAll();
        this.setPanel();
        this.panel.repaint();
        this.panel.revalidate();
    }
}