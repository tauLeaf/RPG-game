package tau.game.field.terrain;

import tau.game.units.UnitType;

public class Flat implements Terrain {
    public boolean isPassable(UnitType type) {
        return true;
    }

    public double getSpeedModifier(UnitType type) {
        return 1.0;
    }

    public double getDefenseBonus(UnitType type) {
        return 1.0;
    }

    @Override
    public Terrain copy() {
        return new Flat();
    }

    @Override
    public String toString() {
        return "FLAT";
    }
}
