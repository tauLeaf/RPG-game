package tau.game.units.infantry;

import tau.game.attribute.Armor;
import tau.game.attribute.Attack;
import tau.game.attribute.Health;
import tau.game.attribute.Move;
import tau.game.units.Attackable;
import tau.game.units.Unit;

public abstract class Infantry extends Unit implements Attackable {
    public Infantry(int x, int y) {
        super(x, y);
    }

    public Infantry(int x, int y, int attack, int armor, int health, Move move) {
        super(x, y);

        this.attack = new Attack(attack);
        this.armor = new Armor(armor);
        this.health = new Health(health);
        this.move = move;
    }

    public abstract void attack(Unit enemy);

    public abstract void defend();
}
