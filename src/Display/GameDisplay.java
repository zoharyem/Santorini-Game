package Display;
import javax.swing.*;
import Map.GameMap;
import Player.Player;
import Player.Worker;
import Actions.Action;

import Actions.ActionFunctionality;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

public class GameDisplay {
    private final JFrame mainWindow = new JFrame("Santorini");
    private JPanel mainPanel;
    private JPanel instructionPanel;
    private JPanel playerPanel;
    private JPanel mapPanel;
    private DisplayMap mapDisplay;
    private PlayerInfo playerDisplay;
    private ArrayList<Player> players;
    private boolean actionSelected = false;
    private Action selectedAction;

    public GameDisplay() {

    }

    public void setPlayerMap(GameMap map, ArrayList<Player> players) {
        this.players = players;
        this.mapDisplay = new DisplayMap(map,players,this);
        this.playerDisplay = new PlayerInfo(players);
    }
    public Action waitForSelection() {
        while(!this.isActionSelected()) {
            System.out.print("");
        }
        this.actionSelected = false;
        return this.selectedAction;
    }
    public void selectAction(Action action) {
        this.selectedAction = action;
        this.actionSelected = true;
    }

    public boolean isActionSelected() {
        return this.actionSelected;
    }



    public void showCreateGame() {

    }

    public void showWinScreen(Player winner) {
        JFrame winScreen = new JFrame("Game Over");
        winScreen.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent){
                System.exit(0);
            }
        });
        JPanel winPanel = new JPanel();
        int index = 1;
        for (Player player : this.players) {
            if (player == winner) {
                break;
            }
            index += 1;
        }
        winPanel.add(new JLabel("Congrats Player " + String.valueOf(index) + "For Your Victory!"));
        winScreen.add(winPanel);
        winScreen.setVisible(true);
    }

    public void showMainScreen() {
        this.setMainScreen();
        this.mainWindow.add(this.mainPanel);
        this.mainWindow.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.mainWindow.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent){
                System.exit(0);
            }
        });
        if (!this.mainWindow.isVisible()) {
            this.mainWindow.setVisible(true);
        }
    }

    private void setMainScreen() {
        this.setInstructionPanel();
        this.mainPanel = this.instructionPanel;
    }

    public void refresh() {
        this.mapDisplay.refresh();
    }

    private int getPlayerTurn() {
        int playerNum = 0;
        for (Player player : this.players) {
            boolean hasAction = !player.getAllWorkerActions().isEmpty();
            if (hasAction) {
                System.out.println(playerNum);
                break;
            } else {
                playerNum += 1;
            }
        }
        System.out.println(playerNum);
        return playerNum;
    }

    private String getActionFuncs() {
        int playerNum = this.getPlayerTurn();
        StringBuilder result = new StringBuilder();
        List<Action> actions = this.players.get(playerNum-2).getAllWorkerActions();
        for (ActionFunctionality func: ActionFunctionality.values()) {
            for(Action action : actions) {
                if (action.getFunctionality()==func) {
                   result.append(func);
                   result.append("/");
                   break;
                }
            }
        }
        return result.toString();
    }

    private void setInstructionPanel() {
        this.instructionPanel = new JPanel();
        this.instructionPanel.add(new JLabel("player: " + String.valueOf(this.getPlayerTurn()) + " "));
    }

    private void refreshPlayerInfo(){
        this.playerDisplay.refresh();
    }
    private void refreshMap() {
        this.mapDisplay.refresh();
    }

    private void refreshInstruction() {
        this.instructionPanel.removeAll();
        this.setInstructionPanel();
        this.instructionPanel.repaint();
        this.instructionPanel.revalidate();
    }

}
