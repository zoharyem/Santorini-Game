import Map.GameMap;
import Map.Location;
import Player.Player;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {
    ArrayList<Player> players;

    public static void main(String[] args) {
        GameMap map = new GameMap(5, 5);

        Location location = map.getMap()[1][1];

        List<Location> locations = map.getAdjacentLocations(location);

        for (Location loc : locations) {
            System.out.print("Location: (" + loc.getX() + ", " + loc.getY() + ")");
        }
    }

}
