package tau.game.util.strategy;

import tau.game.units.Unit;

public class ResourceStrategy implements InteractionStrategy {
    public static final int RESOURCE_AMOUNT = 30;

    public void apply(Unit unit) {
        unit.foundResources();
        System.out.printf(unit + " получил " + RESOURCE_AMOUNT + " ресурсов");
    }
}
