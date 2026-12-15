package tau.game.units;

import tau.game.attribute.*;
import tau.game.field.Tile;
import tau.game.field.objects.*;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.save_system.data.UnitData;
import tau.game.util.Identifier;
import tau.game.util.Observable;
import tau.game.util.Observer;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Unit implements Observable {
    protected UnitType type;
    protected Health health;
    protected Attack attack;
    protected Armor armor;
    protected int baseHeal;
    protected int speed;
    protected int id;
    private static final UnitTypeInfo unitTypeInfo = new UnitTypeInfo();
    protected int x;
    protected int y;
    protected Logger logger;

    private List<Observer> observers = new ArrayList<>();

    public Unit(UnitType type, int x, int y, Logger logger) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.id = Identifier.generateId();
        this.baseHeal = 10;
        this.logger = logger;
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

    public void setType(UnitType type) {
        this.type = type;
    }

    public void setHealth(Health health) {
        this.health = health;
    }

    public void setAttack(Attack attack) {
        this.attack = attack;
    }

    public void setArmor(Armor armor) {
        this.armor = armor;
    }

    public void setBaseHeal(int baseHeal) {
        this.baseHeal = baseHeal;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLogger(Logger logger) {
        this.logger = logger;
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
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.USER,
                    "x in setX Unit is < 0. Operation aborted"));
            throw new IllegalArgumentException("x in setX Unit is < 0");
        }
        this.x = x;
    }

    public void setY(int y) {
        if (y < 0) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.USER,
                    "y in setY Unit is < 0. Operation aborted"));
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

        System.out.println(this + " take " + finalDamage + ", hp=" + health.getAmount());
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.COMBAT,
                this + " take " + finalDamage + ", hp=" + health.getAmount()  +
                ". ReceiveDamage finished successfully."));
    }

    public void heal() {
        health.increaseAmount(baseHeal);

        System.out.println(this + " heal on " + baseHeal + ", now hp = " + health.getAmount());
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.COMBAT,
                this + " heal on " + baseHeal + ", hp=" + health.getAmount()));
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
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.UNIT,
                        "Invalid resource. Collect resource returns 0"));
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

    public UnitData getUnitData() {
        UnitData unitData = new UnitData();

        unitData.setArmor(armor.getAmount());
        unitData.setAttack(attack.getAmount());
        unitData.setHealth(health.getAmount());
        unitData.setId(id);
        unitData.setType(type);
        unitData.setBaseHeal(baseHeal);
        unitData.setSpeed(speed);
        unitData.setX(x);
        unitData.setY(y);

        return unitData;
    }
}
