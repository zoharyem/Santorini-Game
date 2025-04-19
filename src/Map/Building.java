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
     * @return an int.
     */
    public int getLevel() {
        return level;
    }

    /**
     * A function that increments the number of levels this building has.
     */
    public void incrementLevel() {
        this.level = Math.min(this.level + 1, LevelLimits.MAXIMUM_LEVEL);
    }

    /**
     * A function that decrements the number of levels this building has.
     */
    private void decrementLevel() {
        this.level = Math.max(this.level - 1, LevelLimits.MINIMUM_LEVEL);
    }

    /**
     * A function that returns the hasDome boolean.
     * @return A boolean. True if the Building has a dome, False otherwise.
     */
    public boolean getHasDome() {
        return this.hasDome;
    }

    /**
     * A function that builds the dome on this building.
     * @return A boolean. True if the Building has a dome, False otherwise.
     */
    private void buildDome() {
        this.hasDome = true;
    }

    /**
     * A function used to check if this building can be Built on.
     * @return a boolean. True if this building can be Built on, false othrewise.
     */
    public boolean canBuildBuilding() {return this.getLevel() < 3 && !this.getHasDome();}

    /**
     * A function used to check if a dome can be built on this building.
     * @return a boolean. True if a dome can be built on this building, false othrewise.
     */
    public boolean canBuildDome() {return this.getLevel() == 3 && !this.getHasDome();}

    /**
     * //Todo This function probably shoudlnt be public. we should have a make dome function. domes arnt ever removed.
     */
    private void setHasDome(boolean hasDome) {
        this.hasDome = hasDome;
    }

    //Todo what are the follwoing functions for?

    public void updateLevel(int updateAmount) {
        this.level = Math.max(Math.min(this.level + updateAmount, LevelLimits.MAXIMUM_LEVEL), LevelLimits.MINIMUM_LEVEL);
    }

    public void resetLevel() {
        level = LevelLimits.MINIMUM_LEVEL;
    }

    public void setLevel(int level) {
        this.level = level;
    }
}
