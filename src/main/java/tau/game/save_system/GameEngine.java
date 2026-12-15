package tau.game.save_system;

import tau.game.attribute.Armor;
import tau.game.attribute.Attack;
import tau.game.attribute.Health;
import tau.game.field.GameField;
import tau.game.field.Tile;
import tau.game.field.buildings.Base;
import tau.game.field.buildings.Building;
import tau.game.field.objects.NeutralObject;
import tau.game.field.terrain.Flat;
import tau.game.field.terrain.Forest;
import tau.game.field.terrain.Hill;
import tau.game.field.terrain.Mountains;
import tau.game.logger.Logger;
import tau.game.save_system.data.*;
import tau.game.units.Unit;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {
    private GameField field;
    private Base base;
    private Logger logger;

    public GameEngine(GameField field, Base base, Logger logger) {
        this.field = field;
        this.base = base;
        this.logger = logger;
    }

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

        field.setUnits(null);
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
        Base base = new Base(baseData.getX(), baseData.getY(), 0,
                baseData.getMaxUnitAmount(), baseData.getDefenseLevel(), baseData.getResourceAmount(),
                baseData.getStorageResourceAmount(), baseData.isCanResearch(), baseData.getResearchLevel(),
                baseData.getResearchCost(), baseData.getHealCost(), new ArrayList<Building>(), logger);

        field.setBase(base, baseData.getX(), baseData.getY());

        // Восстановим юнитов на клетки и в список поля
        List<UnitData> unitsData = memento.getUnitsData();
        List<Unit> units = new ArrayList<>();
        for (UnitData unitData : unitsData) {
            Unit unit = base.createUnit(unitData.getType(), unitData.getX(), unitData.getY(), logger);

            unit.setHealth(new Health(unitData.getHealth()));
            unit.setArmor(new Armor(unitData.getArmor()));
            unit.setAttack(new Attack(unitData.getAttack()));
            unit.setBaseHeal(unitData.getBaseHeal());
            unit.setSpeed(unitData.getSpeed());
            unit.setId(unit.getId());

            units.add(unit);
        }

        for (Unit unit : units) {
            field.setUnit(unit, unit.getX(), unit.getY());
        }

        field.setUnits(units);


    }
}
