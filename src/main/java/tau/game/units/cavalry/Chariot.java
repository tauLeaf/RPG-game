package tau.game.units.cavalry;

import tau.game.attribute.*;
import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Chariot extends Cavalry {
    public Chariot(int x, int y, Logger logger) {
        super(UnitType.CHARIOT, x, y, logger);

        attack = new Attack(35);
        armor = new Armor(3);
        health = new Health(90);
        speed = 3;
    }

    public Chariot(int x, int y, int attack, int armor, int health, int speed, Logger logger) {
        super(x, y, attack, armor, health, speed, logger);
    }

    @Override
    public void attack(Unit enemy) {
        System.out.println("Chariot is attacking");
    }

    @Override
    public void defend() {
        System.out.println("Chariot is defending");
    }

    @Override
    public Unit copy() {
        return new Chariot(x, y, attack.getAmount(), armor.getAmount(), health.getAmount(), speed, logger);
    }

    @Override
    public UnitType getType() {
        return UnitType.CHARIOT;
    }

    @Override
    public String toString() {
        return "ChariotID=" + id + ", (" + x + ", " + y + "), " + health + ", " + armor + ", " + attack + ", " +
                "speed=" + speed;
    }
}
