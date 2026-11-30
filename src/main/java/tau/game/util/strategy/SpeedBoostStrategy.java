package tau.game.util.strategy;

import tau.game.units.Unit;

public class SpeedBoostStrategy implements InteractionStrategy {
    public static final int SPEED_BOOST = 1;

    public void apply(Unit unit) {
        unit.setSpeed(unit.getSpeed() + SPEED_BOOST);
        System.out.println(unit + " ускорился на " + SPEED_BOOST + "; скорость = " + unit.getSpeed());
    }
}
