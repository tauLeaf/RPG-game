package tau.game.field;

import tau.game.units.EventType;
import tau.game.units.UnitEvent;
import tau.game.util.Observer;
import tau.game.units.Unit;
import tau.game.units.UnitType;
import tau.game.units.cavalry.factory.ChariotFactory;
import tau.game.units.cavalry.factory.HorsemanFactory;
import tau.game.units.infantry.factory.IroncladFactory;
import tau.game.units.infantry.factory.SwordsmanFactory;
import tau.game.units.ranged.factory.CrossbowmanFactory;
import tau.game.units.ranged.factory.ScoutFactory;
import tau.game.util.strategy.ResourceStrategy;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Base implements Observer {
    private int x;
    private int y;
    List<Unit> units;
    private int maxUnits;
    private int defenseLevel;
    private int resources;

    public Base(int x, int y) {
        this.x = x;
        this.y = y;
        units = new ArrayList<>();
        maxUnits = 64;
        defenseLevel = 10;
        resources = 0;
    }

    public Base(int x, int y, List<Unit> units, int maxUnits, int defenseLevel, int resources) {
        this.x = x;
        this.y = y;
        this.units = null;
        this.maxUnits = maxUnits;
        this.defenseLevel = defenseLevel;
        this.resources = resources;
    }


    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Unit createUnit(UnitType type, int x, int y) {
        Unit unit = switch (type) {
            case SWORDSMAN -> new SwordsmanFactory().createUnit(x, y);
            case IRONCLAD -> new IroncladFactory().createUnit(x, y);
            case CROSSBOWMAN -> new CrossbowmanFactory().createUnit(x, y);
            case SCOUT -> new ScoutFactory().createUnit(x, y);
            case CHARIOT -> new ChariotFactory().createUnit(x, y);
            case HORSEMAN -> new HorsemanFactory().createUnit(x, y);
        };
        units.add(unit);

        unit.subscribe(this);
        unit.notifyObjects(new UnitEvent(EventType.CREATED, unit.getId(), 0, LocalTime.now()));

        return unit;
    }

    public Unit getUnit(int id) {
        for (Unit unit : units) {
            if (unit.getId() == id) {
                return unit;
            }
        }
        throw new IllegalArgumentException("Unit has not found");
    }

    public boolean removeUnit(int id) {
        for (Unit unit : units) {
            if (unit.getId() == id) {
                unit.notifyObjects(new UnitEvent(EventType.DESTROYED, unit.getId(), 0, LocalTime.now()));
                unit.unsubscribe(this);
                return true;
            }
        }
        return false;
    }

    public void onUnitEvent(UnitEvent event) {
        switch (event.getType()) {
            case EventType.CREATED -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has been created");
            }
            case EventType.DAMAGED -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has been damaged");
            }
            case EventType.DESTROYED -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has been destroyed");
                units.remove(this.getUnit(event.getUnitId()));
            }
            case EventType.RESOURCES_FOUND -> {
                System.out.println("Unit with id=" + event.getUnitId() + " has founded resources");
                resources += ResourceStrategy.RESOURCE_AMOUNT;
            }
        }
    }

    public int size() {
        return units.size();
    }

    public boolean isEmpty() {
        return units.isEmpty();
    }

    public Base copy() {
        return new Base(x, y, units, maxUnits, defenseLevel, resources);
    }
}
