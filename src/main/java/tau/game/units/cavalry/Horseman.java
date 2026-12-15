package tau.game.units.cavalry;

import tau.game.attribute.*;
import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Horseman extends Cavalry {
    public Horseman(int x, int y, Logger logger) {
        super(UnitType.HORSEMAN, x, y, logger);

        attack = new Attack(15);
        armor = new Armor(3);
        health = new Health(50);
        speed = 3;
    }

    public Horseman(int x, int y, int attack, int armor, int health, int speed, Logger logger) {
        super(x, y, attack, armor, health, speed, logger);
    }

    @Override
    public void attack(Unit enemy) {
        System.out.println("Horseman is attacking");
    }

    @Override
    public void defend() {
        System.out.println("Horseman is defending");
    }

    @Override
    public Unit copy() {
        return new Horseman(x, y, attack.getAmount(), armor.getAmount(), health.getAmount(), speed, logger);
    }

    @Override
    public UnitType getType() {
        return UnitType.HORSEMAN;
    }

    @Override
    public String toString() {
        return "HorsemanID=" + id + ", (" + x + ", " + y + "), " + health + ", " + armor + ", " + attack + ", " +
                "speed=" + speed;
    }
}
