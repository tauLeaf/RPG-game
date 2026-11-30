package tau.game.field.terrain;

import tau.game.units.UnitType;

public interface Terrain {
    boolean isPassable(UnitType type);
    double getSpeedModifier(UnitType type);
    double getDefenseBonus(UnitType type);

    Terrain copy();
}
