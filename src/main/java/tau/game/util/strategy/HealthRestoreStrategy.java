package tau.game.util.strategy;

import tau.game.units.Unit;

public class HealthRestoreStrategy implements InteractionStrategy {
    public static final int HEALTH_RESTORE = 25;

    @Override
    public String apply(Unit unit) {
        unit.getHealth().increaseAmount(HEALTH_RESTORE);
        return unit + " heal on " + HEALTH_RESTORE + "; health=" + unit.getHealth().getAmount();
    }

    @Override
    public String toString() {
        return "HealthRestoreStrategy";
    }
}
