package tau.game.field.terrain;

import tau.game.units.UnitType;

public class TerrainProxy implements Terrain {
    private Terrain realTerrain;

    public TerrainProxy(Terrain terrain) {
        realTerrain = terrain;
    }

    @Override
    public boolean isPassable(UnitType type) {
        boolean result = realTerrain.isPassable(type);

        if (!result) {
            System.out.println(type + " не может пройти через " + realTerrain);
        }
        return result;
    }

    @Override
    public double getSpeedModifier(UnitType type) {
        System.out.println(type + " получает модификатор скорости на " + realTerrain.getSpeedModifier(type));

        return realTerrain.getSpeedModifier(type);
    }

    @Override
    public double getDefenseBonus(UnitType type) {
        System.out.println("Юнит получает модификатор бонуса защиты в " + realTerrain.getDefenseBonus(type));

        return realTerrain.getDefenseBonus(type);
    }

    @Override
    public Terrain copy() {
        return new TerrainProxy(realTerrain.copy());
    }
}
