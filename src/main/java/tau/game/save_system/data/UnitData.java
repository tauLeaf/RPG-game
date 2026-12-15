package tau.game.save_system.data;

import tau.game.attribute.Armor;
import tau.game.attribute.Attack;
import tau.game.attribute.Health;
import tau.game.logger.Logger;
import tau.game.units.UnitType;
import tau.game.units.UnitTypeInfo;
import tau.game.util.Observer;

import java.util.ArrayList;
import java.util.List;

public class UnitData {
    private UnitType type;
    private int health;
    private int attack;
    private int armor;
    private int baseHeal;
    private int speed;
    private int id;
    private int x;
    private int y;

    public UnitType getType() {
        return type;
    }

    public int getHealth() {
        return health;
    }

    public int getAttack() {
        return attack;
    }

    public int getArmor() {
        return armor;
    }

    public int getBaseHeal() {
        return baseHeal;
    }

    public int getSpeed() {
        return speed;
    }

    public int getId() {
        return id;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setType(UnitType type) {
        this.type = type;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public void setBaseHeal(int baseHeal) {
        this.baseHeal = baseHeal;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setY(int y) {
        this.y = y;
    }
}
