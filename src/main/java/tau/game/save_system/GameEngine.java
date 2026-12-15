package tau.game.save_system;

import tau.game.field.GameField;
import tau.game.field.Tile;
import tau.game.field.buildings.Base;
import tau.game.field.buildings.Building;
import tau.game.field.objects.NeutralObject;
import tau.game.field.terrain.Flat;
import tau.game.field.terrain.Forest;
import tau.game.field.terrain.Hill;
import tau.game.field.terrain.Mountains;
import tau.game.save_system.data.*;
import tau.game.units.Unit;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {
    private GameField field;
    private Base base;

    public GameMemento createMemento() {
        GameMemento gameMemento = new GameMemento();

        gameMemento.setFieldData(field.getFieldData());
        gameMemento.setBaseData(base.getBaseData());

        List<Unit> units = field.getUnits();
        List<UnitData> unitsData = new ArrayList<>();
        for (Unit unit : units) {
            unitsData.add(unit.getUnitData());
        }
        gameMemento.setUnitsData(unitsData);

        List<NeutralObject> neutralObjects = field.getNeutralObjects();
        List<NeutralObjectData> neutralObjectData = new ArrayList<>();
        for (NeutralObject object : neutralObjects) {
            neutralObjectData.add(object.getNeutralObjectData());
        }
        gameMemento.setNeutralObjectsData(neutralObjectData);

        gameMemento.setGameProgressData(new GameProgressData());

        gameMemento.setVersion(1);
        gameMemento.setChecksum(1);

        return gameMemento;
    }

    public void restore(GameMemento memento) {
        // Сначала восстановим поле пустыми клетками только с типами местности
        FieldData fieldData = memento.getFieldData();

        int[][] tiles = fieldData.getTiles();
        for (int y = 0; y < fieldData.getHeight(); y++) {
            for (int x = 0; x < fieldData.getWidth(); x++) {
                switch (tiles[y][x]) {
                    case 0 -> {
                        field.setTile(new Tile(new Flat()), x, y);
                    }
                    case 1 -> {
                        field.setTile(new Tile(new Hill()), x, y);
                    }
                    case 2 -> {
                        field.setTile(new Tile(new Forest()), x, y);
                    }
                    case 3 -> {
                        field.setTile(new Tile(new Mountains()), x, y);
                    }
                }
            }
        }

        // Поставим базу
        BaseData baseData = memento.getBaseData();
        Base base = new Base(baseData.getX(), baseData.getY(), baseData.getCurrentUnitAmount(),
                baseData.getMaxUnitAmount(), baseData.getDefenseLevel(), baseData.getResourceAmount(),
                baseData.getStorageResourceAmount(), baseData.isCanResearch(), baseData.getResearchLevel(),
                baseData.getResearchCost(), baseData.getHealCost(), new ArrayList<Building>(), field.getLogger());

        field.setBase(base, baseData.getX(), baseData.getY());


    }
}
