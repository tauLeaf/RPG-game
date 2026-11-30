package tau.game.field.terrain;

import tau.game.units.UnitType;

public class Mountains implements Terrain {
    public boolean isPassable(UnitType type) {
        return type == UnitType.SCOUT;
    }

    public double getSpeedModifier(UnitType type) {
        return 0.5;
    }

    public double getDefenseBonus(UnitType type) {
        return 1.8;
    }

    @Override
    public Terrain copy() {
        return new Mountains();
    }

    @Override
    public String toString() {
        return "MOUNTAINS";
    }
}
