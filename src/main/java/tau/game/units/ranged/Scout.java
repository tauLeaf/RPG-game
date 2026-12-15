package tau.game.units.ranged;

import tau.game.attribute.*;
import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Scout extends RangedUnit {
    public Scout(int x, int y, Logger logger) {
        super(UnitType.SCOUT, x, y, logger);

        attack = new Attack(15);
        armor = new Armor(3);
        health = new Health(50);
        speed = 3;
    }

    public Scout(int x, int y, int attack, int armor, int health, int speed, Logger logger) {
        super(x, y, attack, armor, health, speed, logger);
    }

    @Override
    public void attack(Unit enemy) {
        System.out.println("Scout is attacking");
    }

    @Override
    public void defend() {
        System.out.println("Scout is defending");
    }

    @Override
    public Unit copy() {
        return new Scout(x, y, attack.getAmount(), armor.getAmount(), health.getAmount(), speed, logger);
    }

    @Override
    public UnitType getType() {
        return UnitType.SCOUT;
    }

    @Override
    public String toString() {
        return "ScoutID=" + id + ", (" + x + ", " + y + "), " + health + ", " + armor + ", " + attack + ", " +
                "speed=" + speed;
    }
}
