package tau.game.util.strategy;

import tau.game.units.Unit;

public class AttackBoostStrategy implements InteractionStrategy {
    public static final int ATTACK_BOOST = 10;

    public void apply(Unit unit) {
        unit.getAttack().increaseAmount(ATTACK_BOOST);
        System.out.println(unit + " увеличил атаку на " + ATTACK_BOOST + "; атака = " + unit.getAttack().getAmount());
    }
}
