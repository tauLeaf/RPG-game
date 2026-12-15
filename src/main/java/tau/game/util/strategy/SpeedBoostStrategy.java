package tau.game.util.strategy;

import tau.game.units.Unit;

public class SpeedBoostStrategy implements InteractionStrategy {
    public static final int SPEED_BOOST = 1;

    @Override
    public String apply(Unit unit) {
        unit.setSpeed(unit.getSpeed() + SPEED_BOOST);
        return unit + " speed up on " + SPEED_BOOST + "; speed=" + unit.getSpeed();
    }

    @Override
    public String toString() {
        return "SpeedBoostStrategy";
    }
}
