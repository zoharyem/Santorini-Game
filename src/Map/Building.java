package Map;

public class Building {
    private int level = 0;

    public Building() {
    }

    public void incrementLevel() {
        level++;
    }

    public void decrementLevel() {
        level--;
    }

    public void updateLevel(int updateAmount) {
        level += updateAmount;
    }

    public void resetLevel() {
        level = 0;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }
}
