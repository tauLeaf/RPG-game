package tau.game.units;

import tau.game.attribute.*;
import tau.game.util.Observable;
import tau.game.util.Observer;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Unit implements Observable {
    protected Health health;
    protected Armor armor;
    protected Attack attack;
    protected int speed;
    protected int id;
    private static int idGenerate = 0;
    private static final UnitTypeInfo unitTypeInfo = new UnitTypeInfo();
    protected int x;
    protected int y;

    private List<Observer> observers = new ArrayList<>();

    public Unit(int x, int y) {
        this.x = x;
        this.y = y;
        this.id = ++idGenerate;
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

    public void receiveDamage(int damage) {
        health.decreaseAmount(damage);

        if (health.getAmount() == 0) {
            notifyObjects(new UnitEvent(EventType.DESTROYED, id, damage, LocalTime.now()));
        }
        else {
            notifyObjects(new UnitEvent(EventType.DAMAGED, id, damage, LocalTime.now()));
        }
    }

    public void foundResources() {
        notifyObjects(new UnitEvent(EventType.RESOURCES_FOUND, id, 0, LocalTime.now()));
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
