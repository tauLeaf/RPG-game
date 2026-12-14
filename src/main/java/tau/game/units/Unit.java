package tau.game.units;

import tau.game.attribute.*;
import tau.game.field.Tile;
import tau.game.field.objects.*;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.util.Identifier;
import tau.game.util.Observable;
import tau.game.util.Observer;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Unit implements Observable {
    protected Health health;
    protected Armor armor;
    protected Attack attack;
    protected int baseHeal;
    protected int speed;
    protected int id;
    private static final UnitTypeInfo unitTypeInfo = new UnitTypeInfo();
    protected int x;
    protected int y;

    private List<Observer> observers = new ArrayList<>();

    public Unit(int x, int y) {
        this.x = x;
        this.y = y;
        this.id = Identifier.generateId();
        this.baseHeal = 10;
    }

    public Health getHealth() {
        return health;
    }

    public Armor getArmor() {
        return armor;
    }

    public Attack getAttack() {
        return attack;
    }

    public int getSpeed() {
        return speed;
    }

    public int getY() {
        return this.y;
    }

    public int getX() {
        return this.x;
    }

    public void setSpeed(int speed) {
        if (speed < 0) {
            this.speed = 0;
        }
        else {
            this.speed = speed;
        }
    }

    public void setX(int x) {
        if (x < 0) {
            throw new IllegalArgumentException("x in setX Unit is < 0");
        }
        this.x = x;
    }

    public void setY(int y) {
        if (y < 0) {
            throw new IllegalArgumentException("y in setY Unit is < 0");
        }
        this.y = y;
    }

    public void receiveDamage(int baseDamage) {
        int finalDamage = (int) (baseDamage * armor.getArmorMultiplier());

        health.decreaseAmount(finalDamage);

        if (health.getAmount() == 0) {
            notifyObjects(new UnitEvent(EventType.DESTROYED, id, finalDamage, LocalTime.now()));
        }
        else {
            notifyObjects(new UnitEvent(EventType.DAMAGED, id, finalDamage, LocalTime.now()));
        }

        System.out.println(this + " take " + finalDamage + ", and now its hp = " + health.getAmount());
    }

    public void heal() {
        health.increaseAmount(baseHeal);
        System.out.println(this + " heal on " + baseHeal + ", and now its hp = " + health.getAmount());
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                "Unit not found. Unit heal has been stopped."));
    }

    public int collectResource(Tile tile) {
        NeutralObject object = tile.getObject();
        if (object == null) {
            return 0;
        }
        int resources = switch (object) {
            case Artifact artifact -> 20;
            case Camp camp -> 10;
            case Cart cart -> 5;
            case Resource resource -> 50;
            default -> {
                System.out.println("Invalid resource");
                yield 0;
            }
        };
        notifyObjects(new UnitEvent(EventType.RESOURCES_FOUND, id, 0, LocalTime.now()));
        tile.setObject(null);

        return resources;
    }

    public abstract Unit copy();

    public abstract UnitType getType();

    public int getId() {
        return id;
    }

    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObjects(UnitEvent event) {
        for (Observer observer : observers) {
            observer.onUnitEvent(event);
        }
    }
}
