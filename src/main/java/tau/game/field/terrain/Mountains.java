package tau.game.field.terrain;

import tau.game.units.UnitType;

public class Mountains implements Terrain {
    public boolean isPassable(UnitType type) {
        return type == UnitType.SCOUT;
    }

    public double getSpeedModifier(UnitType type) {
        return 0.2;
    }

    public double getDefenseBonus(UnitType type) {
        return 1.8;
    }
}
