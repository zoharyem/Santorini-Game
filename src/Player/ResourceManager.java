package Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


/**
 * A class created to implement the resource constraint extension.
 */
public class ResourceManager {
    private int domeCost;
    private int levelCost;
    private int resourceAllocation;
    private Map<Player, ResourceAllocation> resourceMap;

    /**
     * The ResourceManager constructor.
     * @param levelCost the cost of building a level.
     * @param domeCost the cost of building a dome.
     * @param players a list of players.
     */
    public ResourceManager(int levelCost, int domeCost, int resourceAllocation, ArrayList<Player> players) {
        this.levelCost = levelCost;
        this.domeCost = domeCost;
        this.resourceAllocation = resourceAllocation;
        resourceMap = new HashMap<Player, ResourceAllocation>();
        for (Player player: players) {
            resourceMap.put(player, new ResourceAllocation(resourceAllocation));
        }
    }

    /**
     * A function that checks if a {@link Player} can pay to build a dome.
     * @param player the {@link Player} object.
     * @return a boolean, True if they can pay for it, otherwise false.
     */
    public boolean canPayForDome(Player player){
        return this.resourceMap.get(player).getResourceAllocation() >= this.domeCost;
    }

    /**
     * A function that checks if a {@link Player} can pay to build a level.
     * @param player the {@link Player} object.
     * @return a boolean, True if they can pay for it, otherwise false.
     */
    public boolean canPayForLevel(Player player){
        return this.resourceMap.get(player).getResourceAllocation() >= this.levelCost;
    }

    /**
     * function that allows a player to pay for a Dome
     * @param player the {@link Player} object.
     */
    public void payForDome(Player player) {
        if (canPayForDome(player)) {
            throw new IllegalArgumentException("Player " + player.getPlayerNumber() + " can't afford to build a dome");
        }
        this.resourceMap.get(player).removeResources(this.domeCost);
    }

    /**
     * function that allows a player to pay for a level
     * @param player the {@link Player} object.
     */
    public void payForLevel(Player player) {
        if (canPayForLevel(player)) {
            throw new IllegalArgumentException("Player " + player.getPlayerNumber() + " can't afford to build a level");
        }
        this.resourceMap.get(player).removeResources(this.levelCost);
    }
}
