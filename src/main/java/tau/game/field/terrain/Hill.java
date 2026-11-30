package tau.game.field.terrain;

import tau.game.units.UnitType;

public class Hill implements Terrain {
    public boolean isPassable(UnitType type) {
        return true;
    }

    public double getSpeedModifier(UnitType type) {
        return 0.5;
    }

    public double getDefenseBonus(UnitType type) {
        return 1.5;
    }

    @Override
    public Terrain copy() {
        return new Hill();
    }

    @Override
    public String toString() {
        return "HILL";
    }
}
