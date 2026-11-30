package tau.game.field.objects;

import tau.game.units.Unit;
import tau.game.util.strategy.InteractionStrategy;

public abstract class NeutralObject {
    protected InteractionStrategy strategy;

    protected NeutralObject() {}

    public NeutralObject(InteractionStrategy strategy) {
        this.strategy = strategy;
    }

    public void interact(Unit unit) {
        strategy.apply(unit);
    }

    public void setStrategy(InteractionStrategy strategy) {
        this.strategy = strategy;
    }

    public abstract NeutralObject copy();
}
