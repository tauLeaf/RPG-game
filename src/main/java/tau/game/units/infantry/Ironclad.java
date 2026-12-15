package tau.game.units.infantry;

import tau.game.attribute.*;
import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Ironclad extends Infantry {
    public Ironclad(int x, int y, Logger logger) {
        super(UnitType.IRONCLAD, x, y, logger);

        attack = new Attack(30);
        armor = new Armor(3);
        health = new Health(85);
        speed = 1;
    }

    public Ironclad(int x, int y, int attack, int armor, int health, int speed, Logger logger) {
        super(x, y, attack, armor, health, speed, logger);
    }

    @Override
    public void attack(Unit enemy) {
        System.out.println("Ironclad is attacking");
    }

    @Override
    public void defend() {
        System.out.println("Ironclad is defending");
    }

    @Override
    public Unit copy() {
        return new Ironclad(x, y, attack.getAmount(), armor.getAmount(), health.getAmount(), speed, logger);
    }

    @Override
    public UnitType getType() {
        return UnitType.IRONCLAD;
    }

    @Override
    public String toString() {
        return "IroncladID=" + id + ", (" + x + ", " + y + "), " + health + ", " + armor + ", " + attack + ", " +
                "speed=" + speed;
    }
}
