package tau.game.units.ranged;

import tau.game.attribute.Armor;
import tau.game.attribute.Attack;
import tau.game.attribute.Health;
import tau.game.logger.Logger;
import tau.game.units.Attackable;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public abstract class RangedUnit extends Unit implements Attackable {
    public RangedUnit(UnitType type, int x, int y, Logger logger) {
        super(type, x, y, logger);
    }

    public RangedUnit(int x, int y, int attack, int armor, int health, int speed, Logger logger) {
        super(null, x, y, logger);

        this.attack = new Attack(attack);
        this.armor = new Armor(armor);
        this.health = new Health(health);
        this.speed = speed;
    }

    public abstract void attack(Unit unit);

    public abstract void defend();
}
