package tau.game.units.cavalry;

import tau.game.attribute.Move;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Chariot extends Cavalry {
    public Chariot(int x, int y) {
        super(x, y);
    }

    public Chariot(int x, int y, int attack, int armor, int health, Move move) {
        super(x, y, attack, armor, health, move);
    }

    @Override
    public void attack(Unit enemy) {
        System.out.println("Chariot is attacking");
    }

    @Override
    public void defend() {
        System.out.println("Chariot is defending");
    }

    @Override
    public Unit clone() {
        return new Chariot(this.x, this.y, attack.getAmount(), armor.getAmount(), health.getAmount(), move.copy());
    }

    @Override
    public UnitType getType() {
        return UnitType.CHARIOT;
    }

    @Override
    public String toString() {
        return "This is Chariot in (" + this.getX() + ", " + this.getY() + ")";
    }
}
