package tau.game.units.ranged;

import tau.game.attribute.Move;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Scout extends RangedUnit {
    public Scout(int x, int y) {
        super(x, y);
    }

    public Scout(int x, int y, int attack, int armor, int health, Move move) {
        super(x, y, attack, armor, health, move);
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
    public Unit clone() {
        return new Scout(this.x, this.y, attack.getAmount(), armor.getAmount(), health.getAmount(), move.copy());
    }

    @Override
    public UnitType getType() {
        return UnitType.SCOUT;
    }

    @Override
    public String toString() {
        return "This is Scout in (" + this.getX() + ", " + this.getY() + ")";
    }
}
