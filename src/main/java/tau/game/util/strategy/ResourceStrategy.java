package tau.game.util.strategy;

import tau.game.field.Tile;
import tau.game.units.Unit;

public class ResourceStrategy implements InteractionStrategy {
    public static final int RESOURCE_AMOUNT = 30;
    public Tile tile;

    public ResourceStrategy(Tile tile) {
        this.tile = tile;
    }

    @Override
    public String apply(Unit unit) {
        unit.collectResource(tile);
        return unit + " found " + RESOURCE_AMOUNT + " resource";
    }

    @Override
    public String toString() {
        return "ResourceStrategy";
    }
}
