package Map;

public class Building {
    private int level;
    private boolean hasDome;

    public Building() {
        level = LevelLimits.MINIMUM_LEVEL;
        hasDome = false;
    }

    public int getLevel() {
        return level;
    }

    public void incrementLevel() {
        level = Math.min(level + 1, LevelLimits.MAXIMUM_LEVEL);
    }

    public void decrementLevel() {
        level = Math.max(level - 1, LevelLimits.MINIMUM_LEVEL);
    }

    public void updateLevel(int updateAmount) {
        level = Math.max(Math.min(level + updateAmount, LevelLimits.MAXIMUM_LEVEL), LevelLimits.MINIMUM_LEVEL);
    }

    public void resetLevel() {
        level = LevelLimits.MINIMUM_LEVEL;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public boolean getHasDome() {
        return hasDome;
    }

    public void setHasDome(boolean hasDome) {
        this.hasDome = hasDome;
    }
}
