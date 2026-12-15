package tau.game.save_system.data;

import tau.game.util.strategy.InteractionStrategy;

public class NeutralObjectData {
    private String strategy;
    private int x;
    private int y;

    public void setStrategy(InteractionStrategy strategy) {
        this.strategy = strategy.toString();
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
