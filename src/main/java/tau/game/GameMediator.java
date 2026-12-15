package tau.game;

import tau.game.attribute.Direction;
import tau.game.field.buildings.Base;
import tau.game.field.buildings.BuildingType;
import tau.game.field.GameField;
import tau.game.field.Tile;
import tau.game.field.objects.NeutralObject;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.units.UnitType;
import tau.game.units.Unit;
import tau.game.units.UnitTypeInfo;
import tau.game.util.GameFieldDraw;

import java.time.LocalDateTime;

public class GameMediator {
    private GameField field;
    private Base base;
    private Logger logger;

    public GameMediator(int width, int height, Logger logger) {
        if (width < 0 || height < 0) {
            System.out.println("Error: width or height is not available.");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.USER,
                    "Error: width or height is not available. Creating GameField has been stopped."));
            return;
        }

        field = new GameField(width, height, logger);
        base = null;
        this.logger = logger;
    }

    public int getWidth() {
        return field.getWidth();
    }

    public int getHeight() {
        return field.getHeight();
    }

    public GameField getField() {
        return field;
    }

    public Tile getTile(int x, int y) {
        return field.getTile(x, y);
    }

    public void setNeutralObjectAt(NeutralObject object, int x, int y) {
        field.setNeutralObjectAt(object, x, y);
    }

    public void createBase(int x, int y) {
        base = field.createBase(x, y);
    }

    public Base getBase() {
        return base;
    }

    public void createBuilding(BuildingType type, int x, int y) {
        field.createBuilding(type, x, y);
    }

    public Unit getUnit(int id) {
        return field.getUnit(id);
    }

    public Unit getUnit(int x, int y) {
        return field.getUnit(x, y);
    }

    public void produceUnit(UnitType type, int x, int y) {
        if (x >= getWidth() || x < 0 || y >= getHeight() || y < 0) {
            System.out.println("Invalid x,y values");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "Invalid x,y values. Produce unit has been stopped."));
            return;
        }
        else if (base.getCurrentUnitAmount() >= base.getMaxUnitAmount()) {
            System.out.println("The unit amount has reached the limit");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "The unit amount has reached the limit. Produce unit has been stopped."));
            return;
        }
        else if (UnitTypeInfo.getInfo(type).getCost() > base.getResourceAmount()) {
            System.out.println("Not enough resources");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "Not enough resources. Produce unit has been stopped."));
            return;
        }

        base.decreaseResourceAmount(UnitTypeInfo.getInfo(type).getCost());
        field.createUnit(type, x, y);
    }

    public Unit createUnit(UnitType type, int x, int y) {
        if (x >= getWidth() || x < 0 || y >= getHeight() || y < 0) {
            System.out.println("Invalid x,y");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "Invalid x,y. Create unit has been stopped."));
        }
        return field.createUnit(type, x, y);
    }

    public void removeUnit(int id) {
        field.removeUnit(id);
    }

    public void removeUnit(int x, int y) {
        field.removeUnit(x, y);
    }

    public void moveUnit(int unitId, Direction direction) {
        Unit unit = getUnit(unitId);

        if (unit == null) {
            System.out.println("Unit hasn't been found");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "Unit hasn't been found. Move unit has been stopped."));
            return;
        }

        while (unit.getSpeed() > 0) {
            GameFieldDraw.drawField(this);
            if (field.moveUnit(unit, direction)) {
                if (field.getTile(unit.getX(), unit.getY()).getObject() != null) {
                    NeutralObject object = field.getTile(unit.getX(), unit.getY()).getObject();
                    object.interact(unit, logger);
                    field.getTile(unit.getX(), unit.getY()).setObject(null);
                }
            }
            else {
                break;
            }
        }
    }

    public void attack(int unitId, int targetId) {
        Unit unit = getUnit(unitId);
        Unit target = getUnit(targetId);

        if (unit == null) {
            System.out.println("Attacker not found");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.UNIT,
                    "Attacker not found. Unit combat has been stopped."));
            return;
        }
        else if (target == null) {
            System.out.println("Target nof found");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.UNIT,
                    "Target not found. Unit combat has been stopped."));
            return;
        }

        target.receiveDamage(unit.getAttack().getAmount());
    }

    public void heal(int unitId) {
        Unit unit = getUnit(unitId);

        if (unit == null) {
            System.out.println("Unit not found");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.UNIT,
                    "Unit not found. Unit heal has been stopped."));
            return;
        }
        unit.heal();
    }

    public void collectResource(int unitId, int x, int y) {
        Unit unit = getUnit(unitId);

        if (unit == null) {
            System.out.println("Unit not found");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "Unit not found. CollectResource has been stopped."));
            return;
        }

        base.increaseResourceAmount(unit.collectResource(getTile(x, y)));
    }

    public void increaseResource(int amount) {
        base.increaseResourceAmount(amount);
    }

    public void research() {
        base.research();
    }

    public void distributeResource(String act, int amount) {
        if (act.equals("put")) {
            base.putResourceInStorage(amount);
        }
        else if (act.equals("pull")) {
            base.pullResourceInStorage(amount);
        }
        else {
            System.out.println("Invalid <act> in distributeResource");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "Invalid <act> in distributeResource. DistributeResource has been stopped."));
        }
    }

    public void getStats() {
        field.printUnitStats();
        base.printBuildingStats();
        base.printResourceAmount();
    }

    public void printUnitStats() {
        field.printUnitStats();
    }

    public void printBuildingStats() {
        base.printBuildingStats();
    }

    public void printResourceStats() {
        base.printResourceAmount();
    }

    public GameMediator copyGameController() {
        GameMediator newGame = new GameMediator(field.getWidth(), field.getHeight(), logger);

        newGame.field = this.field.copy();
        newGame.base = this.base;

        return newGame;
    }

    public void clear() {
        field.clear();
        field = null;
        base = null;
    }
}
