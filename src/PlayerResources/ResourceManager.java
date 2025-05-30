package PlayerResources;

import Player.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


/**
 * A class created to implement the resource scarcity extension.
 * This class has been inspired by the human value of Intelligence.
 * The addition of resource scarcity to this game modification pushes players to strategies far more intently,
 * Encouraging intelligent thinking.
 */
public class ResourceManager {
    private int domeCost;
    private int levelCost;
    private int resourceAllocation;
    private Map<Player, ResourceAllocation> resourceMap;
    private static ResourceManager instance;

    /**
     * The ResourceManager constructor.
     * @param levelCost the cost of building a level.
     * @param domeCost the cost of building a dome.
     * @param players a list of players.
     */
    private ResourceManager(int levelCost, int domeCost, int resourceAllocation, ArrayList<Player> players) {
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
        if (!canPayForDome(player)) {
            throw new IllegalArgumentException("Player " + player.getPlayerNumber() + " can't afford to build a dome");
        }
        this.resourceMap.get(player).removeResources(this.domeCost);
    }

    /**
     * function that allows a player to pay for a level
     * @param player the {@link Player} object.
     */
    public void payForLevel(Player player) {
        if (!canPayForLevel(player)) {
            throw new IllegalArgumentException("Player " + player.getPlayerNumber() + " can't afford to build a level");
        }
        this.resourceMap.get(player).removeResources(this.levelCost);
    }

    /**
     * A fcuntion that returns the number of resources a player has.
     * @param player The {@link Player}.
     * @return an int, the number of resources the {@link Player} has in their {@link ResourceAllocation}.
     */
    public int getResources(Player player) {
        return this.resourceMap.get(player).getResourceAllocation();
    }


    /**
     * Function to get the only existing instance of a ResourceManager.
     * @return the only ResourceManager instance
     */
    public static ResourceManager getInstance(ArrayList<Player> players) {
        if (instance == null) {
            instance = new ResourceManager(1, 2, 5, players);
        }

        return instance;
    }
}
