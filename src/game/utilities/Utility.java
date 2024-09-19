package game.utilities;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Utility class providing helper methods to calculate distances and check adjacency between locations.
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class Utility {
    /**
     * Helper method to check if two locations are adjacent (Manhattan distance of 1).
     * It checks if two locations are adjacent either horizontally, vertically, or diagonally.
     *
     * @param a the first location
     * @param b the second location
     * @return true if the locations are adjacent, false otherwise
     */
    public static boolean isAdjacent(Location a, Location b) {
        int dx = Math.abs(a.x() - b.x());
        int dy = Math.abs(a.y() - b.y());

        // Return true if the locations are adjacent in any direction, including diagonally
        return (dx <= 1 && dy <= 1) && (dx + dy > 0);
    }

    /**
     * Compute the Euclidean distance between two locations.
     * It calculates the maximum of the absolute differences between the x and y coordinates.
     *
     * @param a the first location
     * @param b the second location
     * @return the Euclidean distance between two locations.
     */
    public static int distance(Location a, Location b) {
        return Math.max(Math.abs(a.x() - b.x()), Math.abs(a.y() - b.y()));
    }
}
