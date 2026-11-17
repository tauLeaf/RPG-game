package tau.game.units.ranged;

import tau.game.attribute.Move;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Crossbowman extends RangedUnit {
    public Crossbowman(int x, int y) {
        super(x, y);
    }

    public Crossbowman(int x, int y, int attack, int armor, int health, Move move) {
        super(x, y, attack, armor, health, move);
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
    public Unit clone() {
        return new Crossbowman(this.x, this.y, attack.getAmount(), armor.getAmount(), health.getAmount(), move.copy());
    }

    @Override
    public UnitType getType() {
        return UnitType.CROSSBOWMAN;
    }

    @Override
    public String toString() {
        return "This is Crossbowman in (" + this.getX() + ", " + this.getY() + ")";
    }
}
