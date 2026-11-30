package tau.game.util.strategy;

import tau.game.units.Unit;

public class HealthRestoreStrategy implements InteractionStrategy {
    public static final int HEALTH_RESTORE = 25;

    public void apply(Unit unit) {
        unit.getHealth().increaseAmount(HEALTH_RESTORE);
        System.out.println(unit + " исцелился на " + HEALTH_RESTORE + "; здоровье = " + unit.getHealth().getAmount());
    }
}
