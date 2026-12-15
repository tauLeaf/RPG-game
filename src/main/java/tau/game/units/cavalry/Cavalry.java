package tau.game.units.cavalry;

import tau.game.attribute.Armor;
import tau.game.attribute.Attack;
import tau.game.attribute.Health;
import tau.game.logger.Logger;
import tau.game.units.Attackable;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public abstract class Cavalry extends Unit implements Attackable {
    public Cavalry(UnitType type, int x, int y, Logger logger) {
        super(type, x, y, logger);
    }

    public Cavalry(int x, int y, int attack, int armor, int health, int speed, Logger logger) {
        super(null, x, y, logger);

        this.attack = new Attack(attack);
        this.armor = new Armor(armor);
        this.health = new Health(health);
        this.speed = speed;
    }

    public abstract void attack(Unit enemy);

    public abstract void defend();
}
