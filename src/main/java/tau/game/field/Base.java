package tau.game.field;

import tau.game.units.Unit;
import tau.game.units.UnitFactory;
import tau.game.units.UnitType;
import tau.game.units.cavalry.factory.ChariotFactory;
import tau.game.units.cavalry.factory.HorsemanFactory;
import tau.game.units.infantry.Ironclad;
import tau.game.units.infantry.factory.IroncladFactory;
import tau.game.units.infantry.factory.SwordsmanFactory;
import tau.game.units.ranged.Crossbowman;
import tau.game.units.ranged.Scout;
import tau.game.units.ranged.factory.CrossbowmanFactory;
import tau.game.units.ranged.factory.ScoutFactory;

import java.util.ArrayList;

public class Base {
    private int x;
    private int y;
    ArrayList<Unit> units;
    private int maxUnits;
    private int defenseLevel;
    private int resources;

    public Base(int x, int y) {
        this.x = x;
        this.y = y;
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
        return unit;
    }

    public boolean removeUnit(int id) {
        for (Unit unit : units) {
            if (unit.getId() == id) {
                units.remove(unit);
                return true;
            }
        }
        return false;
    }

    //TODO: Реакция на уничтожение юнита - при гибели юнита база получает уведомление (паттерн «Наблюдатель») и
    // может, например, уменьшить счётчик, освободить лимит.


}
