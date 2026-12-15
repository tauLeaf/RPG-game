package tau.game.util.strategy;

import tau.game.units.Unit;

public class AttackBoostStrategy implements InteractionStrategy {
    public static final int ATTACK_BOOST = 10;

    @Override
    public String apply(Unit unit) {
        unit.getAttack().increaseAmount(ATTACK_BOOST);
        return unit + " increase attack on " + ATTACK_BOOST + "; attack=" + unit.getAttack().getAmount();
    }

    @Override
    public String toString() {
        return "AttackBoostStrategy";
    }
}
