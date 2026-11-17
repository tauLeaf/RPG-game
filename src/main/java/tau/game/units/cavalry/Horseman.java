package tau.game.units.cavalry;

import tau.game.attribute.Move;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Horseman extends Cavalry {
    public Horseman(int x, int y) {
        super(x, y);
    }

    public Horseman(int x, int y, int attack, int armor, int health, Move move) {
        super(x, y, attack, armor, health, move);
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
    public Unit clone() {
        return new Horseman(this.x, this.y, attack.getAmount(), armor.getAmount(), health.getAmount(), move.copy());
    }

    @Override
    public UnitType getType() {
        return UnitType.HORSEMAN;
    }

    @Override
    public String toString() {
        return "This is Horseman in (" + this.getX() + ", " + this.getY() + ")";
    }
}
