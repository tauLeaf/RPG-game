package tau.game.units.infantry;

import tau.game.attribute.*;
import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Swordsman extends Infantry {
    public Swordsman(int x, int y, Logger logger) {
        super(UnitType.SWORDSMAN, x, y, logger);

        attack = new Attack(25);
        armor = new Armor(3);
        health = new Health(100);
        speed = 2;
    }

    public Swordsman(int x, int y, int attack, int armor, int health, int speed, Logger logger) {
        super(x, y, attack, armor, health, speed, logger);
    }

    @Override
    public void attack(Unit enemy) {
        System.out.println("SwordsmanEnemy have hp = " + enemy.getHealth().getAmount());

        enemy.receiveDamage(attack.getAmount());
    }

    @Override
    public void defend() {
        armor.increaseArmor();
        System.out.println("Swordsman is defending: now its armor is " + armor.getAmount());
    }

    @Override
    public Unit copy() {
        return new Swordsman(x, y, attack.getAmount(), armor.getAmount(), health.getAmount(), speed, logger);
    }

    @Override
    public UnitType getType() {
        return UnitType.SWORDSMAN;
    }

    @Override
    public String toString() {
        return "SwordsmanID=" + id + ", (" + x + ", " + y + "), " + health + ", " + armor + ", " + attack + ", " +
                "speed=" + speed;
    }
}
