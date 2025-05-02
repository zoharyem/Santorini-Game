package Map;

/**
 * A Class representing a building in the Santorini Game.
 * A building has levels and either does or does not have a dome.
 * Note that {@link Building#level} indicates the number of non-dome levels thi building has.
 */
public class Building {
    private int level;
    private boolean hasDome;

    /**
     * The constructor for the Building Class.
     */
    public Building() {
        level = LevelLimits.MINIMUM_LEVEL;
        hasDome = false;
    }

    /**
     * A function that returns the number of levels this building has.
     *
     * @return an int.
     */
    public int getLevel() {
        return level;
    }

    /**
     * A function that increments the number of levels this building has.
     */
    public void incrementLevel() {
        level = clampLevel(level + 1);
    }

    /**
     * A function that decrements the number of levels this building has.
     */
    public void decrementLevel() {
        level = clampLevel(level - 1);
    }

    /**
     * A function that returns the hasDome boolean.
     *
     * @return A boolean. True if the Building has a dome, False otherwise.
     */
    public boolean getHasDome() {
        return this.hasDome;
    }

    /**
     * A function that builds the dome on this building.
     */
    public void buildDome() {
        this.hasDome = true;
    }

    /**
     * A function used to check if this building can be Built on.
     *
     * @return a boolean. True if this building can be Built on, false othrewise.
     */
    public boolean canBuildBuilding() {
        return this.getLevel() < LevelLimits.MAXIMUM_LEVEL && !this.getHasDome();
    }

    /**
     * A function used to check if a dome can be built on this building.
     *
     * @return a boolean. True if a dome can be built on this building, false othrewise.
     */
    public boolean canBuildDome() {
        return this.getLevel() == LevelLimits.MAXIMUM_LEVEL && !this.getHasDome();
    }

    /**
     * Function to update the level of the Building
     * by setting it to the current level + the input
     *
     * @param updateAmount the amount to update the level by
     */
    public void updateLevel(int updateAmount) {
        this.level = clampLevel(level + updateAmount);
    }

    /**
     * Function to reset the level of the Building
     * to its minimum value, {@link LevelLimits#MINIMUM_LEVEL}
     */
    public void resetLevel() {
        level = LevelLimits.MINIMUM_LEVEL;
    }

    /**
     * Function to set the level of the Building
     *
     * @param level the value to set the level to
     */
    public void setLevel(int level) {
        this.level = clampLevel(level);
    }

    /**
     * Private helper function to ensure the level of the building
     * is always between the minimum value, {@link LevelLimits#MINIMUM_LEVEL},
     * and the maximum value, {@link LevelLimits#MAXIMUM_LEVEL}
     *
     * @param level level to be clamped
     * @return level clamped between the minimum and maximum value
     */
    private int clampLevel(int level) {
        return Math.max(Math.min(level, LevelLimits.MAXIMUM_LEVEL), LevelLimits.MINIMUM_LEVEL);
    }
}
