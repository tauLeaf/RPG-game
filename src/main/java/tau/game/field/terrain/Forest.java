package tau.game.field.terrain;

import tau.game.units.UnitType;

public class Forest implements Terrain {
    public boolean isPassable(UnitType type) {
        return type != UnitType.CHARIOT && type != UnitType.HORSEMAN;
    }

    public double getSpeedModifier(UnitType type) {
        return 0.5;
    }

    public double getDefenseBonus(UnitType type) {
        return 1.7;
    }

    @Override
    public Terrain copy() {
        return new Forest();
    }

    @Override
    public String toString() {
        return "FOREST";
    }
}
