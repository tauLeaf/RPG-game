package tau.game.units.ranged;

import tau.game.attribute.*;
import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Crossbowman extends RangedUnit {
    public Crossbowman(int x, int y, Logger logger) {
        super(UnitType.CROSSBOWMAN, x, y, logger);

        attack = new Attack(30);
        armor = new Armor(3);
        health = new Health(70);
        speed = 2;
    }

    public Crossbowman(int x, int y, int attack, int armor, int health, int speed, Logger logger) {
        super(x, y, attack, armor, health, speed, logger);
    }

    @Override
    public void attack(Unit enemy) {
        System.out.println("Crossbowman is attacking");
    }

    @Override
    public void defend() {
        System.out.println("Crossbowman is defending");
    }

    @Override
    public Unit copy() {
        return new Crossbowman(x, y, attack.getAmount(), armor.getAmount(), health.getAmount(), speed, logger);
    }

    @Override
    public UnitType getType() {
        return UnitType.CROSSBOWMAN;
    }

    @Override
    public String toString() {
        return "CrossbowmanID=" + id + ", (" + x + ", " + y + "), " + health + ", " + armor + ", " + attack + ", " +
                "speed=" + speed;
    }
}
